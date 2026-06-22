package com.palantir.clone.view

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.animation.LinearInterpolator
import com.palantir.clone.data.model.CameraStream
import kotlin.math.*

class GlobeView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var centerX = 0f
    private var centerY = 0f
    private var radius = 200f
    private var rotX = 0f; private var rotY = 0f
    private var targetRotX = 0f; private var targetRotY = 0f
    private var zoom = 1f; private var targetZoom = 1f
    private var cameras: List<CameraStream> = emptyList()
    private var selectedCameraId: String? = null
    private var lastTouchX = 0f; private var lastTouchY = 0f
    private var isDragging = false; private var lastPinchDist = 0f
    private var pinchActive = false; private var totalDragDistance = 0f
    private var autoRotateSpeed = 0.2f
    private var lastInteractionTime = 0L
    private var onCameraClickListener: ((CameraStream) -> Unit)? = null
    private var onMarkerInfoListener: ((CameraStream?, Float, Float) -> Unit)? = null
    private var pulsePhase = 0f
    private val markerHitRadius = 36f
    // Cache marker screen positions for hit-testing and label drawing
    private var markerScreenPositions: List<Triple<CameraStream, Float, Float>> = emptyList()

    private val frameAnimator = ValueAnimator.ofFloat(0f, 1f).apply {
        duration = 16L; repeatCount = ValueAnimator.INFINITE
        interpolator = LinearInterpolator()
        addUpdateListener { tick(); invalidate() }
    }

    // Paints
    private val globeOutlinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE; color = 0xFF00E5FF.toInt(); strokeWidth = 2f; alpha = 200
    }
    private val landFillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL; color = 0xFF1A4A3A.toInt()
    }
    private val landStrokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE; color = 0xFF2A8A5A.toInt(); strokeWidth = 1.5f
    }
    private val gridPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE; color = 0xFF1A4A5A.toInt(); strokeWidth = 0.5f; alpha = 60
    }
    private val markerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val markerGlowPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL; maskFilter = BlurMaskFilter(12f, BlurMaskFilter.Blur.OUTER)
    }
    private val selectedMarkerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL; color = 0xFFFF1744.toInt()
    }
    private val selectedRingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE; color = 0xFFFF1744.toInt(); strokeWidth = 2.5f
    }
    private val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = 0xFFE0E0E0.toInt(); textSize = 32f; textAlign = Paint.Align.CENTER; isFakeBoldText = true
    }

    init { setLayerType(LAYER_TYPE_SOFTWARE, null); frameAnimator.start() }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        centerX = w / 2f; centerY = h / 2f
        radius = min(w.toFloat(), h.toFloat()) / 2f * 0.82f
    }

    override fun onDetachedFromWindow() { super.onDetachedFromWindow(); frameAnimator.cancel() }

    private fun tick() {
        val now = System.currentTimeMillis()
        if (!isDragging && selectedCameraId == null && (now - lastInteractionTime) > 3000L) targetRotY += autoRotateSpeed
        rotX += (targetRotX - rotX) * 0.15f
        rotY += (targetRotY - rotY) * 0.15f
        zoom += (targetZoom - zoom) * 0.15f
        pulsePhase = (pulsePhase + 0.05f) % (2f * PI.toFloat())
    }

    private fun effectiveRadius(): Float = radius * zoom

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val R = effectiveRadius()

        // Atmosphere glow
        for (i in 4 downTo 1) {
            val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE
                color = Color.argb(15 * i, 26, 90, 138)
                strokeWidth = (8 * i).toFloat()
            }
            canvas.drawCircle(centerX, centerY, R + (6 * i).toFloat(), p)
        }

        // Ocean with 3D gradient
        val oceanShader = RadialGradient(
            centerX - R * 0.25f, centerY - R * 0.25f, R * 1.1f,
            0xFF142840.toInt(), 0xFF0A1628.toInt(), Shader.TileMode.CLAMP
        )
        val oceanPaint3d = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL; shader = oceanShader }
        canvas.drawCircle(centerX, centerY, R, oceanPaint3d)

        // Grid lines
        for (lat in -60..60 step 30) drawLatitudeLine(canvas, lat.toFloat(), R)
        for (lon in 0 until 360 step 30) drawLongitudeLine(canvas, lon.toFloat(), R)

        // Continents
        drawContinents(canvas, R)

        // Markers
        drawMarkers(canvas, R)

        // Globe outline
        canvas.drawCircle(centerX, centerY, R, globeOutlinePaint)

        // Specular highlight
        val specPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            shader = RadialGradient(centerX - R * 0.3f, centerY - R * 0.3f, R * 0.4f,
                0x22FFFFFF, 0x00FFFFFF, Shader.TileMode.CLAMP)
        }
        canvas.drawCircle(centerX, centerY, R, specPaint)

        // Selected label
        selectedCameraId?.let { id ->
            cameras.find { it.id == id }?.let { cam ->
                val labelY = centerY + R + 50f
                canvas.drawText(cam.name, centerX, labelY, labelPaint)
                val subPaint = Paint(labelPaint).apply { textSize = 24f; color = 0xFF9E9E9E.toInt(); isFakeBoldText = false }
                canvas.drawText("${cam.city}, ${cam.country}", centerX, labelY + 32f, subPaint)
            }
        }
    }

    private fun drawLatitudeLine(canvas: Canvas, lat: Float, R: Float) {
        val latRad = (lat * PI / 180.0).toFloat()
        val path = Path()
        var started = false
        for (i in 0..72) {
            val lonRad = (i * 360.0 / 72.0 * PI / 180.0).toFloat()
            val x3d = cos(latRad) * sin(lonRad)
            val y3d = sin(latRad)
            val z3d = cos(latRad) * cos(lonRad)
            val rotated = applyRotation(x3d, y3d, z3d)
            if (rotated.z > -0.05f) {
                val sx = centerX + rotated.x * R
                val sy = centerY - rotated.y * R
                if (!started) { path.moveTo(sx, sy); started = true } else path.lineTo(sx, sy)
            } else { started = false }
        }
        canvas.drawPath(path, gridPaint)
    }

    private fun drawLongitudeLine(canvas: Canvas, lon: Float, R: Float) {
        val lonRad = (lon * PI / 180.0).toFloat()
        val path = Path()
        var started = false
        for (i in 0..72) {
            val latRad = (-90f + i * 180f / 72f) * PI.toFloat() / 180f
            val x3d = cos(latRad) * sin(lonRad)
            val y3d = sin(latRad)
            val z3d = cos(latRad) * cos(lonRad)
            val rotated = applyRotation(x3d, y3d, z3d)
            if (rotated.z > -0.05f) {
                val sx = centerX + rotated.x * R
                val sy = centerY - rotated.y * R
                if (!started) { path.moveTo(sx, sy); started = true } else path.lineTo(sx, sy)
            } else { started = false }
        }
        canvas.drawPath(path, gridPaint)
    }

    private data class Vec3(val x: Float, val y: Float, val z: Float)

    private fun applyRotation(x: Float, y: Float, z: Float): Vec3 {
        val ryRad = rotY * PI.toFloat() / 180f
        val rx = x * cos(ryRad) + z * sin(ryRad)
        val rz = -x * sin(ryRad) + z * cos(ryRad)
        val rxRad = rotX * PI.toFloat() / 180f
        val ry = y * cos(rxRad) - rz * sin(rxRad)
        val rz2 = y * sin(rxRad) + rz * cos(rxRad)
        return Vec3(rx, ry, rz2)
    }

    private val continents: List<List<Pair<Float, Float>>> = listOf(
        listOf(49f to -125f, 55f to -130f, 60f to -140f, 64f to -165f, 70f to -160f, 72f to -155f, 71f to -140f, 68f to -110f, 62f to -95f, 58f to -80f, 50f to -60f, 45f to -65f, 43f to -70f, 30f to -82f, 25f to -80f, 25f to -90f, 20f to -100f, 18f to -105f, 22f to -110f, 30f to -115f, 32f to -117f, 38f to -123f, 48f to -124f, 49f to -125f),
        listOf(12f to -72f, 10f to -62f, 7f to -55f, 5f to -52f, 0f to -50f, -5f to -35f, -10f to -37f, -18f to -40f, -23f to -42f, -30f to -50f, -35f to -57f, -40f to -62f, -46f to -67f, -52f to -70f, -55f to -68f, -50f to -75f, -42f to -73f, -35f to -72f, -20f to -70f, -15f to -76f, -5f to -80f, 0f to -78f, 5f to -77f, 10f to -75f, 12f to -72f),
        listOf(36f to -8f, 38f to -5f, 43f to 3f, 44f to 8f, 46f to 6f, 48f to -4f, 50f to 2f, 51f to 4f, 53f to 7f, 55f to 8f, 57f to 10f, 60f to 5f, 62f to 6f, 65f to 14f, 70f to 20f, 71f to 28f, 68f to 30f, 62f to 32f, 56f to 28f, 54f to 22f, 50f to 20f, 47f to 18f, 44f to 15f, 42f to 18f, 40f to 24f, 38f to 24f, 36f to 22f, 37f to 15f, 38f to 13f, 40f to 10f, 38f to 0f, 36f to -5f, 36f to -8f),
        listOf(37f to -8f, 35f to -2f, 36f to 3f, 33f to 10f, 30f to 32f, 22f to 36f, 12f to 44f, 5f to 42f, 0f to 42f, -5f to 40f, -10f to 40f, -15f to 40f, -25f to 35f, -30f to 31f, -34f to 26f, -34f to 18f, -30f to 17f, -22f to 14f, -17f to 12f, -12f to 14f, -5f to 12f, 0f to 10f, 5f to 2f, 5f to -5f, 10f to -15f, 15f to -17f, 20f to -17f, 25f to -15f, 30f to -10f, 35f to -2f, 37f to -8f),
        listOf(42f to 28f, 45f to 35f, 42f to 44f, 38f to 48f, 30f to 48f, 25f to 56f, 24f to 68f, 20f to 73f, 8f to 77f, 6f to 80f, 10f to 80f, 15f to 80f, 22f to 88f, 22f to 97f, 18f to 98f, 10f to 99f, 2f to 103f, -5f to 106f, -8f to 110f, -8f to 115f, 0f to 110f, 5f to 115f, 10f to 119f, 15f to 110f, 20f to 107f, 22f to 108f, 25f to 120f, 30f to 122f, 35f to 129f, 38f to 130f, 40f to 132f, 43f to 135f, 45f to 142f, 50f to 143f, 55f to 140f, 60f to 145f, 62f to 150f, 65f to 170f, 68f to 180f, 70f to 180f, 72f to 140f, 70f to 120f, 65f to 90f, 60f to 70f, 55f to 68f, 50f to 55f, 45f to 42f, 42f to 28f),
        listOf(-12f to 130f, -14f to 136f, -16f to 146f, -20f to 149f, -25f to 153f, -28f to 153f, -33f to 152f, -37f to 150f, -38f to 145f, -38f to 140f, -35f to 137f, -34f to 135f, -32f to 133f, -32f to 128f, -30f to 115f, -25f to 113f, -22f to 114f, -18f to 122f, -15f to 129f, -12f to 130f)
    )

    private fun drawContinents(canvas: Canvas, R: Float) {
        for (continent in continents) {
            val fillPath = Path(); val strokePath = Path()
            var firstVisible = true; var anyVisible = false
            var sumZ = 0f; var visibleCount = 0
            for ((lat, lng) in continent) {
                val latRad = lat * PI.toFloat() / 180f
                val lonRad = lng * PI.toFloat() / 180f
                val x3d = cos(latRad) * sin(lonRad)
                val y3d = sin(latRad)
                val z3d = cos(latRad) * cos(lonRad)
                val rotated = applyRotation(x3d, y3d, z3d)
                if (rotated.z > -0.1f) {
                    val sx = centerX + rotated.x * R
                    val sy = centerY - rotated.y * R
                    if (firstVisible) { fillPath.moveTo(sx, sy); strokePath.moveTo(sx, sy); firstVisible = false }
                    else { fillPath.lineTo(sx, sy); strokePath.lineTo(sx, sy) }
                    anyVisible = true; sumZ += rotated.z; visibleCount++
                }
            }
            if (anyVisible && visibleCount > 2) {
                fillPath.close()
                val avgZ = sumZ / visibleCount
                val landAlpha = ((avgZ + 0.1f) / 1.1f).coerceIn(0f, 1f)
                canvas.drawPath(fillPath, Paint(landFillPaint).apply { alpha = (landAlpha * 220).toInt().coerceIn(0, 255) })
                canvas.drawPath(strokePath, Paint(landStrokePaint).apply { alpha = (landAlpha * 255).toInt().coerceIn(0, 255) })
            }
        }
    }

    private fun drawMarkers(canvas: Canvas, R: Float) {
        val markersWithDepth = cameras.mapNotNull { camera ->
            val latRad = Math.toRadians(camera.latitude).toFloat()
            val lonRad = Math.toRadians(camera.longitude).toFloat()
            val x3d = cos(latRad) * sin(lonRad)
            val y3d = sin(latRad)
            val z3d = cos(latRad) * cos(lonRad)
            val rotated = applyRotation(x3d, y3d, z3d)
            if (rotated.z > -0.05f) Triple(camera, Pair(centerX + rotated.x * R, centerY - rotated.y * R), rotated.z) else null
        }.sortedBy { it.third }

        // Cache screen positions for hit-testing
        markerScreenPositions = markersWithDepth.map { Triple(it.first, it.second.first, it.second.second) }

        for (item in markersWithDepth) {
            val (camera, pos, depth) = item
            val (sx, sy) = pos
            val alpha = ((depth + 0.05f) / 1.05f).coerceIn(0f, 1f)
            val isSelected = camera.id == selectedCameraId
            val size = if (isSelected) 10f else 6f + (alpha * 3f)
            val baseColor = when (camera.category) {
                "City" -> 0xFF00E5FF.toInt(); "Beach" -> 0xFF1DE9B6.toInt()
                "Nature" -> 0xFF00E676.toInt(); "Landmark" -> 0xFFFFAB00.toInt()
                else -> 0xFF00E5FF.toInt()
            }
            if (isSelected) {
                val pulseSize = 14f + 4f * sin(pulsePhase.toDouble()).toFloat()
                selectedRingPaint.alpha = (alpha * 200).toInt()
                canvas.drawCircle(sx, sy, pulseSize, selectedRingPaint)
                canvas.drawCircle(sx, sy, size, selectedMarkerPaint)

                // Draw leader line + info label above selected marker
                drawMarkerLabel(canvas, camera, sx, sy, alpha)
            } else {
                markerGlowPaint.color = Color.argb((alpha * 100).toInt().coerceIn(0, 255), Color.red(baseColor), Color.green(baseColor), Color.blue(baseColor))
                canvas.drawCircle(sx, sy, size + 4f, markerGlowPaint)
                markerPaint.color = Color.argb((alpha * 255).toInt().coerceIn(0, 255), Color.red(baseColor), Color.green(baseColor), Color.blue(baseColor))
                canvas.drawCircle(sx, sy, size, markerPaint)
                val innerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL; color = Color.argb((alpha * 220).toInt().coerceIn(0, 255), 255, 255, 255) }
                canvas.drawCircle(sx, sy, size * 0.35f, innerPaint)
            }
        }
    }

    private fun drawMarkerLabel(canvas: Canvas, camera: CameraStream, sx: Float, sy: Float, markerAlpha: Float) {
        val lineLength = 50f

        // Leader line from marker upward
        val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE; color = 0xFF00E5FF.toInt()
            strokeWidth = 1.5f; alpha = (markerAlpha * 200).toInt()
        }
        canvas.drawLine(sx, sy - 14f, sx, sy - 14f - lineLength, linePaint)

        // Small dot at end of line
        val dotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL; color = 0xFF00E5FF.toInt(); alpha = (markerAlpha * 220).toInt()
        }
        canvas.drawCircle(sx, sy - 14f - lineLength, 3f, dotPaint)

        // Background pill for label
        val nameText = camera.name
        val locationText = "${camera.city}, ${camera.country}"
        val nameWidth = labelPaint.measureText(nameText)
        val locPaint = Paint(labelPaint).apply { textSize = 22f; color = 0xFFB0BEC5.toInt(); isFakeBoldText = false }
        val locWidth = locPaint.measureText(locationText)
        val boxWidth = maxOf(nameWidth, locWidth) + 24f
        val boxHeight = 52f
        val boxLeft = sx - boxWidth / 2f
        val boxTop = sy - 14f - lineLength - boxHeight - 6f

        val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL; color = 0xDD0D1B2A.toInt()
        }
        canvas.drawRoundRect(boxLeft, boxTop, boxLeft + boxWidth, boxTop + boxHeight, 8f, 8f, bgPaint)

        val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE; color = 0xFF00E5FF.toInt(); strokeWidth = 1f; alpha = (markerAlpha * 150).toInt()
        }
        canvas.drawRoundRect(boxLeft, boxTop, boxLeft + boxWidth, boxTop + boxHeight, 8f, 8f, borderPaint)

        // Text
        labelPaint.alpha = (markerAlpha * 255).toInt()
        canvas.drawText(nameText, sx, boxTop + 22f, labelPaint)
        locPaint.alpha = (markerAlpha * 200).toInt()
        canvas.drawText(locationText, sx, boxTop + 44f, locPaint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                lastTouchX = event.x; lastTouchY = event.y; isDragging = true
                pinchActive = false; totalDragDistance = 0f; lastInteractionTime = System.currentTimeMillis()
            }
            MotionEvent.ACTION_MOVE -> {
                if (pinchActive && event.pointerCount >= 2) {
                    val dist = sqrt((event.getX(0) - event.getX(1)).let { it * it } + (event.getY(0) - event.getY(1)).let { it * it })
                    if (lastPinchDist > 0) targetZoom = max(0.5f, min(4f, targetZoom * (dist / lastPinchDist)))
                    lastPinchDist = dist; lastInteractionTime = System.currentTimeMillis()
                } else if (isDragging && event.pointerCount == 1) {
                    val dx = event.x - lastTouchX; val dy = event.y - lastTouchY
                    totalDragDistance += abs(dx) + abs(dy)
                    targetRotY += dx * 0.5f; targetRotX += dy * 0.5f
                    targetRotX = max(-85f, min(85f, targetRotX))
                    lastTouchX = event.x; lastTouchY = event.y; lastInteractionTime = System.currentTimeMillis()
                }
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                if (totalDragDistance < 20f && event.actionMasked == MotionEvent.ACTION_UP) handleTap(event.x, event.y)
                isDragging = false; pinchActive = false; lastPinchDist = 0f; lastInteractionTime = System.currentTimeMillis()
            }
            MotionEvent.ACTION_POINTER_DOWN -> {
                if (event.pointerCount >= 2) {
                    isDragging = false; pinchActive = true
                    lastPinchDist = sqrt((event.getX(0) - event.getX(1)).let { it * it } + (event.getY(0) - event.getY(1)).let { it * it })
                    lastInteractionTime = System.currentTimeMillis()
                }
            }
            MotionEvent.ACTION_POINTER_UP -> {
                if (event.pointerCount < 2) { isDragging = true; pinchActive = false; lastPinchDist = 0f }
            }
        }
        return true
    }

    private fun handleTap(tapX: Float, tapY: Float) {
        // Use cached screen positions — markers are drawn in zoom-space, so compare directly
        var closestCamera: CameraStream? = null; var closestDist = Float.MAX_VALUE
        var closestSx = 0f; var closestSy = 0f
        for ((camera, sx, sy) in markerScreenPositions) {
            val dist = sqrt((tapX - sx) * (tapX - sx) + (tapY - sy) * (tapY - sy))
            if (dist < markerHitRadius && dist < closestDist) {
                closestDist = dist; closestCamera = camera; closestSx = sx; closestSy = sy
            }
        }
        if (closestCamera != null) {
            selectedCameraId = closestCamera.id
            // Notify info popup (camera + screen position for popup placement)
            onMarkerInfoListener?.invoke(closestCamera, closestSx, closestSy)
            // Legacy click listener (opens stream directly if no info listener set)
            if (onMarkerInfoListener == null) {
                onCameraClickListener?.invoke(closestCamera)
            }
        } else {
            // Tapped empty space — deselect
            selectedCameraId = null
            onMarkerInfoListener?.invoke(null, 0f, 0f)
        }
        invalidate()
    }

    fun setCameras(cameras: List<CameraStream>) { this.cameras = cameras; invalidate() }
    fun getZoom(): Float = zoom
    fun setZoom(z: Float) { targetZoom = max(0.5f, min(4f, z)); lastInteractionTime = System.currentTimeMillis() }
    fun getGlobeRotationX(): Float = rotX
    fun getGlobeRotationY(): Float = rotY
    fun setTargetRotX(rx: Float) { targetRotX = max(-85f, min(85f, rx)); lastInteractionTime = System.currentTimeMillis() }
    fun setTargetRotY(ry: Float) { targetRotY = ry; lastInteractionTime = System.currentTimeMillis() }
    fun clearSelection() { selectedCameraId = null; targetRotX = 0f; targetRotY = 0f; targetZoom = 1f; invalidate() }
    fun setOnCameraClickListener(listener: (CameraStream) -> Unit) { onCameraClickListener = listener }
    fun setOnMarkerInfoListener(listener: (CameraStream?, Float, Float) -> Unit) {
        onMarkerInfoListener = { camera, x, y -> listener(camera, x, y) }
    }
    fun selectCamera(cameraId: String?) { selectedCameraId = cameraId; invalidate() }
    fun getSelectedCameraId(): String? = selectedCameraId
    fun rotateTo(latitude: Double, longitude: Double) {
        targetRotY = -longitude.toFloat(); targetRotX = latitude.toFloat() * 0.5f
        lastInteractionTime = System.currentTimeMillis()
    }
}
