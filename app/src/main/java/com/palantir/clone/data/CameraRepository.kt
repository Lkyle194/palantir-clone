package com.palantir.clone.data

import com.palantir.clone.data.model.CameraStream
import com.palantir.clone.data.model.StreamType

object CameraRepository {

    val cameras: List<CameraStream> = listOf(

        // ── JAPAN ──
        CameraStream(
            "shibuya", "Shibuya Crossing Live", "Tokyo", "Japan",
            35.6595, 139.7004,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "World's busiest pedestrian crossing",
            "Windy Webcams"
        ),
        CameraStream(
            "shinjuku", "Shinjuku Station Live", "Tokyo", "Japan",
            35.6852, 139.7134,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "World's busiest train station",
            "Windy Webcams"
        ),
        CameraStream(
            "osaka_castle", "Osaka Castle Night View", "Osaka", "Japan",
            34.6937, 135.5023,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Historic castle illuminated at night",
            "Windy Webcams"
        ),
        CameraStream(
            "kyoto_fushimi", "Fushimi Inari Shrine", "Kyoto", "Japan",
            34.9671, 135.7727,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Thousands of vermilion torii gates",
            "Windy Webcams"
        ),
        CameraStream(
            "fuji_live", "Mount Fuji Live Cam", "Fuji", "Japan",
            35.3606, 138.7274,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Real-time view of Mount Fuji",
            "Windy Webcams"
        ),
        CameraStream(
            "sapporo_snow", "Sapporo Snow Festival", "Sapporo", "Japan",
            43.0621, 141.3544,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Hokkaido winter wonderland",
            "Windy Webcams"
        ),

        // ── USA ──
        CameraStream(
            "times_square", "Times Square Live 24/7", "New York", "USA",
            40.758, -73.9855,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Crossroads of the world",
            "Windy Webcams"
        ),
        CameraStream(
            "central_park", "Central Park Live", "New York", "USA",
            40.7829, -73.9654,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Urban green oasis in Manhattan",
            "Windy Webcams"
        ),
        CameraStream(
            "hollywood", "Hollywood Sign Live Cam", "Los Angeles", "USA",
            34.1341, -118.3215,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic Hollywood landmark",
            "Windy Webcams"
        ),
        CameraStream(
            "vegas_strip", "Las Vegas Strip Night Live", "Las Vegas", "USA",
            36.1147, -115.1728,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Famous Las Vegas strip at night",
            "Windy Webcams"
        ),
        CameraStream(
            "golden_gate", "Golden Gate Bridge Live", "San Francisco", "USA",
            37.8199, -122.4783,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic suspension bridge",
            "Windy Webcams"
        ),
        CameraStream(
            "miami_beach", "Miami Beach Live Cam", "Miami", "USA",
            25.7907, -80.13,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Art Deco beachfront paradise",
            "Windy Webcams"
        ),
        CameraStream(
            "chicago_skyline", "Chicago Skyline Live", "Chicago", "USA",
            41.8781, -87.6298,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Windy city skyline on Lake Michigan",
            "Windy Webcams"
        ),
        CameraStream(
            "seattle_space", "Space Needle Live View", "Seattle", "USA",
            47.6205, -122.3493,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Pacific Northwest icon",
            "Windy Webcams"
        ),
        CameraStream(
            "grand_canyon", "Grand Canyon South Rim", "Grand Canyon", "USA",
            36.1069, -112.1129,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "One of the seven natural wonders",
            "Windy Webcams"
        ),

        // ── FRANCE ──
        CameraStream(
            "eiffel_tower", "Eiffel Tower Live View", "Paris", "France",
            48.8584, 2.2945,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic iron lattice tower",
            "Windy Webcams"
        ),
        CameraStream(
            "louvre", "Louvre Museum Live Cam", "Paris", "France",
            48.8606, 2.3376,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "World's largest art museum",
            "Windy Webcams"
        ),
        CameraStream(
            "nice_promenade", "Nice Promenade Live Cam", "Nice", "France",
            43.6951, 7.266,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "French Riviera boardwalk",
            "Windy Webcams"
        ),
        CameraStream(
            "marseille_vieux", "Vieux Port Marseille Live", "Marseille", "France",
            43.2965, 5.3698,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Ancient Mediterranean port city",
            "Windy Webcams"
        ),

        // ── UK ──
        CameraStream(
            "london_eye", "London Eye Live Cam", "London", "UK",
            51.5033, -0.1195,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Giant observation wheel on Thames",
            "Windy Webcams"
        ),
        CameraStream(
            "big_ben", "Big Ben & Parliament Live", "London", "UK",
            51.5007, -0.1246,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic clock tower",
            "Windy Webcams"
        ),
        CameraStream(
            "edin_castle", "Edinburgh Castle Live View", "Edinburgh", "UK",
            55.9486, -3.2001,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Historic castle on Castle Rock",
            "Windy Webcams"
        ),
        CameraStream(
            "manchester", "Manchester City Centre Live", "Manchester", "UK",
            53.4808, -2.2426,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Industrial revolution heartland",
            "Windy Webcams"
        ),

        // ── ITALY ──
        CameraStream(
            "colosseum", "Colosseum Live Cam", "Rome", "Italy",
            41.8902, 12.4922,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Ancient Roman amphitheater",
            "Windy Webcams"
        ),
        CameraStream(
            "venice_canal", "Grand Canal Venice Live", "Venice", "Italy",
            45.4408, 12.3155,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Waterways of Venice",
            "Windy Webcams"
        ),
        CameraStream(
            "milan_duomo", "Milan Duomo Live View", "Milan", "Italy",
            45.4642, 9.19,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Gothic cathedral masterpiece",
            "Windy Webcams"
        ),
        CameraStream(
            "florence", "Florence Cathedral Live", "Florence", "Italy",
            43.7696, 11.2558,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Birthplace of the Renaissance",
            "Windy Webcams"
        ),
        CameraStream(
            "pisa_tower", "Leaning Tower of Pisa Live", "Pisa", "Italy",
            43.723, 10.3966,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Famous leaning bell tower",
            "Windy Webcams"
        ),

        // ── SPAIN ──
        CameraStream(
            "sagrada", "Sagrada Familia Live", "Barcelona", "Spain",
            41.4036, 2.1744,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Gaudi's unfinished masterpiece",
            "Windy Webcams"
        ),
        CameraStream(
            "madrid_plaza", "Plaza Mayor Madrid Live", "Madrid", "Spain",
            40.4168, -3.7038,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Central plaza of Madrid",
            "Windy Webcams"
        ),
        CameraStream(
            "seville", "Seville Cathedral Live", "Seville", "Spain",
            37.3925, -5.9941,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Largest Gothic cathedral in the world",
            "Windy Webcams"
        ),
        CameraStream(
            "granada", "Alhambra Palace Live", "Granada", "Spain",
            37.1773, -3.5936,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Moorish palace and fortress",
            "Windy Webcams"
        ),

        // ── NETHERLANDS ──
        CameraStream(
            "amsterdam_canal", "Amsterdam Canal Live", "Amsterdam", "Netherlands",
            52.3676, 4.9041,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Historic canal district",
            "Windy Webcams"
        ),
        CameraStream(
            "rotterdam", "Rotterdam Harbour Live", "Rotterdam", "Netherlands",
            51.9244, 4.4777,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Europe's largest port",
            "Windy Webcams"
        ),
        CameraStream(
            "utrecht", "Utrecht City Centre Live", "Utrecht", "Netherlands",
            52.0907, 5.1214,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Charming Dutch city center",
            "Windy Webcams"
        ),

        // ── UAE ──
        CameraStream(
            "burj_khalifa", "Burj Khalifa Live View", "Dubai", "UAE",
            25.1972, 55.2744,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "World's tallest building",
            "Windy Webcams"
        ),
        CameraStream(
            "abu_dhabi", "Sheikh Zayed Grand Mosque", "Abu Dhabi", "UAE",
            24.4128, 54.475,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Architectural marvel in white marble",
            "Windy Webcams"
        ),

        // ── SINGAPORE ──
        CameraStream(
            "marina_bay", "Marina Bay Sands Live", "Singapore", "Singapore",
            1.2834, 103.8607,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Iconic waterfront development",
            "Windy Webcams"
        ),
        CameraStream(
            "sentosa", "Sentosa Island Beach Cam", "Singapore", "Singapore",
            1.2494, 103.8303,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Tropical island resort",
            "Windy Webcams"
        ),

        // ── AUSTRALIA ──
        CameraStream(
            "sydney_opera", "Sydney Opera House Live", "Sydney", "Australia",
            -33.8568, 151.2153,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic architectural marvel",
            "Windy Webcams"
        ),
        CameraStream(
            "melbourne", "Melbourne City Live", "Melbourne", "Australia",
            -37.8136, 144.9631,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Australia's cultural capital",
            "Windy Webcams"
        ),
        CameraStream(
            "great_barrier", "Great Barrier Reef View", "Cairns", "Australia",
            -16.9186, 145.7781,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "World's largest coral reef system",
            "Windy Webcams"
        ),
        CameraStream(
            "perth", "Perth Sunset Live Cam", "Perth", "Australia",
            -31.9505, 115.8605,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Western Australia's sunny capital",
            "Windy Webcams"
        ),

        // ── BRAZIL ──
        CameraStream(
            "rio_christ", "Christ the Redeemer Live", "Rio de Janeiro", "Brazil",
            -22.9519, -43.2105,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic Art Deco statue",
            "Windy Webcams"
        ),
        CameraStream(
            "sao_paulo", "Sao Paulo Skyline Live", "Sao Paulo", "Brazil",
            -23.5505, -46.6333,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Largest city in the Americas",
            "Windy Webcams"
        ),
        CameraStream(
            "salvador", "Salvador Pelourinho Live", "Salvador", "Brazil",
            -12.9714, -38.5014,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Colonial heart of Bahia",
            "Windy Webcams"
        ),
        CameraStream(
            "iguazu", "Iguazu Falls Live Cam", "Foz do Iguacu", "Brazil",
            -25.5162, -54.5881,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "One of the most spectacular waterfalls",
            "Windy Webcams"
        ),

        // ── EGYPT ──
        CameraStream(
            "cairo_pyramids", "Great Pyramids Live Cam", "Cairo", "Egypt",
            29.9792, 31.1342,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Ancient wonders of the world",
            "Windy Webcams"
        ),
        CameraStream(
            "luxor_temple", "Luxor Temple Night View", "Luxor", "Egypt",
            25.6833, 32.65,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Ancient Thebes' magnificent temple",
            "Windy Webcams"
        ),
        CameraStream(
            "sharm", "Sharm El Sheikh Reef Cam", "Sharm El Sheikh", "Egypt",
            27.9158, 34.3299,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Red Sea diving paradise",
            "Windy Webcams"
        ),

        // ── CANADA ──
        CameraStream(
            "cn_tower", "CN Tower Live View", "Toronto", "Canada",
            43.6426, -79.3871,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Tallest free-standing structure",
            "Windy Webcams"
        ),
        CameraStream(
            "vancouver", "Vancouver Waterfront Live", "Vancouver", "Canada",
            49.2827, -123.1207,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Pacific coastal gem",
            "Windy Webcams"
        ),
        CameraStream(
            "montreal", "Montreal Old Port Live", "Montreal", "Canada",
            45.5017, -73.5673,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Historic French-Canadian city",
            "Windy Webcams"
        ),

        // ── GREECE ──
        CameraStream(
            "acropolis", "Acropolis of Athens Live", "Athens", "Greece",
            37.9715, 23.7267,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Ancient citadel on a hill",
            "Windy Webcams"
        ),
        CameraStream(
            "santorini", "Santorini Sunset Live Cam", "Santorini", "Greece",
            36.3932, 25.4615,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Iconic whitewashed houses with blue domes",
            "Windy Webcams"
        ),
        CameraStream(
            "mykonos", "Mykonos Harbour Live", "Mykonos", "Greece",
            37.4467, 25.3289,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Cosmopolitan Greek island",
            "Windy Webcams"
        ),

        // ── TURKEY ──
        CameraStream(
            "istanbul", "Bosphorus Strait Live", "Istanbul", "Turkey",
            41.0082, 28.9784,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Strait connecting Europe and Asia",
            "Windy Webcams"
        ),
        CameraStream(
            "cappadocia", "Cappadocia Balloon Live", "Goreme", "Turkey",
            38.6439, 34.8285,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Fairy chimneys and hot air balloons",
            "Windy Webcams"
        ),
        CameraStream(
            "antalya", "Antalya Marina Live", "Antalya", "Turkey",
            36.8969, 30.7133,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Turkish Riviera paradise",
            "Windy Webcams"
        ),

        // ── GERMANY ──
        CameraStream(
            "berlin_gate", "Brandenburg Gate Live", "Berlin", "Germany",
            52.5163, 13.3777,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Symbol of German unity",
            "Windy Webcams"
        ),
        CameraStream(
            "munich", "Marienplatz Munich Live", "Munich", "Germany",
            48.1375, 11.5753,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Bavarian capital and beer hub",
            "Windy Webcams"
        ),
        CameraStream(
            "cologne", "Cologne Cathedral Live", "Cologne", "Germany",
            50.9413, 6.9583,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Gothic cathedral masterpiece",
            "Windy Webcams"
        ),

        // ── CZECH REPUBLIC ──
        CameraStream(
            "prague_castle", "Prague Castle Live View", "Prague", "Czech Republic",
            50.0909, 14.4,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Largest ancient castle complex",
            "Windy Webcams"
        ),
        CameraStream(
            "cesky", "Cesky Krumlov Live Cam", "Cesky Krumlov", "Czech Republic",
            48.8109, 14.315,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "UNESCO medieval town",
            "Windy Webcams"
        ),

        // ── CHINA ──
        CameraStream(
            "beijing_forbidden", "Forbidden City Live View", "Beijing", "China",
            39.9163, 116.3972,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Ancient imperial palace",
            "Windy Webcams"
        ),
        CameraStream(
            "shanghai_bund", "Shanghai Bund Skyline Live", "Shanghai", "China",
            31.2304, 121.4737,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Futuristic Pudong skyline",
            "Windy Webcams"
        ),
        CameraStream(
            "hong_kong", "Victoria Harbour Live Cam", "Hong Kong", "China",
            22.3193, 114.1694,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Stunning harbour between skyscrapers",
            "Windy Webcams"
        ),
        CameraStream(
            "guangzhou", "Canton Tower Live View", "Guangzhou", "China",
            23.1292, 113.2644,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Southern China mega-city",
            "Windy Webcams"
        ),
        CameraStream(
            "chengdu", "Chengdu Panda Base Live", "Chengdu", "China",
            30.5728, 104.0668,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Home to giant pandas",
            "Windy Webcams"
        ),

        // ── INDIA ──
        CameraStream(
            "taj_mahal", "Taj Mahal Live Cam", "Agra", "India",
            27.1751, 78.0421,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Symbol of eternal love",
            "Windy Webcams"
        ),
        CameraStream(
            "mumbai_gateway", "Gateway of India Live", "Mumbai", "India",
            18.922, 72.8347,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic colonial archway",
            "Windy Webcams"
        ),
        CameraStream(
            "delhi_gate", "India Gate Live View", "New Delhi", "India",
            28.6129, 77.2295,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "War memorial in heart of Delhi",
            "Windy Webcams"
        ),
        CameraStream(
            "jaipur", "Hawa Mahal Live Cam", "Jaipur", "India",
            26.9239, 75.8267,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "The Pink City iconic palace",
            "Windy Webcams"
        ),
        CameraStream(
            "bangalore", "Bangalore Tech Hub Live", "Bangalore", "India",
            12.9716, 77.5946,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "India's Silicon Valley",
            "Windy Webcams"
        ),

        // ── SOUTH KOREA ──
        CameraStream(
            "seoul_tower", "N Seoul Tower Live", "Seoul", "South Korea",
            37.5512, 126.9882,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic tower on Namsan Mountain",
            "Windy Webcams"
        ),
        CameraStream(
            "busan", "Busan Haeundae Beach Cam", "Busan", "South Korea",
            35.1796, 129.0756,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "South Korea summer capital",
            "Windy Webcams"
        ),
        CameraStream(
            "jeju", "Jeju Island Sunrise Live", "Jeju", "South Korea",
            33.4996, 126.5312,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Volcanic island paradise",
            "Windy Webcams"
        ),

        // ── THAILAND ──
        CameraStream(
            "bangkok_palace", "Grand Palace Bangkok Live", "Bangkok", "Thailand",
            13.75, 100.4914,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Spectacular royal palace complex",
            "Windy Webcams"
        ),
        CameraStream(
            "phuket", "Phuket Patong Beach Cam", "Phuket", "Thailand",
            7.8804, 98.3923,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Andaman Sea beach paradise",
            "Windy Webcams"
        ),
        CameraStream(
            "chiang_mai", "Chiang Mai Doi Suthep Live", "Chiang Mai", "Thailand",
            18.7883, 98.9853,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Sacred mountain temple",
            "Windy Webcams"
        ),

        // ── VIETNAM ──
        CameraStream(
            "hanoi", "Hanoi Hoan Kiem Lake Live", "Hanoi", "Vietnam",
            21.0278, 105.8342,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Enchanting capital of Vietnam",
            "Windy Webcams"
        ),
        CameraStream(
            "ho_chi_minh", "Saigon Skyline Live View", "Ho Chi Minh City", "Vietnam",
            10.8231, 106.6297,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Vietnam economic powerhouse",
            "Windy Webcams"
        ),
        CameraStream(
            "ha_long", "Ha Long Bay Cruise View", "Ha Long", "Vietnam",
            20.9101, 107.1839,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Limestone karsts in emerald waters",
            "Windy Webcams"
        ),

        // ── INDONESIA ──
        CameraStream(
            "bali_beach", "Bali Kuta Beach Live Cam", "Bali", "Indonesia",
            -8.7167, 115.1686,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Island of the Gods",
            "Windy Webcams"
        ),
        CameraStream(
            "jakarta", "Jakarta Skyline Live View", "Jakarta", "Indonesia",
            -6.2088, 106.8456,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Sprawling capital of Indonesia",
            "Windy Webcams"
        ),
        CameraStream(
            "yogya", "Borobudur Temple Live", "Yogyakarta", "Indonesia",
            -7.7956, 110.3695,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "World's largest Buddhist temple",
            "Windy Webcams"
        ),

        // ── PHILIPPINES ──
        CameraStream(
            "manila_bay", "Manila Bay Sunset Live", "Manila", "Philippines",
            14.5995, 120.9842,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "World-famous sunset over the bay",
            "Windy Webcams"
        ),
        CameraStream(
            "cebu", "Cebu City Skyline Live", "Cebu", "Philippines",
            10.3157, 123.8854,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Queen City of the South",
            "Windy Webcams"
        ),
        CameraStream(
            "palawan", "Palawan Underground River Cam", "Palawan", "Philippines",
            10.15, 118.85,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "UNESCO world heritage river",
            "Windy Webcams"
        ),

        // ── MALAYSIA ──
        CameraStream(
            "kl_towers", "Petronas Towers Live View", "Kuala Lumpur", "Malaysia",
            3.1579, 101.7118,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic twin towers",
            "Windy Webcams"
        ),
        CameraStream(
            "penang", "Penang George Town Live", "George Town", "Malaysia",
            5.4141, 100.3288,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Colonial architecture and street food",
            "Windy Webcams"
        ),
        CameraStream(
            "langkawi", "Langkawi Sky Bridge Cam", "Langkawi", "Malaysia",
            6.35, 99.8,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Archipelago of 99 islands",
            "Windy Webcams"
        ),

        // ── RUSSIA ──
        CameraStream(
            "moscow_red", "Red Square Live Cam", "Moscow", "Russia",
            55.7558, 37.6173,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Heart of Russia",
            "Windy Webcams"
        ),
        CameraStream(
            "st_pete", "Saint Petersburg Palace Square", "Saint Petersburg", "Russia",
            59.9343, 30.3351,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Venice of the North",
            "Windy Webcams"
        ),
        CameraStream(
            "kazan", "Kazan Kremlin Live View", "Kazan", "Russia",
            55.7986, 49.1064,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "UNESCO Kremlin by the Volga",
            "Windy Webcams"
        ),

        // ── MEXICO ──
        CameraStream(
            "mexico_zocalo", "Zocalo Mexico City Live", "Mexico City", "Mexico",
            19.4326, -99.1332,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Main plaza of the capital",
            "Windy Webcams"
        ),
        CameraStream(
            "cancun", "Cancun Hotel Zone Beach Cam", "Cancun", "Mexico",
            21.1619, -86.8515,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Caribbean beach paradise",
            "Windy Webcams"
        ),
        CameraStream(
            "chichen", "Chichen Itza Pyramid Live", "Chichen Itza", "Mexico",
            20.6843, -88.5678,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Mayan world wonder",
            "Windy Webcams"
        ),

        // ── ARGENTINA ──
        CameraStream(
            "buenos_aires", "Buenos Aires Obelisco Live", "Buenos Aires", "Argentina",
            -34.6037, -58.3816,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Paris of South America",
            "Windy Webcams"
        ),
        CameraStream(
            "mendoza", "Mendoza Vineyards Live View", "Mendoza", "Argentina",
            -32.8895, -68.8458,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Argentina wine country",
            "Windy Webcams"
        ),
        CameraStream(
            "ushuaia", "Ushuaia End of World Cam", "Ushuaia", "Argentina",
            -54.8019, -68.303,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Southernmost city in the world",
            "Windy Webcams"
        ),

        // ── COLOMBIA ──
        CameraStream(
            "bogota", "Bogota Monserrate Live View", "Bogota", "Colombia",
            4.711, -74.0721,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "High-altitude Colombian capital",
            "Windy Webcams"
        ),
        CameraStream(
            "medellin", "Medellin Comuna 13 Live", "Medellin", "Colombia",
            6.2476, -75.5658,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "City of eternal spring",
            "Windy Webcams"
        ),
        CameraStream(
            "cartagena", "Cartagena Old Town Live", "Cartagena", "Colombia",
            10.391, -75.5144,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Caribbean colonial jewel",
            "Windy Webcams"
        ),

        // ── CHILE ──
        CameraStream(
            "santiago", "Santiago Skyline Live View", "Santiago", "Chile",
            -33.4489, -70.6693,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Chilean capital with Andes backdrop",
            "Windy Webcams"
        ),
        CameraStream(
            "valparaiso", "Valparaiso Port Live Cam", "Valparaiso", "Chile",
            -33.0472, -71.6127,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Colorful hillside port city",
            "Windy Webcams"
        ),
        CameraStream(
            "easter_island", "Easter Island Moai Live", "Easter Island", "Chile",
            -27.1127, -109.3497,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Mysterious stone statues",
            "Windy Webcams"
        ),

        // ── PERU ──
        CameraStream(
            "lima", "Lima Malecon Beach Cam", "Lima", "Peru",
            -12.0464, -77.0428,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Peruvian capital on the Pacific",
            "Windy Webcams"
        ),
        CameraStream(
            "cusco", "Cusco Plaza de Armas Live", "Cusco", "Peru",
            -13.532, -71.9675,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Gateway to Machu Picchu",
            "Windy Webcams"
        ),
        CameraStream(
            "machu_picchu", "Machu Picchu Sunrise Live", "Machu Picchu", "Peru",
            -13.1631, -72.545,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Lost city of the Incas",
            "Windy Webcams"
        ),

        // ── SOUTH AFRICA ──
        CameraStream(
            "capetown", "Table Mountain Live Cam", "Cape Town", "South Africa",
            -33.9249, 18.4241,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic flat-topped mountain",
            "Windy Webcams"
        ),
        CameraStream(
            "johannesburg", "Joburg Skyline Live View", "Johannesburg", "South Africa",
            -26.2041, 28.0473,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "South Africa economic hub",
            "Windy Webcams"
        ),
        CameraStream(
            "kruger", "Kruger Safari Wildlife Cam", "Kruger Park", "South Africa",
            -24.367, 31.485,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "World-famous wildlife reserve",
            "Windy Webcams"
        ),

        // ── MOROCCO ──
        CameraStream(
            "marrakech", "Jemaa el-Fnaa Square Live", "Marrakech", "Morocco",
            31.6295, -7.9811,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Vibrant medina and central square",
            "Windy Webcams"
        ),
        CameraStream(
            "casablanca", "Hassan II Mosque Live View", "Casablanca", "Morocco",
            33.5731, -7.5898,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Largest mosque in Africa",
            "Windy Webcams"
        ),
        CameraStream(
            "fes", "Fes Medina Live Cam", "Fes", "Morocco",
            34.0181, -5.0078,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Ancient imperial city",
            "Windy Webcams"
        ),

        // ── KENYA ──
        CameraStream(
            "nairobi", "Nairobi Skyline Live View", "Nairobi", "Kenya",
            -1.2921, 36.8219,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Green city under the sun",
            "Windy Webcams"
        ),
        CameraStream(
            "masai_mara", "Masai Mara Wildebeest Cam", "Masai Mara", "Kenya",
            -1.4906, 35.0081,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "The Great Migration spectacle",
            "Windy Webcams"
        ),
        CameraStream(
            "mombasa", "Mombasa Beach Live Cam", "Mombasa", "Kenya",
            -4.0435, 39.6682,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Indian Ocean coastal paradise",
            "Windy Webcams"
        ),

        // ── NIGERIA ──
        CameraStream(
            "lagos", "Lagos Skyline Live View", "Lagos", "Nigeria",
            6.5244, 3.3792,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Africa's largest city",
            "Windy Webcams"
        ),
        CameraStream(
            "abuja", "Abuja Millennium Tower Live", "Abuja", "Nigeria",
            9.0765, 7.3986,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Purpose-built capital city",
            "Windy Webcams"
        ),

        // ── ISRAEL ──
        CameraStream(
            "jerusalem", "Jerusalem Western Wall Live", "Jerusalem", "Israel",
            31.7767, 35.2345,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Holiest site in Judaism",
            "Windy Webcams"
        ),
        CameraStream(
            "tel_aviv", "Tel Aviv Beach Promenade Cam", "Tel Aviv", "Israel",
            32.0853, 34.7818,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Mediterranean party city",
            "Windy Webcams"
        ),
        CameraStream(
            "haifa", "Haifa Baha'i Gardens Live", "Haifa", "Israel",
            32.794, 34.9896,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Terraced gardens and sea views",
            "Windy Webcams"
        ),

        // ── JORDAN ──
        CameraStream(
            "petra", "Petra Treasury Live View", "Petra", "Jordan",
            30.3285, 35.4444,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Nabatean rock-cut wonder",
            "Windy Webcams"
        ),
        CameraStream(
            "amman", "Amman Citadel Live Cam", "Amman", "Jordan",
            31.954, 35.935,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Jordan modern yet ancient capital",
            "Windy Webcams"
        ),
        CameraStream(
            "wadi_rum", "Wadi Rum Desert Live Cam", "Wadi Rum", "Jordan",
            29.6005, 35.4298,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Martian desert landscapes",
            "Windy Webcams"
        ),

        // ── SWITZERLAND ──
        CameraStream(
            "zurich", "Zurich Lake Live View", "Zurich", "Switzerland",
            47.3717, 8.542,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Banking capital on Lake Zurich",
            "Windy Webcams"
        ),
        CameraStream(
            "geneva", "Geneva Jet d'Eau Live Cam", "Geneva", "Switzerland",
            46.2044, 6.1432,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "City of peace and diplomacy",
            "Windy Webcams"
        ),
        CameraStream(
            "lucerne", "Lucerne Chapel Bridge Live", "Lucerne", "Switzerland",
            47.0502, 8.3093,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Medieval wooden bridge over Reuss",
            "Windy Webcams"
        ),

        // ── AUSTRIA ──
        CameraStream(
            "vienna", "Vienna Schoenbrunn Palace Cam", "Vienna", "Austria",
            48.2082, 16.3738,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Imperial Habsburg palace",
            "Windy Webcams"
        ),
        CameraStream(
            "salzburg", "Salzburg Fortress Live View", "Salzburg", "Austria",
            47.8095, 13.055,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Mozart birthplace",
            "Windy Webcams"
        ),
        CameraStream(
            "innsbruck", "Innsbruck Alps Live Cam", "Innsbruck", "Austria",
            47.2692, 11.4041,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Capital of the Alps",
            "Windy Webcams"
        ),

        // ── SWEDEN ──
        CameraStream(
            "stockholm", "Stockholm Gamla Stan Live", "Stockholm", "Sweden",
            59.3293, 18.0686,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Venice of the North",
            "Windy Webcams"
        ),
        CameraStream(
            "gothenburg", "Gothenburg Harbour Live View", "Gothenburg", "Sweden",
            57.7089, 11.9746,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Sweden second city",
            "Windy Webcams"
        ),
        CameraStream(
            "abisko", "Abisko Northern Lights Cam", "Abisko", "Sweden",
            68.3496, 18.831,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "One of the best places to see aurora",
            "Windy Webcams"
        ),

        // ── NORWAY ──
        CameraStream(
            "oslo", "Oslo Opera House Live View", "Oslo", "Norway",
            59.9139, 10.7522,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Sleek modern opera house",
            "Windy Webcams"
        ),
        CameraStream(
            "bergen", "Bergen Bryggen Wharf Live", "Bergen", "Norway",
            60.3913, 5.3221,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Colorful Hanseatic wharf",
            "Windy Webcams"
        ),
        CameraStream(
            "tromso", "Tromso Arctic Cathedral Cam", "Tromso", "Norway",
            69.6489, 18.9551,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Gateway to the Arctic",
            "Windy Webcams"
        ),

        // ── DENMARK ──
        CameraStream(
            "copenhagen", "Nyhavn Copenhagen Live View", "Copenhagen", "Denmark",
            55.6761, 12.5683,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Colorful 17th-century canal",
            "Windy Webcams"
        ),
        CameraStream(
            "aarhus", "Aarhus ARoS Museum Cam", "Aarhus", "Denmark",
            56.1629, 10.2039,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Denmark second city",
            "Windy Webcams"
        ),

        // ── FINLAND ──
        CameraStream(
            "helsinki", "Helsinki Senate Square Live", "Helsinki", "Finland",
            60.1699, 24.9384,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Neoclassical heart of Helsinki",
            "Windy Webcams"
        ),
        CameraStream(
            "rovaniemi", "Rovaniemi Santa Village Cam", "Rovaniemi", "Finland",
            66.5439, 25.847,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Official hometown of Santa Claus",
            "Windy Webcams"
        ),

        // ── IRELAND ──
        CameraStream(
            "dublin", "Dublin Temple Bar Live Cam", "Dublin", "Ireland",
            53.3498, -6.2603,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Cultural quarter of the capital",
            "Windy Webcams"
        ),
        CameraStream(
            "cliffs_moher", "Cliffs of Moher Live View", "Cliffs of Moher", "Ireland",
            52.9718, -9.4294,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Majestic Atlantic sea cliffs",
            "Windy Webcams"
        ),

        // ── PORTUGAL ──
        CameraStream(
            "lisbon", "Lisbon Belem Tower Live", "Lisbon", "Portugal",
            38.7223, -9.1393,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "UNESCO tower by the Tagus",
            "Windy Webcams"
        ),
        CameraStream(
            "porto", "Porto Ribeira District Live", "Porto", "Portugal",
            41.1579, -8.6291,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Port wine capital on the Douro",
            "Windy Webcams"
        ),
        CameraStream(
            "algarve", "Algarve Benagil Cave Cam", "Benagil", "Portugal",
            37.0891, -8.4259,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Stunning sea cave on the coast",
            "Windy Webcams"
        ),

        // ── POLAND ──
        CameraStream(
            "warsaw", "Warsaw Old Town Live View", "Warsaw", "Poland",
            52.2297, 21.0122,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Meticulously rebuilt old town",
            "Windy Webcams"
        ),
        CameraStream(
            "krakow", "Krakow Main Square Live Cam", "Krakow", "Poland",
            50.0647, 19.945,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Medieval heart of Poland",
            "Windy Webcams"
        ),
        CameraStream(
            "gdansk", "Gdansk Neptune Fountain Live", "Gdansk", "Poland",
            54.352, 18.6466,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Baltic Sea pearl",
            "Windy Webcams"
        ),

        // ── HUNGARY ──
        CameraStream(
            "budapest", "Budapest Parliament Live View", "Budapest", "Hungary",
            47.4979, 19.0402,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Magnificent Neo-Gothic parliament",
            "Windy Webcams"
        ),
        CameraStream(
            "lake_balaton", "Lake Balaton Tihany Cam", "Tihany", "Hungary",
            46.9137, 17.887,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Central Europe's largest lake",
            "Windy Webcams"
        ),

        // ── CROATIA ──
        CameraStream(
            "dubrovnik", "Dubrovnik Old Town Live", "Dubrovnik", "Croatia",
            42.6419, 18.1099,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Pearl of the Adriatic",
            "Windy Webcams"
        ),
        CameraStream(
            "split", "Split Diocletian Palace Cam", "Split", "Croatia",
            43.5081, 16.4402,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Ancient Roman palace-city",
            "Windy Webcams"
        ),
        CameraStream(
            "plitvice", "Plitvice Lakes Waterfall Cam", "Plitvice", "Croatia",
            44.8805, 15.616,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Turquoise lakes and cascading falls",
            "Windy Webcams"
        ),

        // ── ROMANIA ──
        CameraStream(
            "bucharest", "Bucharest Palace Parliament Live", "Bucharest", "Romania",
            44.4268, 26.1025,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Second largest building in the world",
            "Windy Webcams"
        ),
        CameraStream(
            "brasov", "Brasov Council Square Live", "Brasov", "Romania",
            45.6426, 25.5887,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Medieval Transylvanian city",
            "Windy Webcams"
        ),

        // ── NEW ZEALAND ──
        CameraStream(
            "auckland", "Auckland Sky Tower Live View", "Auckland", "New Zealand",
            -36.8485, 174.7633,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Tallest structure in the southern hemisphere",
            "Windy Webcams"
        ),
        CameraStream(
            "queenstown", "Queenstown Remarkables Live", "Queenstown", "New Zealand",
            -45.0312, 168.6626,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Adventure capital of New Zealand",
            "Windy Webcams"
        ),
        CameraStream(
            "rotorua", "Rotorua Geothermal Live Cam", "Rotorua", "New Zealand",
            -38.1368, 176.2497,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Geothermal wonderland and Maori culture",
            "Windy Webcams"
        ),

        // ── CUBA ──
        CameraStream(
            "havana", "Havana Malecon Live Cam", "Havana", "Cuba",
            23.1136, -82.3666,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Iconic seaside promenade",
            "Windy Webcams"
        ),
        CameraStream(
            "varadero", "Varadero Beach Live View", "Varadero", "Cuba",
            23.1569, -81.2608,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Stunning Caribbean beach resort",
            "Windy Webcams"
        ),

        // ── COSTA RICA ──
        CameraStream(
            "san_jose", "San Jose Central Park Live", "San Jose", "Costa Rica",
            9.9281, -84.0907,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Capital of eco-tourism",
            "Windy Webcams"
        ),
        CameraStream(
            "arenal", "Arenal Volcano Live Cam", "La Fortuna", "Costa Rica",
            10.4743, -84.6461,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Perfectly conical active volcano",
            "Windy Webcams"
        ),

        // ── ICELAND ──
        CameraStream(
            "reykjavik", "Reykjavik Hallgrimskirkja Live", "Reykjavik", "Iceland",
            64.1466, -21.9425,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic church overlooking the city",
            "Windy Webcams"
        ),
        CameraStream(
            "vik", "Vik Black Sand Beach Cam", "Vik", "Iceland",
            63.4183, -19.006,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Dramatic black sand beach",
            "Windy Webcams"
        ),
        CameraStream(
            "blue_lagoon", "Blue Lagoon Geothermal Spa", "Grindavik", "Iceland",
            63.8803, -22.4495,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Iconic geothermal spa in lava fields",
            "Windy Webcams"
        ),

        // ── SRI LANKA ──
        CameraStream(
            "colombo", "Colombo Galle Face Green Cam", "Colombo", "Sri Lanka",
            6.9271, 79.8612,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Coastal capital with colonial charm",
            "Windy Webcams"
        ),
        CameraStream(
            "kandy", "Kandy Temple of Tooth Live", "Kandy", "Sri Lanka",
            7.2906, 80.6337,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Sacred Buddhist temple",
            "Windy Webcams"
        ),
        CameraStream(
            "galle", "Galle Fort Lighthouse Live", "Galle", "Sri Lanka",
            6.027, 80.2169,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "UNESCO Dutch colonial fort",
            "Windy Webcams"
        ),

        // ── NEPAL ──
        CameraStream(
            "kathmandu", "Kathmandu Durbar Square Live", "Kathmandu", "Nepal",
            27.7172, 85.324,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Historic royal square",
            "Windy Webcams"
        ),
        CameraStream(
            "pokhara", "Pokhara Phewa Lake Cam", "Pokhara", "Nepal",
            28.2096, 83.9856,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Gateway to the Annapurna range",
            "Windy Webcams"
        ),

        // ── TAIWAN ──
        CameraStream(
            "taipei_101", "Taipei 101 Skyline Live View", "Taipei", "Taiwan",
            25.033, 121.5654,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Iconic bamboo-shaped skyscraper",
            "Windy Webcams"
        ),
        CameraStream(
            "kaohsiung", "Kaohsiung Pier-2 Art Center", "Kaohsiung", "Taiwan",
            22.6273, 120.3014,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Southern Taiwan cultural port",
            "Windy Webcams"
        ),

        // ── ECUADOR ──
        CameraStream(
            "quito", "Quito Panecillo Hill Live", "Quito", "Ecuador",
            -0.1807, -78.4678,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Highest official capital city",
            "Windy Webcams"
        ),
        CameraStream(
            "galapagos", "Galapagos Turtle Bay Cam", "Galapagos", "Ecuador",
            -0.7439, -90.319,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Darwin evolutionary laboratory",
            "Windy Webcams"
        ),

        // ── PANAMA ──
        CameraStream(
            "panama_canal", "Panama Canal Miraflores Live", "Panama City", "Panama",
            8.9974, -79.5915,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Engineering marvel connecting oceans",
            "Windy Webcams"
        ),
        CameraStream(
            "bocas", "Bocas del Toro Beach Cam", "Bocas del Toro", "Panama",
            9.3406, -82.2414,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Caribbean island paradise",
            "Windy Webcams"
        ),

        // ── ETHIOPIA ──
        CameraStream(
            "addis", "Addis Ababa Skyline Live View", "Addis Ababa", "Ethiopia",
            9.032, 38.7469,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Capital of the Horn of Africa",
            "Windy Webcams"
        ),
        CameraStream(
            "lalibela", "Lalibela Rock Churches Cam", "Lalibela", "Ethiopia",
            12.0324, 39.041,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Monolithic rock-hewn churches",
            "Windy Webcams"
        ),

        // ── TANZANIA ──
        CameraStream(
            "kilimanjaro", "Mount Kilimanjaro Base Cam", "Moshi", "Tanzania",
            -3.0674, 37.3556,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Roof of Africa",
            "Windy Webcams"
        ),
        CameraStream(
            "zanzibar", "Zanzibar Stone Town Live Cam", "Zanzibar", "Tanzania",
            -6.1659, 39.2026,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Spice island historic heart",
            "Windy Webcams"
        ),

        // ── MYANMAR ──
        CameraStream(
            "bagan", "Bagan Sunrise Temple Cam", "Bagan", "Myanmar",
            21.1722, 94.8607,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Thousands of ancient temples",
            "Windy Webcams"
        ),
        CameraStream(
            "yangon", "Yangon Shwedagon Pagoda Live", "Yangon", "Myanmar",
            16.7984, 96.1497,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Golden pagoda city",
            "Windy Webcams"
        ),

        // ── CAMBODIA ──
        CameraStream(
            "angkor_wat", "Angkor Wat Sunrise Live", "Siem Reap", "Cambodia",
            13.4125, 103.867,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "World's largest religious monument",
            "Windy Webcams"
        ),
        CameraStream(
            "phnom_penh", "Phnom Penh Royal Palace Cam", "Phnom Penh", "Cambodia",
            11.5683, 104.9213,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Cambodian royal residence",
            "Windy Webcams"
        ),

        // ── URUGUAY ──
        CameraStream(
            "montevideo", "Montevideo Rambla Live Cam", "Montevideo", "Uruguay",
            -34.9011, -56.1645,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "South American coastal promenade",
            "Windy Webcams"
        ),
        CameraStream(
            "punta", "Punta del Este Beach Cam", "Punta del Este", "Uruguay",
            -34.9695, -54.9485,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Glamorous beach resort",
            "Windy Webcams"
        ),

        // ── DOMINICAN REPUBLIC ──
        CameraStream(
            "santo_domingo", "Santo Domingo Zona Colonial Cam", "Santo Domingo", "Dominican Republic",
            18.4861, -69.9312,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "First European settlement in Americas",
            "Windy Webcams"
        ),
        CameraStream(
            "punta_cana", "Punta Cana Beach Front Cam", "Punta Cana", "Dominican Republic",
            18.56, -68.3725,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Caribbean resort paradise",
            "Windy Webcams"
        ),

        // ── BAHAMAS ──
        CameraStream(
            "nassau", "Nassau Paradise Island Cam", "Nassau", "Bahamas",
            25.0343, -77.3963,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Pristine Caribbean island",
            "Windy Webcams"
        ),

        // ── OMAN ──
        CameraStream(
            "muscat", "Muscat Sultan Qaboos Grand Mosque", "Muscat", "Oman",
            23.588, 58.3829,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "Architectural masterpiece mosque",
            "Windy Webcams"
        ),
        CameraStream(
            "salalah", "Salalah Khareef Season Cam", "Salalah", "Oman",
            17.0256, 54.0885,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Nature", "Tropical monsoon paradise in Arabia",
            "Windy Webcams"
        ),

        // ── QATAR ──
        CameraStream(
            "doha", "Doha Corniche Skyline Live", "Doha", "Qatar",
            25.2854, 51.531,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Futuristic Arabian Gulf skyline",
            "Windy Webcams"
        ),

        // ── GEORGIA ──
        CameraStream(
            "tbilisi", "Tbilisi Old Town Live View", "Tbilisi", "Georgia",
            41.7151, 44.8271,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Colorful capital at crossroads of Europe and Asia",
            "Windy Webcams"
        ),
        CameraStream(
            "kutaisi", "Kutaisi Gelati Monastery Cam", "Kutaisi", "Georgia",
            42.2676, 42.6884,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Landmark", "UNESCO monastery complex",
            "Windy Webcams"
        ),

        // ── MALDIVES ──
        CameraStream(
            "male", "Male Island Harbour Live Cam", "Male", "Maldives",
            4.1755, 73.5093,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "Beach", "Tropical island capital",
            "Windy Webcams"
        ),

        // ── ARMENIA ──
        CameraStream(
            "yerevan", "Yerevan Republic Square Live", "Yerevan", "Armenia",
            40.1792, 44.4991,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Pink city capital of Armenia",
            "Windy Webcams"
        ),

        // ── KAZAKHSTAN ──
        CameraStream(
            "almaty", "Almaty Mountains Live View", "Almaty", "Kazakhstan",
            43.222, 76.8512,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Former capital surrounded by Tian Shan mountains",
            "Windy Webcams"
        ),

        // ── BOLIVIA ──
        CameraStream(
            "la_paz", "La Paz Cable Car Live Cam", "La Paz", "Bolivia",
            -16.5, -68.15,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "World's highest administrative capital",
            "Windy Webcams"
        ),

        // ── LEBANON ──
        CameraStream(
            "beirut", "Beirut Corniche Live View", "Beirut", "Lebanon",
            33.8938, 35.5018,
            "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=400",
            "", StreamType.HLS, "",
            "City", "Paris of the Middle East",
            "Windy Webcams"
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