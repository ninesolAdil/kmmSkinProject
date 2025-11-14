package com.example.kmmapplication.domain.appModels


import com.example.kmmapplication.data.remote.model.routine.GetRoutine
import kmmapplication.composeapp.generated.resources.Res
import kmmapplication.composeapp.generated.resources.ic_bottom_home_active
import kmmapplication.composeapp.generated.resources.ic_bottom_home_inactive
import kmmapplication.composeapp.generated.resources.ic_bottom_product_active
import kmmapplication.composeapp.generated.resources.ic_bottom_product_inactive
import kmmapplication.composeapp.generated.resources.ic_bottom_report_active
import kmmapplication.composeapp.generated.resources.ic_bottom_report_inactive
import kmmapplication.composeapp.generated.resources.ic_bottom_setting_active
import kmmapplication.composeapp.generated.resources.ic_bottom_setting_inactive
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import org.jetbrains.compose.resources.DrawableResource


@Serializable
sealed class AppScreenConfig(
    @Contextual val route:String?=null,
    @Contextual val icon: DrawableResource? = null,
    @Contextual val iconFocused: DrawableResource? = null
) {

    // --- Base Screens ---
    @Serializable
    object Splash : AppScreenConfig()

    @Serializable
    object RoutineTracker : AppScreenConfig()

    @Serializable
    object RoutineSteps : AppScreenConfig()

    @Serializable
    object AddCustomRoutine : AppScreenConfig()

    @Serializable
    object EditRoutine : AppScreenConfig()

    @Serializable
    object AddNewStep : AppScreenConfig()

    @Serializable
    object CreateNewStep : AppScreenConfig()

    @Serializable
    object AddProduct : AppScreenConfig()

    @Serializable
    object Setting : AppScreenConfig()

    @Serializable
    object Chat : AppScreenConfig()

    @Serializable
    object UpdateRoutine : AppScreenConfig()

    // --- Onboarding Screens ---
    @Serializable
    object OnBoarding : AppScreenConfig()

    @Serializable
    object OnBoardingSkinTodayScreen : AppScreenConfig()

    @Serializable
    object OnBoardingSkinAnalysis : AppScreenConfig()

    @Serializable
    object OnBoardingFaceScanTips : AppScreenConfig()

    @Serializable
    data class TakeSelfie(val appScreen: String) : AppScreenConfig()

    @Serializable
    object SkinAnalysisResult : AppScreenConfig()

    @Serializable
    object OnBoardingStayConnect : AppScreenConfig()

    // --- Main Tabs ---
    @Serializable
    object DashBoard : AppScreenConfig(
        route="Home",
        icon = Res.drawable.ic_bottom_home_inactive,
        iconFocused = Res.drawable.ic_bottom_home_active
    )

    @Serializable
    data class Product(val selectedTab: String = "Browse") : AppScreenConfig(
        route="Product",
        icon = Res.drawable.ic_bottom_product_inactive,
        iconFocused = Res.drawable.ic_bottom_product_active
    )

    @Serializable
    object Report : AppScreenConfig(
        route="Report",
        icon = Res.drawable.ic_bottom_report_inactive,
        iconFocused = Res.drawable.ic_bottom_report_active
    )

    @Serializable
    object MoreFeature : AppScreenConfig(
        route="MoreFeature",
        icon = Res.drawable.ic_bottom_setting_inactive,
        iconFocused = Res.drawable.ic_bottom_setting_active
    )

    // --- Blog Screens ---


    @Serializable
    object ViewAllBlogs : AppScreenConfig()

    @Serializable
    object ViewAllRecommendedProducts : AppScreenConfig()

    @Serializable
    object ViewAllReviewsProducts : AppScreenConfig()

    @Serializable
    object ViewAllScanProducts : AppScreenConfig()

    // --- Report History ---
    @Serializable
    data class PreviousSkinReport(val previousDate: String) : AppScreenConfig()

    // --- Product Screens ---
    /*  @Serializable data class ProductDetail(val currentProduct: String) : AppScreenConfig() {
          companion object {
              fun create(product: ProductRecommendation): ProductDetail {
                  val json = Json.encodeToString(product)
                  val encoded = Base64.encodeToString(json.toByteArray(), Base64.URL_SAFE or Base64.NO_WRAP)
                  return ProductDetail(encoded)
              }
          }
      }

      @Serializable data class ProductIngredientComparison(val currentProduct: String) : AppScreenConfig() {
          companion object {
              fun create(product: ProductRecommendation): ProductIngredientComparison {
                  val json = Json.encodeToString(product)
                  val encoded = Base64.encodeToString(json.toByteArray(), Base64.URL_SAFE or Base64.NO_WRAP)
                  return ProductIngredientComparison(encoded)
              }
          }
      }

      @Serializable data class ProductComparisonDetail(val currentIngredient: String) : AppScreenConfig() {
          companion object {
              fun create(ingredient: IngredientsAnalysi): ProductComparisonDetail {
                  val json = Json.encodeToString(ingredient)
                  val encoded = Base64.encodeToString(json.toByteArray(), Base64.URL_SAFE or Base64.NO_WRAP)
                  return ProductComparisonDetail(encoded)
              }
          }
      }
              @Serializable data class BlogWebView(val currentBlog: String) : AppScreenConfig() {
          companion object {
              fun create(blog: Blog): BlogWebView {
                  val json = Json.encodeToString(blog)
                  val encoded = Base64.encodeToString(json.toByteArray(), Base64.URL_SAFE or Base64.NO_WRAP)
                  return BlogWebView(encoded)
              }
          }
      }
*/
    // --- Misc ---
    @Serializable
    object CameraScanProduct : AppScreenConfig()

    @Serializable
    object Premium : AppScreenConfig()

    @Serializable
    object NativeFullScreenAd : AppScreenConfig()


}


