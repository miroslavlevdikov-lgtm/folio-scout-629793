package gbcorp.c000.folioscout.pro.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import gbcorp.c000.folioscout.pro.data.model.Product
import gbcorp.c000.folioscout.pro.data.model.ProductCategory

class ProductRepository {

    private val products = listOf(
        Product(
            id = 1,
            title = "Wildflower Field Journal",
            description = "A premium A5 hardcover journal filled with 240 pages of cream-toned dot-grid paper. Botanically illustrated cover art captures the spirit of Scottish meadows at peak bloom.",
            category = ProductCategory.JOURNALS_NOTEBOOKS,
            price = 22.50,
            imageUrl = "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=800"
        ),
        Product(
            id = 2,
            title = "Copper Foil Brush Lettering Set",
            description = "Everything you need to explore brush calligraphy: 6 dual-tip markers in botanical shades, a warm-pressed practice pad, and a folded reference guide with 40 letterform drills.",
            category = ProductCategory.CRAFT_KITS,
            price = 28.00,
            imageUrl = "https://images.unsplash.com/photo-1596495578065-6e0763fa1178?w=800"
        ),
        Product(
            id = 3,
            title = "Linen-Bound Sketchbook",
            description = "A natural linen hardcover sketchbook housing 180 gsm cold-pressed pages, ideal for watercolour, ink wash, and mixed media. Lies flat at 180° thanks to hand-sewn binding.",
            category = ProductCategory.JOURNALS_NOTEBOOKS,
            price = 19.99,
            imageUrl = "https://images.unsplash.com/photo-1456735190827-d1262f71b8a3?w=800"
        ),
        Product(
            id = 4,
            title = "Botanical Wax Seal Starter Kit",
            description = "Hand-poured sealing wax in four heritage tones — rosewood, midnight ink, fog grey, and amber — with a bespoke thistle-and-fern seal stamp. Makes a timeless gift for writers.",
            category = ProductCategory.ARTISAN_GIFTS,
            price = 18.00,
            imageUrl = "https://images.unsplash.com/photo-1513475382585-d06e58bcb0e0?w=800"
        ),
        Product(
            id = 5,
            title = "Traveller's Watercolour Pocket Kit",
            description = "A compact tin housing 16 artist-grade half-pans, a refillable water brush, and a fold-out mixing palette. Sketch wherever curiosity leads — the tin slips into any bag pocket.",
            category = ProductCategory.CRAFT_KITS,
            price = 34.50,
            imageUrl = "https://images.unsplash.com/photo-1519640993-27cdd1116e7e?w=800"
        ),
        Product(
            id = 6,
            title = "Heritage Correspondence Cards",
            description = "Twelve heavyweight correspondence cards (350 gsm) printed with archival ink illustrations of Scottish harbours. Each card is blank inside and ships with matching vellum envelopes.",
            category = ProductCategory.PAPER_GOODS,
            price = 14.00,
            imageUrl = "https://images.unsplash.com/photo-1607083206968-13611e3d76db?w=800"
        ),
        Product(
            id = 7,
            title = "Pressed Heather Bookmark Collection",
            description = "Five translucent resin bookmarks each encasing a sprig of real pressed Scottish heather. Sealed with UV resin and finished with a brass tassel — no two are identical.",
            category = ProductCategory.ARTISAN_GIFTS,
            price = 12.50,
            imageUrl = "https://images.unsplash.com/photo-1481627834876-b7833e8f5570?w=800"
        ),
        Product(
            id = 8,
            title = "Architect's Desk Tray Set",
            description = "A three-piece bamboo desk organisation set with a deep pen tray, a card slot, and a shallow catch-all bowl. Sanded smooth and finished with linseed oil for a warm, tactile surface.",
            category = ProductCategory.DESK_ESSENTIALS,
            price = 31.00,
            imageUrl = "https://images.unsplash.com/photo-1497366754035-f200968a6e72?w=800"
        ),
        Product(
            id = 9,
            title = "Glass Dip Pen & Ink Duo",
            description = "A handblown borosilicate glass dip pen paired with two 30 ml bottles of archival iron gall ink — one deep violet, one burnt umber. Presented in a kraft gift sleeve.",
            category = ProductCategory.ARTISAN_GIFTS,
            price = 36.00,
            imageUrl = "https://images.unsplash.com/photo-1455390582262-044cdead277a?w=800"
        ),
        Product(
            id = 10,
            title = "Folio Scout Planner Sticker Book",
            description = "Over 280 stickers across 12 themed sheets: habit wheels, seasonal markers, weather icons, and decorative botanical borders designed exclusively for the Folio Scout community.",
            category = ProductCategory.PAPER_GOODS,
            price = 11.00,
            imageUrl = "https://images.unsplash.com/photo-1506784983877-45594efa4cbe?w=800"
        ),
        Product(
            id = 11,
            title = "Refillable Fountain Pen",
            description = "A brass-body fountain pen with a medium steel nib, compatible with standard international cartridges or a converter. Comes in a slide-out wooden box with one starter ink cartridge.",
            category = ProductCategory.DESK_ESSENTIALS,
            price = 42.00,
            imageUrl = "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800"
        ),
        Product(
            id = 12,
            title = "Washi Tape & Tag Gift Set",
            description = "A curated set of 8 decorative washi tapes in soft botanical patterns, with 20 kraft gift tags and a spool of natural jute twine. Perfect for wrapping with intention.",
            category = ProductCategory.PAPER_GOODS,
            price = 16.50,
            imageUrl = "https://images.unsplash.com/photo-1490750967868-88df5691cc5a?w=800"
        ),
    )

    private val _productsFlow = MutableStateFlow(products)

    fun observeAll(): Flow<List<Product>> = _productsFlow

    fun observeById(id: Int): Flow<Product?> =
        MutableStateFlow(products.firstOrNull { it.id == id })

    fun getById(id: Int): Product? = products.firstOrNull { it.id == id }

    suspend fun getAll(): List<Product> = products
}
