package com.example.kmmapplication.data.remote.model.productReport

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement


//@kotlinx.serialization.json.JsonIgnoreUnknownKeys
@Serializable
data class ProductRecommendation(
    @SerialName("product_id")
    val productId: String? = null,
    @SerialName("current_product_variant_properties")
    val currentProductVariantProperties: CurrentProductVariantProperties? = null,
    @SerialName("offer")
    val offer: Offer? = null,
    @SerialName("product_attributes")
    val productAttributes: ProductAttributes? = null,
    @SerialName("product_description")
    val productDescription: String? = null,
    @SerialName("product_num_offers")
    val productNumOffers: Int? = null,
    @SerialName("product_num_reviews")
    val productNumReviews: Int? = null,
    @SerialName("product_page_url")
    val productPageUrl: String? = null,
    @SerialName("product_photos")
    val productPhotos: List<String>? = null,
    @SerialName("product_rating")
    val productRating: Double? = null,
    @SerialName("product_title")
    val productTitle: String? = null,
    @SerialName("product_variants")
    val productVariants: ProductVariants? = null,
    @SerialName("product_videos")
    val productVideos: List<ProductVideo>? = null,
    @SerialName("reviews_insights")
    val reviewsInsights: ReviewsInsights? = null,
    @SerialName("status")
    val status: String? = null,
    @SerialName("type")
    val type: String? = null,
    @SerialName("typical_price_range")
    val typicalPriceRange: List<String>? = null
)

@Serializable
data class CurrentProductVariantProperties(
    @SerialName("Container Type")
    val containerType: String? = null,
    @SerialName("Scent")
    val scent: String? = null,
    @SerialName("Volume")
    val volume: String? = null
)

@Serializable
data class Offer(
    @SerialName("coupon_discount")
    val couponDiscount: String? = null,
    @SerialName("coupon_expiration")
    val couponExpiration: String? = null,
    @SerialName("offer_badge")
    val offerBadge: String? = null,
    @SerialName("offer_id")
    val offerId: String? = null,
    @SerialName("offer_page_url")
    val offerPageUrl: String? = null,
    @SerialName("offer_title")
    val offerTitle: String? = null,
    @SerialName("on_sale")
    val onSale: Boolean? = null,
    @SerialName("original_price")
    val originalPrice: String? = null,
    @SerialName("payment_methods")
    val paymentMethods: String? = null,
    @SerialName("percent_off")
    val percentOff: String? = null,
    @SerialName("price")
    val price: String? = null,
    @SerialName("product_condition")
    val productCondition: String? = null,
    @SerialName("returns")
    val returns: String? = null,
    @SerialName("shipping")
    val shipping: String? = null,
    @SerialName("special_offer")
    val specialOffer: String? = null,
    @SerialName("special_offer_expiration")
    val specialOfferExpiration: String? = null,
    @SerialName("store_favicon")
    val storeFavicon: String? = null,
    @SerialName("store_name")
    val storeName: String? = null,
    @SerialName("store_rating")
    val storeRating: String? = null,
    @SerialName("store_review_count")
    val storeReviewCount: Int? = null,
    @SerialName("store_reviews_page_url")
    val storeReviewsPageUrl: String? = null
)

@Serializable
data class ProductAttributes(
    @SerialName("Accessory Type")
    val accessoryType: String? = "",
    @SerialName("Acne")
    val acne: String? = "",
    @SerialName("Acne-Prone Skin")
    val acneProneSkin: String? = "",
    @SerialName("Active Ingr")
    val activeIngr: String? = "",
    @SerialName("Active Ingred")
    val activeIngred: String? = "",
    @SerialName("Active Ingredients")
    val activeIngredients: String? = "",
    @SerialName("Age Range")
    val ageRange: String? = "",
    @SerialName("Aging")
    val aging: String? = "",
    @SerialName("Anti-acne")
    val antiAcne: String? = "",
    @SerialName("Anti-aging")
    val antiAging: String? = "",
    @SerialName("Anti-inflammatory")
    val antiInflammatory: String? = "",
    @SerialName("Antibacterial")
    val antibacterial: String? = "",
    @SerialName("Antiseptic")
    val antiseptic: String? = "",
    @SerialName("App Method")
    val appMethod: String? = "",
    @SerialName("App Overnight")
    val appOvernight: String? = "",
    @SerialName("Appl Freq")
    val applFreq: String? = "",
    @SerialName("Appl Method")
    val applMethod: String? = "",
    @SerialName("Application Area")
    val applicationArea: String? = "",
    @SerialName("Application Method")
    val applicationMethod: String? = "",
    @SerialName("Area Of Appl")
    val areaOfAppl: String? = "",
    @SerialName("Benefit")
    val benefit: String? = "",
    @SerialName("Benefits")
    val benefits: String? = "",
    @SerialName("Body Part")
    val bodyPart: String? = "",
    @SerialName("Brand")
    val brand: String? = "",
    @SerialName("Brightening")
    val brightening: String? = "",
    @SerialName("Certs")
    val certs: String? = "",
    @SerialName("Cleansing")
    val cleansing: String? = "",
    @SerialName("Combination Skin")
    val combinationSkin: String? = "",
    @SerialName("Consistency")
    val consistency: String? = "",
    @SerialName("Cruelty-Free")
    val crueltyFree: String? = "",
    @SerialName("Dry Skin")
    val drySkin: String? = "",
    @SerialName("Dryness")
    val dryness: String? = "",
    @SerialName("Exfoliating")
    val exfoliating: String? = "",
    @SerialName("Face Treatment Type")
    val faceTreatmentType: String? = "",
    @SerialName("Firming")
    val firming: String? = "",
    @SerialName("For Blackheads")
    val forBlackheads: String? = "",
    @SerialName("For Sensitive Skin")
    val forSensitiveSkin: String? = "",
    @SerialName("Form")
    val form: String? = "",
    @SerialName("Form Type")
    val formType: String? = "",
    @SerialName("Fragrance-free")
    val fragranceFree: String? = "",
    @SerialName("Free Of")
    val freeOf: String? = "",
    @SerialName("Gender")
    val gender: String? = "",
    @SerialName("Highlighted Features")
    val highlightedFeatures: String? = "",
    @SerialName("Highlights")
    val highlights: String? = "",
    @SerialName("Inflammation")
    val inflammation: String? = "",
    @SerialName("Ingredient")
    val ingredient: String? = "",
    @SerialName("Ingredients")
    val ingredients: String? = "",
    @SerialName("Irritation")
    val irritation: String? = "",
    @SerialName("Key Ingr")
    val keyIngr: String? = "",
    @SerialName("Key Ingred")
    val keyIngred: String? = "",
    @SerialName("Key Ingredient")
    val keyIngredient: String? = "",
    @SerialName("Mature Skin")
    val matureSkin: String? = "",
    @SerialName("Moisturizing")
    val moisturizing: String? = "",
    @SerialName("Non-comedogenic")
    val nonComedogenic: String? = "",
    @SerialName("Normal Skin")
    val normalSkin: String? = "",
    @SerialName("Oil-free")
    val oilFree: String? = "",
    @SerialName("Oily Skin")
    val oilySkin: String? = "",
    @SerialName("Packaging")
    val packaging: String? = "",
    @SerialName("Packaging Type")
    val packagingType: String? = "",
    @SerialName("Pain Relief")
    val painRelief: String? = "",
    @SerialName("Paraben-free")
    val parabenFree: String? = "",
    @SerialName("Phthalate-free")
    val phthalateFree: String? = "",
    @SerialName("Product Benefit")
    val productBenefit: String? = "",
    @SerialName("Product Subtype")
    val productSubtype: String? = "",
    @SerialName("Product Type")
    val productType: String? = "",
    @SerialName("Protecting")
    val protecting: String? = "",
    @SerialName("Redness")
    val redness: String? = "",
    @SerialName("Repairing")
    val repairing: String? = "",
    @SerialName("Reusable Packaging")
    val reusablePackaging: String? = "",
    @SerialName("Scar Treatment")
    val scarTreatment: String? = "",
    @SerialName("Scars")
    val scars: String? = "",
    @SerialName("Scent")
    val scent: String? = "",
    @SerialName("Scent Unscented")
    val scentUnscented: String? = "",
    @SerialName("Sensitive Skin")
    val sensitiveSkin: String? = "",
    @SerialName("Set")
    val `set`: String? = "",
    @SerialName("Size")
    val size: String? = "",
    @SerialName("Skin Concern")
    val skinConcern: String? = "",
    @SerialName("Skin Problem")
    val skinProblem: String? = "",
    @SerialName("Skin Type")
    val skinType: String? = "",
    @SerialName("Smoothing")
    val smoothing: String? = "",
    @SerialName("Soothing")
    val soothing: String? = "",
    @SerialName("Suit Age")
    val suitAge: String? = "",
    @SerialName("Suit Gender")
    val suitGender: String? = "",
    @SerialName("Suitable For")
    val suitableFor: String? = "",
    @SerialName("Suitable For: Age Range")
    val suitableForAgeRange: String? = "",
    @SerialName("Suitable For: Gender")
    val suitableForGender: String? = "",
    @SerialName("Suitable For: Use Case")
    val suitableForUseCase: String? = "",
    @SerialName("Sun Damage")
    val sunDamage: String? = "",
    @SerialName("Sust Cruelty-Free")
    val sustCrueltyFree: String? = "",
    @SerialName("Sustainability")
    val sustainability: String? = "",
    @SerialName("Sustainable Packaging")
    val sustainablePackaging: String? = "",
    @SerialName("Target Users")
    val targetUsers: String? = "",
    @SerialName("Text Creamy")
    val textCreamy: String? = "",
    @SerialName("Text Foamy")
    val textFoamy: String? = "",
    @SerialName("Text Gel")
    val textGel: String? = "",
    @SerialName("Text Liquid")
    val textLiquid: String? = "",
    @SerialName("Text Oily")
    val textOily: String? = "",
    @SerialName("Text Powder")
    val textPowder: String? = "",
    @SerialName("Text Wipes")
    val textWipes: String? = "",
    @SerialName("Texture")
    val texture: String? = "",
    @SerialName("Time of Use")
    val timeOfUse: String? = "",
    @SerialName("Top Use Cases")
    val topUseCases: String? = "",
    @SerialName("Travel Size")
    val travelSize: String? = "",
    @SerialName("Type")
    val type: String? = "",
    @SerialName("Typical Users")
    val typicalUsers: String? = "",
    @SerialName("Unscented")
    val unscented: String? = "",
    @SerialName("Vegan")
    val vegan: String? = "",
    @SerialName("Volume")
    val volume: String? = "",
    @SerialName("With Sprayer")
    val withSprayer: String? = "",
    @SerialName("Wrinkles")
    val wrinkles: String? = ""
)

@Serializable
data class ProductVariants(
    @SerialName("Container Type")
    val containerType: List<ContainerType>? = null,
    @SerialName("Scent")
    val scent: List<Scent>? = null,
    @SerialName("Volume")
    val volume: List<Volume>? = null
)

@Serializable
data class ContainerType(
    @SerialName("name")
    val name: String? = null,
    @SerialName("product_id")
    val productId: String? = null
)

@Serializable
data class Scent(
    @SerialName("name")
    val name: String? = null,
    @SerialName("product_id")
    val productId: String? = null
)

@Serializable
data class Volume(
    @SerialName("name")
    val name: String? = null,
    @SerialName("product_id")
    val productId: String? = null
)

@Serializable
data class ProductVideo(
    @SerialName("duration_ms")
    val durationMs: JsonElement? = null,
    @SerialName("preview_url")
    val previewUrl: String? = null,
    @SerialName("publisher")
    val publisher: String? = null,
    @SerialName("source")
    val source: String? = null,
    @SerialName("thumbnail")
    val thumbnail: String? = null,
    @SerialName("title")
    val title: String? = null,
    @SerialName("url")
    val url: String? = null
)

@Serializable
data class ReviewsInsights(
    @SerialName("Absorption")
    val absorption: Absorption? = null,
    @SerialName("Consistency")
    val consistency: Consistency? = null,
    @SerialName("Effectiveness (Results, Skin)")
    val effectivenessResultsSkin: EffectivenessResultsSkin? = null,
    @SerialName("Effectiveness (Skin, Acne)")
    val effectivenessSkinAcne: EffectivenessSkinAcne? = null,
    @SerialName("Fragrance")
    val fragrance: Fragrance? = null,
    @SerialName("Hydration")
    val hydration: Hydration? = null,
    @SerialName("Ingredients")
    val ingredients: Ingredients? = null,
    @SerialName("Other highlights")
    val otherHighlights: OtherHighlights? = null,
    @SerialName("Texture")
    val texture: Texture? = null
)

@Serializable
data class Absorption(
    @SerialName("Absorbs well")
    val absorbsWell: Int? = null
)

@Serializable
data class Consistency(
    @SerialName("Improves skin texture")
    val improvesSkinTexture: Int? = null
)

@Serializable
data class EffectivenessResultsSkin(
    @SerialName("Doesn't cause breakouts")
    val doesntCauseBreakouts: Int? = null
)

@Serializable
data class EffectivenessSkinAcne(
    @SerialName("Doesn't cause breakouts")
    val doesntCauseBreakouts: Int? = null,
    @SerialName("Doesn't dry out skin")
    val doesntDryOutSkin: Int? = null,
    @SerialName("Improves skin texture")
    val improvesSkinTexture: Int? = null
)

@Serializable
data class Fragrance(
    @SerialName("Neutral scent")
    val neutralScent: Int? = null
)

@Serializable
data class Hydration(
    @SerialName("Moisturizes well")
    val moisturizesWell: Int? = null
)

@Serializable
data class Ingredients(
    @SerialName("Moisturizes well")
    val moisturizesWell: Int? = null
)

@Serializable
data class OtherHighlights(
    @SerialName("Gentle")
    val gentle: Int? = null
)

@Serializable
data class Texture(
    @SerialName("Improves skin texture")
    val improvesSkinTexture: Int? = null
)