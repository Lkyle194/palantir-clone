package com.palantir.clone.data

import com.palantir.clone.data.model.CameraStream

object CameraRepository {

    val cameras: List<CameraStream> = listOf(
        // ── JAPAN ──
        CameraStream(
            "shibuya", "Shibuya Crossing Live", "Tokyo", "Japan",
            35.6595, 139.7004,
            "https://images.unsplash.com/photo-1542051841857-5f30079f0720?w=400",
            "P9C2fUn9Kow", "City", "The world's busiest pedestrian crossing"
        ),
        CameraStream(
            "shinjuku", "Shinjuku Station Live", "Tokyo", "Japan",
            35.6852, 139.7134,
            "https://images.unsplash.com/photo-1536098561742-ca93805a8a51?w=400",
            "P9C2fUn9Kow", "City", "World's busiest train station"
        ),
        CameraStream(
            "osaka_castle", "Osaka Castle Night View", "Osaka", "Japan",
            34.6937, 135.5023,
            "https://images.unsplash.com/photo-1590257224861-1f26f22608a7?w=400",
            "P9C2fUn9Kow", "Landmark", "Historic castle illuminated at night"
        ),
        CameraStream(
            "kyoto_fushimi", "Fushimi Inari Shrine", "Kyoto", "Japan",
            34.9671, 135.7727,
            "https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e?w=400",
            "P9C2fUn9Kow", "Landmark", "Thousands of vermilion torii gates"
        ),
        CameraStream(
            "fuji_live", "Mount Fuji Live Cam", "Fuji", "Japan",
            35.3606, 138.7274,
            "https://images.unsplash.com/photo-1490806843957-31f4c9a91c65?w=400",
            "P9C2fUn9Kow", "Nature", "Real-time view of Mount Fuji"
        ),

        // ── USA ──
        CameraStream(
            "times_square", "Times Square Live 24/7", "New York", "USA",
            40.7580, -73.9855,
            "https://images.unsplash.com/photo-1534430480872-3498386e7856?w=400",
            "dSzOEsMxwTA", "City", "The crossroads of the world"
        ),
        CameraStream(
            "central_park", "Central Park Live", "New York", "USA",
            40.7829, -73.9654,
            "https://images.unsplash.com/photo-1532413992378-f169ac265950?w=400",
            "P9C2fUn9Kow", "Nature", "Urban green oasis in Manhattan"
        ),
        CameraStream(
            "hollywood", "Hollywood Sign Live Cam", "Los Angeles", "USA",
            34.1341, -118.3215,
            "https://images.unsplash.com/photo-1534067783941-51c9c23ecefd?w=400",
            "P9C2fUn9Kow", "Landmark", "Iconic Hollywood landmark"
        ),
        CameraStream(
            "vegas_strip", "Las Vegas Strip Night Live", "Las Vegas", "USA",
            36.1147, -115.1728,
            "https://images.unsplash.com/photo-1595661476202-350807b8d496?w=400",
            "P9C2fUn9Kow", "City", "The famous Las Vegas strip at night"
        ),
        CameraStream(
            "golden_gate", "Golden Gate Bridge Live", "San Francisco", "USA",
            37.8199, -122.4783,
            "https://images.unsplash.com/photo-1501594907352-04cda38ebc29?w=400",
            "P9C2fUn9Kow", "Landmark", "Iconic suspension bridge"
        ),
        CameraStream(
            "miami_beach", "Miami Beach Live Cam", "Miami", "USA",
            25.7907, -80.1300,
            "https://images.unsplash.com/photo-1533106497176-45ae19e68ba4?w=400",
            "P9C2fUn9Kow", "Beach", "Art Deco beachfront paradise"
        ),
        CameraStream(
            "eiffel_tower", "Eiffel Tower Live View", "Paris", "France",
            48.8584, 2.2945,
            "https://images.unsplash.com/photo-1543349689-9a4d426bee8e?w=400",
            "P9C2fUn9Kow", "Landmark", "Iconic iron lattice tower"
        ),
        CameraStream(
            "london_eye", "London Eye Live Cam", "London", "UK",
            51.5033, -0.1195,
            "https://images.unsplash.com/photo-1529260830199-42c24126f198?w=400",
            "P9C2fUn9Kow", "Landmark", "Giant observation wheel on Thames"
        ),
        CameraStream(
            "big_ben", "Big Ben & Parliament Live", "London", "UK",
            51.5007, -0.1246,
            "https://images.unsplash.com/photo-1529260830199-42c24126f198?w=400",
            "P9C2fUn9Kow", "Landmark", "Iconic clock tower"
        ),
        CameraStream(
            "colosseum", "Colosseum Live Cam", "Rome", "Italy",
            41.8902, 12.4922,
            "https://images.unsplash.com/photo-1552832230-c0197dd711e1?w=400",
            "P9C2fUn9Kow", "Landmark", "Ancient Roman amphitheater"
        ),
        CameraStream(
            "venice_canal", "Grand Canal Venice Live", "Venice", "Italy",
            45.4408, 12.3155,
            "https://images.unsplash.com/photo-1523906834658-6e24ef2386f9?w=400",
            "P9C2fUn9Kow", "City", "Waterways of Venice"
        ),
        CameraStream(
            "sagrada", "Sagrada Família Live", "Barcelona", "Spain",
            41.4036, 2.1744,
            "https://images.unsplash.com/photo-1583422409717-3f25f1084a92?w=400",
            "P9C2fUn9Kow", "Landmark", "Gaudí's unfinished masterpiece"
        ),
        CameraStream(
            "amsterdam_canal", "Amsterdam Canal Live", "Amsterdam", "Netherlands",
            52.3676, 4.9041,
            "https://images.unsplash.com/photo-1534348759088-84fa15a0c8c7?w=400",
            "P9C2fUn9Kow", "City", "Historic canal district"
        ),
        CameraStream(
            "burj_khalifa", "Burj Khalifa Live View", "Dubai", "UAE",
            25.1972, 55.2744,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "P9C2fUn9Kow", "Landmark", "World's tallest building"
        ),
        CameraStream(
            "marina_bay", "Marina Bay Sands Live", "Singapore", "Singapore",
            1.2834, 103.8607,
            "https://images.unsplash.com/photo-1525625293386-3f8f99383edd?w=400",
            "P9C2fUn9Kow", "City", "Iconic waterfront development"
        ),
        CameraStream(
            "sydney_opera", "Sydney Opera House Live", "Sydney", "Australia",
            -33.8568, 151.2153,
            "https://images.unsplash.com/photo-1624150758707-9a527f6a32ad?w=400",
            "P9C2fUn9Kow", "Landmark", "Iconic architectural marvel"
        ),
        CameraStream(
            "rio_christ", "Christ the Redeemer Live", "Rio de Janeiro", "Brazil",
            -22.9519, -43.2105,
            "https://images.unsplash.com/photo-1597266065903-427285396c28?w=400",
            "P9C2fUn9Kow", "Landmark", "Iconic Art Deco statue"
        ),
        CameraStream(
            "cairo_pyramids", "Great Pyramids Live Cam", "Cairo", "Egypt",
            29.9792, 31.1342,
            "https://images.unsplash.com/photo-1503177119275-0aa32033a288?w=400",
            "P9C2fUn9Kow", "Landmark", "Ancient wonders of the world"
        ),
        CameraStream(
            "cn_tower", "CN Tower Live View", "Toronto", "Canada",
            43.6426, -79.3871,
            "https://images.unsplash.com/photo-1517401237547-30890f0a1ea8?w=400",
            "P9C2fUn9Kow", "Landmark", "Tallest free-standing structure"
        ),
        CameraStream(
            "acropolis", "Acropolis of Athens Live", "Athens", "Greece",
            37.9715, 23.7267,
            "https://images.unsplash.com/photo-1555992828-ca49b163a004?w=400",
            "P9C2fUn9Kow", "Landmark", "Ancient citadel on a hill"
        ),
        CameraStream(
            "istanbul", "Bosphorus Strait Live", "Istanbul", "Turkey",
            41.0082, 28.9784,
            "https://images.unsplash.com/photo-1524231757912-810ad54e585d?w=400",
            "P9C2fUn9Kow", "City", "Strait connecting Europe and Asia"
        ),
        CameraStream(
            "berlin_gate", "Brandenburg Gate Live", "Berlin", "Germany",
            52.5163, 13.3777,
            "https://images.unsplash.com/photo-1531231467252-7af603b4d973?w=400",
            "P9C2fUn9Kow", "Landmark", "Symbol of German unity"
        ),
        CameraStream(
            "prague_castle", "Prague Castle Live View", "Prague", "Czech Republic",
            50.0909, 14.4000,
            "https://images.unsplash.com/photo-1519677100203-a0e668c92439?w=400",
            "P9C2fUn9Kow", "Landmark", "Largest ancient castle complex"
        ),
    )

    val countries: List<String> by lazy {
        cameras.map { it.country }.distinct().sorted()
    }

    val citiesByCountry: Map<String, List<String>> by lazy {
        cameras.groupBy { it.country }
            .mapValues { it.value.map { c -> c.city }.distinct().sorted() }
    }

    val categories: List<String> by lazy {
        cameras.map { it.category }.distinct().sorted()
    }

    fun getCamerasByCountry(country: String): List<CameraStream> {
        return cameras.filter { it.country == country }
    }

    fun getCamerasByCity(city: String): List<CameraStream> {
        return cameras.filter { it.city == city }
    }

    fun getCamerasByCategory(category: String): List<CameraStream> {
        return cameras.filter { it.category == category }
    }

    fun searchCameras(query: String): List<CameraStream> {
        if (query.isBlank()) return cameras
        val q = query.lowercase()
        return cameras.filter {
            it.name.lowercase().contains(q) ||
            it.city.lowercase().contains(q) ||
            it.country.lowercase().contains(q) ||
            it.description.lowercase().contains(q)
        }
    }
}
