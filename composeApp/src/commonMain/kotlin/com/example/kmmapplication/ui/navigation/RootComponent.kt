package com.example.kmmapplication.ui.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.router.stack.replaceCurrent
import com.arkivanov.decompose.value.Value
import com.arkivanov.essenty.statekeeper.SerializableContainer
import com.example.kmmapplication.domain.appModels.AppScreenConfig
import com.example.kmmapplication.ui.navigation.childComponent.DashboardComponent
import com.example.kmmapplication.ui.navigation.childComponent.MoreFeatureComponent
import com.example.kmmapplication.ui.navigation.childComponent.OnBoardingComponent
import com.example.kmmapplication.ui.navigation.childComponent.ProductComponent
import com.example.kmmapplication.ui.navigation.childComponent.ReportComponent
import com.example.kmmapplication.ui.navigation.childComponent.SettingComponent
import com.example.kmmapplication.ui.navigation.childComponent.SplashComponent
import kotlinx.serialization.builtins.ListSerializer

class RootComponent(
    componentContext: ComponentContext,
    /* private val appDataStore: AppDataStore,
     private val networkViewModel: NetworkViewModel,
     private val remoteViewModel: RemoteViewModel,
     private val questionViewModel: OnBoardingQuestionViewModel,*/
) : ComponentContext by componentContext {

    private val navigation = StackNavigation<AppScreenConfig>()

    val childStack =
        childStack(
            source = navigation,
            key = "RootNavigation",
            handleBackButton = true,
            initialStack = { listOf(AppScreenConfig.Splash) },
            saveStack = { stack ->
                SerializableContainer(
                    stack,
                    ListSerializer(AppScreenConfig.serializer())
                )
            },
            restoreStack = { container -> container.consume(ListSerializer(AppScreenConfig.serializer())) },
            childFactory = { config, ctx -> createChild(config, ctx) }
        )

    private fun createChild(config: AppScreenConfig, context: ComponentContext): Child {
        return when (config) {
            AppScreenConfig.Splash -> Child.SplashScreen(SplashComponent(context, onFinished = {
                navigation.replaceCurrent(AppScreenConfig.OnBoarding)
            }))

            AppScreenConfig.OnBoarding -> Child.OnBoarding(
                OnBoardingComponent(
                    context,
                    onFinished = {
                        navigation.replaceCurrent(AppScreenConfig.DashBoard)
                    })
            )

            AppScreenConfig.DashBoard -> Child.Dashboard(DashboardComponent(context, onFinished = {
                navigation.replaceCurrent(AppScreenConfig.Product())
            }))
            AppScreenConfig.Product -> Child.Product(ProductComponent(context, onFinished = {
                navigation.replaceCurrent(AppScreenConfig.Report)
            }))
            AppScreenConfig.Report -> Child.Report(ReportComponent(context, onFinished = {
                navigation.replaceCurrent(AppScreenConfig.MoreFeature)
            }))
            AppScreenConfig.MoreFeature -> Child.MoreFeature(MoreFeatureComponent(context, onFinished = {
                navigation.replaceCurrent(AppScreenConfig.Setting)
            }))
            AppScreenConfig.Setting -> Child.Setting(SettingComponent(context, onFinished = {
                navigation.replaceCurrent(AppScreenConfig.Splash)
            }))



            /*

             AppScreenConfig.Product -> Child.Product(ProductComponent(context, onBack = navigation::pop))
             AppScreenConfig.Report -> Child.Report(ReportComponent(context))
             AppScreenConfig.MoreFeature -> Child.MoreFeature(MoreFeatureComponent(context))
             AppScreenConfig.Setting -> Child.Setting(SettingComponent(context))*/
            else -> {}
        } as Child
    }

    sealed class Child {
        data class SplashScreen(val component: SplashComponent) : Child()
        data class OnBoarding(val component: OnBoardingComponent) : Child()
        data class Dashboard(val component: DashboardComponent) : Child()
        data class Product(val component: ProductComponent) : Child()
        data class Report(val component: ReportComponent) : Child()
        data class MoreFeature(val component: MoreFeatureComponent) : Child()
        data class Setting(val component: SettingComponent) : Child()
    }


    fun navigateTo(replaceWith: AppScreenConfig) {
        navigation.replaceCurrent(replaceWith)
    }

    fun push(screen: AppScreenConfig) {
        navigation.push(screen)
    }

    fun pop() {
        navigation.pop()
    }
}