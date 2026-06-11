package com.example.ui.utils

data class EventPhoto(
    val id: Int,
    val title: String,
    val category: String,
    val imageUrl: String,
    val description: String,
    val isPopular: Boolean = false,
    val isRecent: Boolean = false,
    val isRealSite: Boolean = false,
    val siteName: String = "",
    val tags: List<String> = emptyList()
)

data class MakeupService(
    val name: String,
    val tigerPrice: Double,
    val marketPrice: Double,
    val description: String
)

data class ActiveSchedule(
    val id: Int,
    val hallName: String,
    val dates: String,
    val eventType: String,
    val location: String,
    val status: String // "Completed", "In Progress", "Upcoming"
)

object EventData {

    val categories = listOf(
        "Floral Decorations",
        "Lighting and Drapes",
        "Balloon Decorations",
        "Stage Setup",
        "Entrance Decorations",
        "Table Centerpieces",
        "Photo Booth Setup",
        "Theme Decorations",
        "Premium Marigold & Jasmine Drapes",
        "Signature Exotic Orchid Layouts",
        "Royal Marriage Mandap Decors",
        "Imperial Wedding Entrance Arches",
        "Bridal Makeup & Styling"
    )

    val activeSchedules = listOf(
        ActiveSchedule(1, "Radha Krishna Convention Hall", "Oct 1 & 2, 2025", "Grand Wedding Floral", "JP Nagar, Bangalore", "Completed"),
        ActiveSchedule(2, "Taj Bangalore Hotel Mandap", "Today & Tomorrow", "Premium Jasmine Stage Setup", "Devenahalli, Bangalore", "In Progress"),
        ActiveSchedule(3, "Sheesh Mahal Palace Grounds", "Next Weekend", "Royale Marigold & Orchids", "Sadashivanagar, Bangalore", "Upcoming"),
        ActiveSchedule(4, "White Petals Hall", "18-19 Oct 2025", "Drape Walls & Chandeliers", " Palace Grounds, Bangalore", "Upcoming")
    )

    val makeupServices = listOf(
        MakeupService("Traditional South Indian Bridal", 12000.0, 18000.0, "Complete water-proof HD bridal makeup, luxury hairstyle styled with temple jewelry, fresh jasmine flower drapes and saree draping."),
        MakeupService("Reception Modern Dewy Makeup", 9500.0, 14000.0, "Glowy HD base with soft glam eyes, contemporary hair updos/curls, and dupatta draping."),
        MakeupService("Engagement / Haldi Soft Glam", 6500.0, 9500.0, "Natural fresh matte look with long-lasting styling, braid with baby breath flora, and elegant styling."),
        MakeupService("Classic Saree Draping & Hair styling", 3000.0, 5000.0, "Professional hair braiding using traditional accessories/flowers plus impeccable silk saree pleating/draping."),
        MakeupService("Premium Airbrush HD Bridal Elite", 16500.0, 25000.0, "Ultimate flawless high-definition airbrush finish, intricate crown braid, silk saree pleating, and deluxe accessory coordination."),
        MakeupService("Luxury Celebrities Glass-Glow Style", 19500.0, 32000.0, "Super-hydrating premium base prep, signature glass-skin dewy finish, stylish contemporary curls embellished with imported fresh flora."),
        MakeupService("Groom Elegant HD Grooming", 4500.0, 7500.0, "Matte camera-ready complexion correction, professional anti-shine hair setting, and precise outfit draping.")
    )

    val photos = listOf(
        // Floral Decorations
        EventPhoto(
            id = 11,
            title = "Royal South Indian Marigold Entrance",
            category = "Floral Decorations",
            imageUrl = "https://images.unsplash.com/photo-1595181895664-22b62237eb39?auto=format&fit=crop&w=600&q=80",
            description = "Rich yellow and orange marigold flowers elegantly draped as a welcoming arch with hanging brass lamps.",
            isPopular = true,
            isRealSite = true,
            siteName = "Malleswaram Temple Hall"
        ),
        EventPhoto(
            id = 12,
            title = "Rose & Jasmine Stage Backdrop",
            category = "Floral Decorations",
            imageUrl = "https://images.unsplash.com/photo-1525253086316-d0c936c814f8?auto=format&fit=crop&w=600&q=80",
            description = "Solid dense panel of red roses intertwined with strings of fragrant white jasmines.",
            isRecent = true,
            isRealSite = true,
            siteName = "Radha Krishna Hall"
        ),
        EventPhoto(
            id = 13,
            title = "Traditional Kolam Flower Rangoli",
            category = "Floral Decorations",
            imageUrl = "https://images.unsplash.com/photo-1544816155-12df9643f363?auto=format&fit=crop&w=600&q=80",
            description = "Incredible flowery carpet of marigold petals, white dahlia, and pink rose rings on the floor.",
            isPopular = true,
            isRealSite = true,
            siteName = "Koramangala Vivaha Mandapa"
        ),

        // Lighting and Drapes
        EventPhoto(
            id = 21,
            title = "Golden Fairy Lights Canopy",
            category = "Lighting and Drapes",
            imageUrl = "https://images.unsplash.com/photo-1517457373958-b7bdd4587205?auto=format&fit=crop&w=600&q=80",
            description = "Breathtaking arrangement of warm white LED threads forming a starry ceiling over a garden event.",
            isPopular = true
        ),
        EventPhoto(
            id = 22,
            title = "Royal Purple & Cream Drapes",
            category = "Lighting and Drapes",
            imageUrl = "https://images.unsplash.com/photo-1505232458627-41072f434993?auto=format&fit=crop&w=600&q=80",
            description = "Heavy custom drapes meticulously pleated with warm ambient spot lighting.",
            isRecent = true,
            isRealSite = true,
            siteName = "Taj Bangalore Banquet"
        ),

        // Balloon Decorations
        EventPhoto(
            id = 31,
            title = "Pastel Balloon Arch & Clouds",
            category = "Balloon Decorations",
            imageUrl = "https://images.unsplash.com/photo-1530103862676-de8c9debad1d?auto=format&fit=crop&w=600&q=80",
            description = "Organic matte balloon setup featuring peach, dusty rose, and sand colors for a premium vibe.",
            isPopular = true,
            isRealSite = true,
            siteName = "JP Nagar Club House"
        ),
        EventPhoto(
            id = 32,
            title = "Stardust Birthday Backdrop",
            category = "Balloon Decorations",
            imageUrl = "https://images.unsplash.com/photo-1464366400600-7168b8af9bc3?auto=format&fit=crop&w=600&q=80",
            description = "Whimsical backdrop pairing metallic gold balloons with high-contrast starry lights.",
            isRecent = true
        ),

        // Stage Setup
        EventPhoto(
            id = 41,
            title = "Baroque Golden Mandapa Stage",
            category = "Stage Setup",
            imageUrl = "https://images.unsplash.com/photo-1519741497674-611481863552?auto=format&fit=crop&w=600&q=80",
            description = "Grand golden pillars framed with heavy floral garlands and premium central sofas for the bride & groom.",
            isPopular = true,
            isRealSite = true,
            siteName = "Palace Grounds Main Stage"
        ),

        // Entrance Decorations
        EventPhoto(
            id = 51,
            title = "Temple Sanctuary Style Entrance",
            category = "Entrance Decorations",
            imageUrl = "https://images.unsplash.com/photo-1605276374104-dee2a0ed3cd6?auto=format&fit=crop&w=600&q=80",
            description = "Enchanting mango leave braids, banana barks, and brass pots overflowing with fresh marigold strings.",
            isRecent = true,
            isRealSite = true,
            siteName = "Indiranagar Home Inauguration"
        ),

        // Table Centerpieces
        EventPhoto(
            id = 61,
            title = "Antique Brass Uruli Tablepiece",
            category = "Table Centerpieces",
            imageUrl = "https://images.unsplash.com/photo-1507504038482-7621c518ce65?auto=format&fit=crop&w=600&q=80",
            description = "Traditional floating rose petals and lit candles in an antique polished brass bowl.",
            isPopular = true
        ),

        // Photo Booth Setup
        EventPhoto(
            id = 71,
            title = "Vintage Floral Bicycle & Swing",
            category = "Photo Booth Setup",
            imageUrl = "https://images.unsplash.com/photo-1513151233558-d860c5398176?auto=format&fit=crop&w=600&q=80",
            description = "Rustic decorated swing framed in pink wisterias and a decorated miniature white bicycle.",
            isRecent = true,
            isRealSite = true,
            siteName = "Gowda Farms"
        ),

        // Theme Decorations
        EventPhoto(
            id = 81,
            title = "Varalakshmi Vratham Sacred Alcove",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1552590635-27c2c21287f5?auto=format&fit=crop&w=600&q=80",
            description = "Beautiful Ganesha statue and shrine, adorned with dense yellow marigolds, coconut shells, and handwoven drapes.",
            isPopular = true,
            isRealSite = true,
            siteName = "Sheshadripuram Residence"
        ),

        // Bridal Makeup & Styling
        EventPhoto(
            id = 91,
            title = "Classic South Indian Temple Braid",
            category = "Bridal Makeup & Styling",
            imageUrl = "https://images.unsplash.com/photo-1621574539437-4b7cb63120b8?auto=format&fit=crop&w=600&q=80",
            description = "Long traditional braid decorated with red temple sun-moon jewels (Choti), white jasmine rings, and a golden crest.",
            isPopular = true,
            isRealSite = true,
            siteName = "Bridal Suite, Taj West End"
        ),
        EventPhoto(
            id = 92,
            title = "Stunning Kajal Glow & Silk Pleating",
            category = "Bridal Makeup & Styling",
            imageUrl = "https://images.unsplash.com/photo-1621184455862-c163dfb30e0f?auto=format&fit=crop&w=600&q=80",
            description = "Royal HD makeup highlighting soft smudge-proof kohled eyes, radiant rich bronze blush, and a perfectly pleated Kanjeevaram silk saree.",
            isRecent = true,
            isRealSite = true,
            siteName = "Srinagar Grand Mandap"
        ),
        EventPhoto(
            id = 101,
            title = "Luxurious Jasmine Garland Curtains",
            category = "Premium Marigold & Jasmine Drapes",
            imageUrl = "https://images.unsplash.com/photo-1561181286-d3fee7d55364?auto=format&fit=crop&w=600&q=80",
            description = "Heavy layered fragrant jasmine ropes draped gracefully across a broad golden entrance frame.",
            isPopular = true,
            isRealSite = true,
            siteName = "White Petals Banquet"
        ),
        EventPhoto(
            id = 102,
            title = "Cascade White Orchids Backdrop",
            category = "Signature Exotic Orchid Layouts",
            imageUrl = "https://images.unsplash.com/photo-1526047932273-341f2a7631f9?auto=format&fit=crop&w=600&q=80",
            description = "Breathtaking floor-to-ceiling cascade of pure white dendrobium orchids with warm amber spotlighting.",
            isRecent = true,
            isRealSite = true,
            siteName = "ITC Gardenia Pavilion"
        ),
        EventPhoto(
            id = 103,
            title = "Grand Maharaja Heritage Mandapa",
            category = "Royal Marriage Mandap Decors",
            imageUrl = "https://images.unsplash.com/photo-1511285560929-80b456fea0bc?auto=format&fit=crop&w=600&q=80",
            description = "Stately hand-carved pillars crowned by thick rings of red roses, yellow carnations and lush greens.",
            isPopular = true,
            isRealSite = true,
            siteName = "Palace Grounds Kings Court"
        ),
        EventPhoto(
            id = 104,
            title = "Imperial Brass Urns & Flower Arch",
            category = "Imperial Wedding Entrance Arches",
            imageUrl = "https://images.unsplash.com/photo-1519225495810-7512c696505a?auto=format&fit=crop&w=600&q=80",
            description = "Traditional welcoming frame boasting giant polished brass urlis, marigold strings, and colorful hanging lamps.",
            isRecent = true,
            isRealSite = true,
            siteName = "Leela Palace Grand Hall"
        ),
        EventPhoto(
            id = 105,
            title = "Premium Airbrush HD Flawless Look",
            category = "Bridal Makeup & Styling",
            imageUrl = "https://images.unsplash.com/photo-1487412720507-e7ab37603c6f?auto=format&fit=crop&w=600&q=80",
            description = "Perfect airbrush facial finish, highly waterproof, glowing and paired with traditional custom gold temple forehead jewelry.",
            isPopular = true,
            isRealSite = true,
            siteName = "Taj West End bridal parlour"
        ),
        EventPhoto(
            id = 106,
            title = "Traditional Jasmine Braid & Hair Art",
            category = "Bridal Makeup & Styling",
            imageUrl = "https://images.unsplash.com/photo-1596462502278-27bfdc403348?auto=format&fit=crop&w=600&q=80",
            description = "Intricately woven fresh white jasmine garlands enveloping a long braided hairstyle, with subtle gold ornamental pins.",
            isRecent = true,
            isRealSite = true,
            siteName = "Gowda Palace suite"
        ),
        EventPhoto(
            id = 107,
            title = "Dewy Reception Soft Glam Look",
            category = "Bridal Makeup & Styling",
            imageUrl = "https://images.unsplash.com/photo-1522335789203-aabd1fc54bc9?auto=format&fit=crop&w=600&q=80",
            description = "Flawless soft dewy glow base with glittering gold eyeshadow and nude lips, ideal for modern receptions.",
            isPopular = false,
            isRecent = true
        ),
        EventPhoto(
            id = 108,
            title = "Elite Saree Pleating & Silk Draping",
            category = "Bridal Makeup & Styling",
            imageUrl = "https://images.unsplash.com/photo-1610030469983-98e550d6193c?auto=format&fit=crop&w=600&q=80",
            description = "Perfect symmetrical folding of a royal crimson silk saree, pinned elegantly with a gold designer brooch.",
            isRealSite = true,
            siteName = "Convention Hall JP Nagar"
        ),
        EventPhoto(
            id = 109,
            title = "Elegant Groom HD Face Grooming",
            category = "Bridal Makeup & Styling",
            imageUrl = "https://images.unsplash.com/photo-1507679799987-c73779587ccf?auto=format&fit=crop&w=600&q=80",
            description = "Clean, matte anti-glare complexion alignment paired with a sharp side-parted coiffure hairdo and traditional sherwani styling.",
            isPopular = true
        ),
        // Additional Ganesha and Home Renovation items for the user
        EventPhoto(
            id = 110,
            title = "Royal Ganesha Lotus Stage Devotional",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1609137144813-91b64ff1bffd?auto=format&fit=crop&w=600&q=80",
            description = "Premium Pink Lotus theme setup around Lord Ganesha golden idol, decorated with fresh lotus garlands & jasmines, perfect for Ganesha festivals.",
            isRecent = true,
            isRealSite = true,
            siteName = "Bannerghatta Residential Hall"
        ),
        EventPhoto(
            id = 111,
            title = "Traditional Griha Pravesh Entrance Mango Garland",
            category = "Entrance Decorations",
            imageUrl = "https://images.unsplash.com/photo-1582268611958-ebfd161ef9cf?auto=format&fit=crop&w=600&q=80",
            description = "Exquisite traditional entry arch featuring fresh mango leaves braids, thick marigold flower ropes, and banana trunks, specifically for Bangalore house warming ceremonies.",
            isPopular = true,
            isRealSite = true,
            siteName = "Whitefield Elite Villa"
        ),
        EventPhoto(
            id = 112,
            title = "Grand Stage Ganapati Festival Theme Decor",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1562157873-818bc0726f68?auto=format&fit=crop&w=600&q=80",
            description = "Majestic public assembly stage backdrop for Ganesh Utsav featuring intricate flower sculptures and vibrant lighting.",
            isPopular = false,
            isRecent = true
        ),
        // -------------------------------------------------------------
        // NEW EVENT PHOTOS SUBMITTED BY THE USER
        // -------------------------------------------------------------
        EventPhoto(
            id = 201,
            title = "Blush Wisteria & Royal Gold Sofa Mandap",
            category = "Stage Setup",
            imageUrl = "https://images.unsplash.com/photo-1519741497674-611481863552?auto=format&fit=crop&w=600&q=80",
            description = "Grand pink and ivory fabric curtains adorned with a cascading ceiling canopy of blush wisteria and premium gold-carved sofa seatings, captured on an authentic site.",
            isPopular = true,
            isRecent = false,
            isRealSite = true,
            siteName = "Pragati Kalyana Mantapa"
        ),
        EventPhoto(
            id = 202,
            title = "Ombre Floral Pillars Garden Archway",
            category = "Entrance Decorations",
            imageUrl = "https://images.unsplash.com/photo-1523438885200-e635ba2c371e?auto=format&fit=crop&w=600&q=80",
            description = "Elegant outdoor garden pillars tightly layered in an ombre pattern of orange, pink, cream, and red roses, flanked by pristine white seating.",
            isPopular = false,
            isRecent = true,
            isRealSite = true,
            siteName = "Palace Grounds Garden Arena"
        ),
        EventPhoto(
            id = 203,
            title = "Triple Chandelier Shimmer Stage Backdrop",
            category = "Lighting and Drapes",
            imageUrl = "https://images.unsplash.com/photo-1519225495810-7512c696505a?auto=format&fit=crop&w=600&q=80",
            description = "Ultra-premium pastel peach stage draping styled with three large tier-candle crystal chandeliers and symmetric floral side stands.",
            isPopular = true,
            isRecent = true,
            isRealSite = true,
            siteName = "Taj West End Grand Ballroom"
        ),
        EventPhoto(
            id = 204,
            title = "Imperial Emerald & Gold Stage Accent",
            category = "Stage Setup",
            imageUrl = "https://images.unsplash.com/photo-1469371670807-013ccf25f16a?auto=format&fit=crop&w=600&q=80",
            description = "Chic deep green grass foliage panels centered with golden grid geometric accents, twin crystal chandeliers, and classic velvet baroque seatings.",
            isPopular = true,
            isRecent = true,
            isRealSite = true,
            siteName = "Leela Palace Grand Hall"
        ),
        EventPhoto(
            id = 205,
            title = "Illuminated Lotus Memory Cube Stand",
            category = "Photo Booth Setup",
            imageUrl = "https://images.unsplash.com/photo-1478812954026-9c750f0e89fc?auto=format&fit=crop&w=600&q=80",
            description = "Interactive wedding photo-corner showcasing stacked monochrome memory boards, styled with tall glowing designer lotus floor lamps.",
            isPopular = false,
            isRecent = true,
            isRealSite = true,
            siteName = "Gowda Farms Lawn Arena"
        ),
        EventPhoto(
            id = 206,
            title = "Royal Marigold & Rose Gazebo Mandap",
            category = "Royal Marriage Mandap Decors",
            imageUrl = "https://images.unsplash.com/photo-1507504038482-7621c518ce65?auto=format&fit=crop&w=600&q=80",
            description = "A magnificent outdoor round gazebo dome heavily layered in traditional yellow marigolds, orange roses, and fresh green drapes.",
            isPopular = true,
            isRecent = true,
            isRealSite = true,
            siteName = "Whitefield Royal Resorts"
        ),
        EventPhoto(
            id = 207,
            title = "Festive Indigo Canopy Garden Pavilion",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?auto=format&fit=crop&w=600&q=80",
            description = "Rich outdoor tent overlay styled with overhead deep-blue crisscross fabric curtains, multicolored triangle flags, and an intense flower wall backdrop.",
            isPopular = true,
            isRecent = false,
            isRealSite = true,
            siteName = "JP Nagar Sports Ground Arena"
        ),
        EventPhoto(
            id = 208,
            title = "Premium Cascading Wisteria Circular Dome",
            category = "Floral Decorations",
            imageUrl = "https://images.unsplash.com/photo-1511285560929-80b456fea0bc?auto=format&fit=crop&w=600&q=80",
            description = "A premium elevated circular wedding stage with cylindrical dense floral columns and a cascading dome of pure white wisteria.",
            isPopular = false,
            isRecent = true,
            isRealSite = true,
            siteName = "Sheesh Mahal Banquet Stage"
        ),
        EventPhoto(
            id = 209,
            title = "Shimmering Ballroom Sangeet Stage",
            category = "Lighting and Drapes",
            imageUrl = "https://images.unsplash.com/photo-1516450360452-9312f5e86fc7?auto=format&fit=crop&w=600&q=80",
            description = "Dynamic couple dance arena decorated with multiple hanging crystal chandeliers, a grand botanical truss, and warm halogen bulb garlands.",
            isPopular = true,
            isRecent = true,
            isRealSite = true,
            siteName = "ITC Gardenia Ballroom"
        ),
        EventPhoto(
            id = 210,
            title = "Pearl Canopy Sacred Ganesha Shrine",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1624555130581-1d9cca783bc0?auto=format&fit=crop&w=600&q=80",
            description = "Divine white and green theme dome decorated with premium cream roses, fresh baby breath, and elegant hanging strings of white pearls.",
            isPopular = true,
            isRecent = true,
            isRealSite = true,
            siteName = "Malleswaram Heritage Club Room"
        ),
        EventPhoto(
            id = 211,
            title = "Crimson Rose Dome Ganesha Mandap",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1562157873-818bc0726f68?auto=format&fit=crop&w=600&q=80",
            description = "Stunning devotional mandapa for Lord Ganesha crowned by an absolute dense spherical dome of red roses and dangling white jasmine drops.",
            isPopular = true,
            isRecent = true,
            isRealSite = true,
            siteName = "Basavanagudi Traditional Residence"
        ),
        EventPhoto(
            id = 212,
            title = "Vasant Yellow Bell Ganesha Shrine",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1552590635-27c2c21287f5?auto=format&fit=crop&w=600&q=80",
            description = "Vibrant traditional yellow cloth backdrop flanked by dense marigold floral borders, gold bells, and fresh green broad banana leaf decorations.",
            isPopular = true,
            isRecent = false,
            isRealSite = true,
            siteName = "Jayanagar Home Sanctum"
        ),
        EventPhoto(
            id = 213,
            title = "Orchid Pink Ganesha Home Mandap",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1609137144813-91b64ff1bffd?auto=format&fit=crop&w=600&q=80",
            description = "Delicate pink cherry blossom floral ceiling with draped sheer drapes and golden floor lamps for Ganesha Chaturthi celebrations.",
            isPopular = false,
            isRecent = true,
            isRealSite = true,
            siteName = "Koramangala Premium Apartment"
        ),
        EventPhoto(
            id = 214,
            title = "Sapphire Glow Ganesha Festive Stage",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1543007630-9710e4a00a20?auto=format&fit=crop&w=600&q=80",
            description = "Exquisite mandapa styled with white roses and wisteria drapes, highlighted by warm neon bulbs and mystical sapphire blue backlight spots.",
            isPopular = true,
            isRecent = true,
            isRealSite = true,
            siteName = "Vijayanagar Hall Stage"
        ),
        EventPhoto(
            id = 215,
            title = "Minimalist Blush Blossom Home Backdrop",
            category = "Floral Decorations",
            imageUrl = "https://images.unsplash.com/photo-1525253086316-d0c936c814f8?auto=format&fit=crop&w=600&q=80",
            description = "Fabulous simple home backdrop with premium draped white satin curtains and hanging pastel pink wisterias, ideal for intimate family ceremonies.",
            isPopular = false,
            isRecent = true,
            isRealSite = true,
            siteName = "HSR Layout Reception Hall"
        ),
        EventPhoto(
            id = 216,
            title = "Sanskrit Neon Devotional Mandap",
            category = "Theme Decorations",
            imageUrl = "https://images.unsplash.com/photo-1582268611958-ebfd161ef9cf?auto=format&fit=crop&w=600&q=80",
            description = "Rich royal purple curtains featuring a custom-ordered Sanskrit neon glow scripture 'Shree Ganeshay Namah' framing the holy Lord Ganesha.",
            isPopular = true,
            isRecent = true,
            isRealSite = true,
            siteName = "Indiranagar Penthouse Studio"
        )
    )
}

fun EventPhoto.getDynamicTags(): List<String> {
    val result = mutableListOf<String>()
    val lowerTitle = title.lowercase()
    val lowerDesc = description.lowercase()
    val lowerCat = category.lowercase()
    
    // Marriage / Wedding
    if (lowerTitle.contains("marigold") || lowerTitle.contains("rose") || lowerTitle.contains("jasmine") ||
        lowerTitle.contains("marriage") || lowerTitle.contains("wedding") || lowerTitle.contains("mandap") || 
        lowerTitle.contains("braid") || lowerTitle.contains("bridal") || lowerTitle.contains("saree") || 
        lowerTitle.contains("groom") || lowerTitle.contains("reception") || lowerTitle.contains("haldi") ||
        lowerCat.contains("marriage") || lowerCat.contains("wedding") || lowerCat.contains("bridal") ||
        lowerDesc.contains("marriage") || lowerDesc.contains("wedding") || lowerDesc.contains("bridal") ||
        lowerDesc.contains("groom") || id in listOf(11, 12, 13, 22, 41, 91, 92, 101, 103, 104, 105, 106, 107, 108, 109)) {
        result.add("Marriage")
    }
    
    // Birthday Party
    if (lowerTitle.contains("balloon") || lowerTitle.contains("birthday") || lowerTitle.contains("pastel") ||
        lowerTitle.contains("stardust") || lowerTitle.contains("bicycle") || lowerTitle.contains("swing") ||
        lowerCat.contains("balloon") || lowerCat.contains("birthday") ||
        lowerDesc.contains("birthday") || lowerDesc.contains("balloon") || id in listOf(31, 32, 71)) {
        result.add("Birthday Party")
    }
    
    // Home Renovation / Griha Pravesh / Inauguration
    if (lowerTitle.contains("temple sanctuary") || lowerTitle.contains("home inauguration") || lowerTitle.contains("inauguration") ||
        lowerTitle.contains("uruli") || lowerTitle.contains("warming") || lowerTitle.contains("pravesh") || lowerTitle.contains("house") ||
        lowerDesc.contains("home inaugur") || lowerDesc.contains("house") || lowerDesc.contains("uruli") || lowerDesc.contains("pravesh") || id in listOf(51, 61, 111)) {
        result.add("Home Renovation")
    }
    
    // Stage Functions
    if (lowerTitle.contains("stage") || lowerTitle.contains("backdrop") || lowerTitle.contains("canopy") ||
        lowerTitle.contains("curtains") || lowerTitle.contains("light") || lowerTitle.contains("orchestra") ||
        lowerCat.contains("stage") || lowerCat.contains("lighting") ||
        lowerDesc.contains("stage") || lowerDesc.contains("backdrop") || lowerDesc.contains("canopy") || id in listOf(21, 22, 41, 102, 103, 112)) {
        result.add("Stage Functions")
    }
    
    // Ganesha Festivals
    if (lowerTitle.contains("ganesha") || lowerTitle.contains("festival") || lowerTitle.contains("varalakshmi") ||
        lowerTitle.contains("vratham") || lowerTitle.contains("sacred") || lowerTitle.contains("shrine") || lowerTitle.contains("ganapati") ||
        lowerDesc.contains("ganesha") || lowerDesc.contains("shrine") || lowerDesc.contains("vratham") || id in listOf(13, 81, 110, 112)) {
        result.add("Ganesha Festivals")
    }
    
    // Fallback if empty
    if (result.isEmpty()) {
        result.add("Stage Functions")
    }
    return result
}
