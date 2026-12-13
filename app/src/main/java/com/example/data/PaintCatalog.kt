package com.example.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.ui.theme.SwatchIndigoVelvet
import com.example.ui.theme.SwatchRoyalEmerald
import com.example.ui.theme.SwatchSageMist
import com.example.ui.theme.SwatchSandstoneOchre
import com.example.ui.theme.SwatchTerracotta
import com.example.ui.theme.SwatchWarmIvory

enum class ServiceCategory(val label: String) {
    ALL("All"),
    INTERIOR("Interior"),
    EXTERIOR("Exterior"),
    TEXTURES("Textures"),
    WATERPROOFING("Waterproofing"),
    WOOD_METAL("Wood & Metal")
}

data class PaintingService(
    val id: String,
    val title: String,
    val category: ServiceCategory,
    val summary: String,
    val recommendedBrands: String,
    val highlights: List<String>,
    @DrawableRes val imageRes: Int
)

data class PaintBrand(
    val name: String,
    val specialty: String,
    val accentColor: Color
)

data class PaintSwatch(
    val name: String,
    val code: String,
    val family: String,
    val finishHint: String,
    val color: Color,
    val isDarkWall: Boolean
)

data class FinishTier(
    val id: String,
    val name: String,
    val subtitle: String,
    val minRatePerSqFt: Int,
    val maxRatePerSqFt: Int,
    val brandExamples: String
)

data class ProcessStep(
    val stepNumber: String,
    val title: String,
    val description: String
)

sealed interface PhotoSource {
    data class Bundled(@DrawableRes val resId: Int) : PhotoSource
    data class UserPicked(val uri: String) : PhotoSource
}

data class GalleryPhoto(
    val id: String,
    val title: String,
    val category: String,
    val brandFinish: String,
    val source: PhotoSource,
    val isUserAdded: Boolean = false
)

object PaintCatalog {

    val services = listOf(
        PaintingService(
            id = "interior_luxury",
            title = "Interior Wall Painting",
            category = ServiceCategory.INTERIOR,
            summary = "Silky smooth putty leveling, primer sealing, and washable luxury emulsions with zero roller marks.",
            recommendedBrands = "Asian Paints Royale · Birla Opus One · Berger Silk",
            highlights = listOf("2-Coat Putty + Primer", "Washable Matte & Satin", "Furniture Masking Included"),
            imageRes = R.drawable.img_hero_interior
        ),
        PaintingService(
            id = "royal_textures",
            title = "Royal Textures & Stencils",
            category = ServiceCategory.TEXTURES,
            summary = "Hand-troweled metallic swirls, marble stucco, stone finishes, and custom accent walls for living rooms.",
            recommendedBrands = "Asian Paints Royale Play · Berger Illusions",
            highlights = listOf("Custom Accent Walls", "Venetian & Metallic Sheen", "Artisan Trowel Craft"),
            imageRes = R.drawable.img_real_texture_teal
        ),
        PaintingService(
            id = "exterior_weather",
            title = "Exterior & Elevation Paint",
            category = ServiceCategory.EXTERIOR,
            summary = "High-build weatherproof coatings engineered to resist Piduguralla summer heat, dust, and monsoon rain.",
            recommendedBrands = "Asian Paints Apex Ultima · Berger WeatherCoat · Birla Opus Calista",
            highlights = listOf("Anti-Algal & UV Shield", "Crack-Bridging Elasticity", "Full Elevation Scaffolding"),
            imageRes = R.drawable.img_real_modern_home
        ),
        PaintingService(
            id = "waterproofing",
            title = "Terrace & Damp Waterproofing",
            category = ServiceCategory.WATERPROOFING,
            summary = "Root-cause dampness treatment for roofs, damp walls, bathrooms, and exterior hairline cracks before repainting.",
            recommendedBrands = "Dr. Fixit · Asian Paints Damp Proof · Berger Homeshield",
            highlights = listOf("Moisture Meter Inspection", "Fiber-Mesh Terrace Coat", "Stops Peeling & Efflorescence"),
            imageRes = R.drawable.img_real_apartment_peach
        ),
        PaintingService(
            id = "wood_metal",
            title = "Wood Polish & Metal Enamel",
            category = ServiceCategory.WOOD_METAL,
            summary = "Mirror-smooth PU wood polish for teakwood doors & ceilings plus anti-rust satin enamel for window grills & gates.",
            recommendedBrands = "Asian Paints WoodTech PU · Berger Melamine · Apcolite Enamel",
            highlights = listOf("Fine Sanding & Sealer", "Satin or High-Gloss PU", "Anti-Rust Red Oxide Base"),
            imageRes = R.drawable.img_real_wooden_ceiling
        )
    )

    val brands = listOf(
        PaintBrand("Asian Paints", "Royale, Apex Ultima & Damp Proof", Color(0xFFC83E2B)),
        PaintBrand("Berger Paints", "Silk Glamor & WeatherCoat Anti-Dust", Color(0xFF1F5D99)),
        PaintBrand("Birla Opus", "One Pure Elegance & Calista Neo", Color(0xFF6B3E8E)),
        PaintBrand("Kansai Nerolac", "Impressions Eco Clean & Excel", Color(0xFF1E7E6C)),
        PaintBrand("Dulux", "Velvet Touch & Weathershield", Color(0xFF284D7B)),
        PaintBrand("JSW Paints", "Any Colour One Price Halo", Color(0xFFD47B1B))
    )

    val swatches = listOf(
        PaintSwatch(
            name = "Terracotta Clay",
            code = "JP-104",
            family = "Earthy Warmth",
            finishHint = "Limewash / Matte Emulsion",
            color = SwatchTerracotta,
            isDarkWall = true
        ),
        PaintSwatch(
            name = "Alabaster Ivory",
            code = "JP-201",
            family = "Classic Neutrals",
            finishHint = "Luxury Silk Sheen",
            color = SwatchWarmIvory,
            isDarkWall = false
        ),
        PaintSwatch(
            name = "Sage Courtyard",
            code = "JP-312",
            family = "Botanical Calm",
            finishHint = "Soft Eggshell Matte",
            color = SwatchSageMist,
            isDarkWall = false
        ),
        PaintSwatch(
            name = "Indigo Velvet",
            code = "JP-408",
            family = "Accent Drama",
            finishHint = "Royale Velvet Finish",
            color = SwatchIndigoVelvet,
            isDarkWall = true
        ),
        PaintSwatch(
            name = "Sandstone Ochre",
            code = "JP-519",
            family = "Sunlit Heritage",
            finishHint = "Textured Stucco",
            color = SwatchSandstoneOchre,
            isDarkWall = false
        ),
        PaintSwatch(
            name = "Heritage Emerald",
            code = "JP-602",
            family = "Architectural Bold",
            finishHint = "Rich Satin Emulsion",
            color = SwatchRoyalEmerald,
            isDarkWall = true
        )
    )

    val finishTiers = listOf(
        FinishTier(
            id = "tractor_economy",
            name = "Standard Repaint",
            subtitle = "Touch-up putty + 1 primer + 2 emulsion coats",
            minRatePerSqFt = 14,
            maxRatePerSqFt = 18,
            brandExamples = "Tractor Emulsion / Bison"
        ),
        FinishTier(
            id = "premium_silk",
            name = "Premium Washable",
            subtitle = "Full 2-coat putty + primer + stain-resistant finish",
            minRatePerSqFt = 22,
            maxRatePerSqFt = 28,
            brandExamples = "Apcolite / Silk / Birla Opus Calista"
        ),
        FinishTier(
            id = "luxury_royale",
            name = "Luxury Royale & Texture",
            subtitle = "Skim-coat perfection + luxury sheen or accent texture",
            minRatePerSqFt = 32,
            maxRatePerSqFt = 45,
            brandExamples = "Royale Aspira / Birla Opus One"
        )
    )

    val quoteServiceTypes = listOf(
        "Interior Painting",
        "Exterior Painting",
        "Royal Texture & Stencils",
        "Waterproofing",
        "Wood & Metal Polish",
        "Full Home Repaint"
    )

    val quoteBrands = listOf(
        "Asian Paints",
        "Berger Paints",
        "Birla Opus",
        "Nerolac / Dulux",
        "Best Suggestion on Visit"
    )

    val propertySizes = listOf(
        "1 BHK / Studio",
        "2 BHK Home",
        "3 BHK / Duplex",
        "Independent House",
        "Shop / Commercial"
    )

    val visitWindows = listOf(
        "Morning (9 AM – 12 PM)",
        "Afternoon (12 PM – 4 PM)",
        "Evening (4 PM – 7 PM)"
    )

    val processSteps = listOf(
        ProcessStep(
            stepNumber = "01",
            title = "Free Site Visit in Piduguralla",
            description = "We visit your home or site in Lenin Nagar or nearby areas at zero cost to measure exact wall areas."
        ),
        ProcessStep(
            stepNumber = "02",
            title = "Surface & Moisture Check",
            description = "We inspect plaster cracks, dampness, and old paint peeling so problems are fixed permanently."
        ),
        ProcessStep(
            stepNumber = "03",
            title = "Brand & Shade Guidance",
            description = "Compare Asian Paints, Berger, and Birla Opus shade cards in your room's actual natural light."
        ),
        ProcessStep(
            stepNumber = "04",
            title = "Transparent Written Quote",
            description = "Clear material + labor breakdown with no hidden charges before any work begins."
        ),
        ProcessStep(
            stepNumber = "05",
            title = "Clean, On-Time Delivery",
            description = "Floors and furniture covered neatly, supervised daily by our 12+ years experienced team of 35+ skilled workers."
        )
    )

    val galleryPhotos = listOf(
        GalleryPhoto(
            id = "real_modern_home",
            title = "Modern Cream, Slate & Brick Villa",
            category = "Exterior Project",
            brandFinish = "Apex Ultima Weatherproof",
            source = PhotoSource.Bundled(R.drawable.img_real_modern_home)
        ),
        GalleryPhoto(
            id = "real_apartment_peach",
            title = "Peach & Charcoal 4-Story Building",
            category = "Commercial & Apt",
            brandFinish = "Berger WeatherCoat",
            source = PhotoSource.Bundled(R.drawable.img_real_apartment_peach)
        ),
        GalleryPhoto(
            id = "real_sage_building",
            title = "Sage, Yellow & Stencil Elevation",
            category = "Exterior & Stencil",
            brandFinish = "Asian Paints Exterior + Art",
            source = PhotoSource.Bundled(R.drawable.img_real_sage_building)
        ),
        GalleryPhoto(
            id = "real_brown_gold_home",
            title = "Textured Brown & Gold Trim Home",
            category = "Exterior Texture",
            brandFinish = "Birla Opus & Gate Enamel",
            source = PhotoSource.Bundled(R.drawable.img_real_brown_gold_home)
        ),
        GalleryPhoto(
            id = "real_wooden_ceiling",
            title = "Curved Teakwood Ceiling Polish",
            category = "Wood Polish",
            brandFinish = "WoodTech Gloss PU",
            source = PhotoSource.Bundled(R.drawable.img_real_wooden_ceiling)
        ),
        GalleryPhoto(
            id = "real_texture_teal",
            title = "Teal Metallic Floral Roller Art",
            category = "Royal Texture",
            brandFinish = "Royale Play Metallic",
            source = PhotoSource.Bundled(R.drawable.img_real_texture_teal)
        ),
        GalleryPhoto(
            id = "real_texture_peach",
            title = "Peach & Ivory Spatula Texture",
            category = "Interior Texture",
            brandFinish = "Royale Play Spatula",
            source = PhotoSource.Bundled(R.drawable.img_real_texture_peach)
        ),
        GalleryPhoto(
            id = "real_texture_sandstone",
            title = "Sandstone Rust Vertical Texture",
            category = "Exterior Texture",
            brandFinish = "Dune & Rust Finish",
            source = PhotoSource.Bundled(R.drawable.img_real_texture_sandstone)
        ),
        GalleryPhoto(
            id = "gal_living_terracotta",
            title = "Terracotta Limewash Living Room",
            category = "Interior",
            brandFinish = "Asian Paints Royale Matte",
            source = PhotoSource.Bundled(R.drawable.img_hero_interior)
        ),
        GalleryPhoto(
            id = "gal_bedroom_sage",
            title = "Sage & Cream Master Bedroom",
            category = "Bedroom",
            brandFinish = "Birla Opus One Satin",
            source = PhotoSource.Bundled(R.drawable.img_gallery_bedroom)
        ),
        GalleryPhoto(
            id = "gal_ceiling_cove",
            title = "False Ceiling & Cove Matte Finish",
            category = "Ceiling",
            brandFinish = "Berger Silk Glamor",
            source = PhotoSource.Bundled(R.drawable.img_gallery_ceiling)
        )
    )
}
