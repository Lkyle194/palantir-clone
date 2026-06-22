import struct
import zlib

def create_png(width, height, pixels):
    """Create a simple PNG file from pixel data."""
    def chunk(chunk_type, data):
        c = chunk_type + data
        crc = zlib.crc32(c) & 0xffffffff
        return struct.pack('>I', len(data)) + c + struct.pack('>I', crc)
    
    # PNG signature
    sig = b'\x89PNG\r\n\x1a\n'
    
    # IHDR chunk
    ihdr_data = struct.pack('>IIBBBBB', width, height, 8, 2, 0, 0, 0)  # 8-bit RGB
    ihdr = chunk(b'IHDR', ihdr_data)
    
    # IDAT chunk (image data)
    raw_data = b''
    for y in range(height):
        raw_data += b'\x00'  # filter byte
        for x in range(width):
            r, g, b = pixels[y][x]
            raw_data += struct.pack('BBB', r, g, b)
    
    compressed = zlib.compress(raw_data)
    idat = chunk(b'IDAT', compressed)
    
    # IEND chunk
    iend = chunk(b'IEND', b'')
    
    return sig + ihdr + idat + iend

# Color scheme: dark background with cyan accent (Palantir style)
bg_color = (15, 23, 42)  # Dark blue-gray
accent_color = (0, 210, 255)  # Cyan
accent_color2 = (0, 150, 200)  # Darker cyan

# Create a simple circular icon
def create_icon(size):
    pixels = []
    for y in range(size):
        row = []
        for x in range(size):
            # Calculate distance from center
            cx, cy = size // 2, size // 2
            dist = ((x - cx) ** 2 + (y - cy) ** 2) ** 0.5
            if dist < size // 4:
                # Inner circle - background
                row.append(bg_color)
            elif dist < size // 3:
                # Middle ring - accent
                row.append(accent_color)
            elif dist < size // 2:
                # Outer ring - background
                row.append(bg_color)
            else:
                # Outside - transparent (use bg_color for PNG)
                row.append(bg_color)
        pixels.append(row)
    return pixels

# Create icons for different densities
for density, s in [('mdpi', 48), ('hdpi', 72), ('xhdpi', 96), ('xxhdpi', 144), ('xxxhdpi', 192)]:
    pixels = create_icon(s)
    png_data = create_png(s, s, pixels)
    
    # Save ic_launcher (square)
    with open(f'/opt/data/workspace/palantir-clone/app/src/main/res/mipmap-{density}/ic_launcher.png', 'wb') as f:
        f.write(png_data)
    
    # Save ic_launcher_round (same for now, could be circular crop)
    with open(f'/opt/data/workspace/palantir-clone/app/src/main/res/mipmap-{density}/ic_launcher_round.png', 'wb') as f:
        f.write(png_data)

print("Icons created successfully!")
