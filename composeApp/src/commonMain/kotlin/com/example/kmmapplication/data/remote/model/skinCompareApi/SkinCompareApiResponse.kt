package com.example.kmmapplication.data.remote.model.skinCompareApi
/*


import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.skincarecompose.data.local.enitities.Converters
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Entity("SkinCompareTable")
@Serializable
@TypeConverters(Converters::class)
data class SkinCompareApiResponse(
    @PrimaryKey val productId: String = "",
    @SerialName("data")
    val data: SkinCompareApiData? = null,
    @SerialName("dermaq")
    val dermaq: String? = null,
    @SerialName("message")
    val message: String? = null,
    @SerialName("success")
    val success: Boolean? = null
)


@Serializable
data class SkinCompareApiData(
    @PrimaryKey
    @SerialName("ai_recomendations")
    val aiRecomendations: String? = null,
    @SerialName("ingredients_analysis")
    val ingredientsAnalysis: List<IngredientsAnalysi>? = null,
    @SerialName("match_reason")
    val matchReason: String? = null,
    @SerialName("match_status")
    val matchStatus: String? = null,
    @SerialName("Product_Benefit")
    val productBenefit: List<ProductBenefit>? = null,
    @SerialName("product_description")
    val productDescription: String? = null,
    @SerialName("product_match_score")
    val productMatchScore: JsonElement? = null,
    @SerialName("product_title")
    val productTitle: JsonElement? = null,
    @SerialName("risk_level")
    val riskLevel: String? = null
)

@Serializable
data class IngredientsAnalysi(
    @SerialName("full_details")
    val fullDetails: String? = null,
    @SerialName("halal_status")
    val halalStatus: String? = null,
    @SerialName("health_effects")
    val healthEffects: String? = null,
    @SerialName("ingredient_name")
    val ingredientName: String? = null,
    @SerialName("ingredient_status")
    val ingredientStatus: String? = null,
    @SerialName("possible")
    val possible: Boolean? = null,
    @SerialName("possible_allergens")
    val possibleAllergens: String? = null
)


@Serializable
data class ProductBenefit(
    @SerialName("benefit")
    val benefit: String? = null,
    @SerialName("benifit_details")
    val benifitDetails: String? = null
)

*/
