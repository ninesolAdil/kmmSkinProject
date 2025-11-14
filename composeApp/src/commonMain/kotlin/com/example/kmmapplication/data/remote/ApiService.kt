package com.example.kmmapplication.data.remote
/*

import android.content.Context
import androidx.core.net.toUri
import com.example.kmmapplication.data.remote.Constants.Companion.BASE_URL_Note_APi
import com.example.kmmapplication.data.remote.Constants.Companion.BASE_URL_PYTHON_APi
import com.example.kmmapplication.data.remote.model.authApi.AuthTokenApiBody
import com.example.kmmapplication.data.remote.model.authApi.AuthTokenApiResponse
import com.example.kmmapplication.data.remote.model.chat.ChatReq
import com.example.kmmapplication.data.remote.model.chat.ChatResponse
import com.example.kmmapplication.data.remote.model.chat.LikeDislikeReq
import com.example.kmmapplication.data.remote.model.dashboardApi.DashboardApiResponse
import com.example.kmmapplication.data.remote.model.getSkinReportResponse.GetSkinReport
import com.example.kmmapplication.data.remote.model.onboardingResponse.OnBoardingApiResponse
import com.example.skincarecompose.data.remote.model.previousSkinReport.PreviousSkinReportResponse
import com.example.kmmapplication.data.remote.model.skinCompareApi.SkinCompareApiBody
import com.example.kmmapplication.data.remote.model.skinCompareApi.SkinCompareApiResponse
import com.example.kmmapplication.data.remote.model.streak.StreakApiResponse
import com.example.kmmapplication.data.remote.model.routine.CompleteRequest
import com.example.kmmapplication.data.remote.model.routine.CreateRoutineResponse
import com.example.kmmapplication.data.remote.model.routine.CreateRoutineRequest
import com.example.kmmapplication.data.remote.model.routine.GetRoutine
import com.example.kmmapplication.data.remote.model.routine.NewProduct
import com.example.kmmapplication.data.remote.model.routine.StepReq
import com.example.kmmapplication.data.remote.model.scanProduct.ScanProductBody
import com.example.kmmapplication.data.remote.model.scanProduct.ScanProductResponse
import com.example.kmmapplication.data.remote.model.searchProduct.JsonProductParserWrapper
import com.example.skincarecompose.utils.timberD
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.forms.MultiPartFormDataContent
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.request
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.contentType
import io.ktor.utils.io.InternalAPI
import kotlinx.serialization.json.Json
import java.io.File
import kotlin.collections.firstOrNull

class ApiService(private val httpClient: HttpClient, private val context: Context) {

    val authTokenEndPoint = "api/user/device-register"
    private val onboardingEndPoint = "api/onboarding"
    private val againSkinReportEndPoint = "api/onboarding/skinReport"
    private val dashboardEndPoint = "api/dashboard"
    private val streakEndPoint = "api/dashboard/streak"
    private val skinCompareEndPoint = "skin_analysis/"
    private val searchProductEndPoint = "search_product/"
    private val scanProductEndPoint = "api/product/search-product"
    private val chatEndPoint = "${BASE_URL_Note_APi}api/aichat"
    private val chatLikeDisLIkeEndPoint = "${BASE_URL_Note_APi}api/aichat/likeOrDislikePrompt"

    private val previousSkinReportPoint = "/api/onboarding/report/previousSkinReport"

    private val routineEndPoint = "${BASE_URL_Note_APi}api/routine"


    fun completeRoutineUrl(routineId: String): String {
        return "${BASE_URL_Note_APi}api/routine/$routineId/complete"
    }

    fun chatHistoryEndPoint(userId: String): String {
        return "${BASE_URL_Note_APi}api/aichat/getChatById/${userId}"
    }

    fun deleteStepUrl(stepId: String): String {
        return "${BASE_URL_Note_APi}api/steps/$stepId"
    }

    fun createStepUrl(stepId: String): String {
        return "${BASE_URL_Note_APi}api/routine/$stepId/steps"
    }

    fun createProductInStepUrl(stepId: String): String {
        return "${BASE_URL_Note_APi}api/steps/$stepId/product"
    }

    suspend fun chat(req: ChatReq): ChatResponse {
        return httpClient.post(chatEndPoint) {
            contentType(ContentType.Application.Json)
            setBody(req)
        }.body()
    }

    suspend fun getChatHistory(userId: String): ChatResponse {
        return httpClient.get(chatHistoryEndPoint(userId)) {
            contentType(ContentType.Application.Json)
        }.body()
    }

    suspend fun likeDisLikeChat(req: LikeDislikeReq) {
        httpClient.post(chatLikeDisLIkeEndPoint) {
            contentType(ContentType.Application.Json)
            setBody(req)
        }
    }


    suspend fun getAuthToken(request: AuthTokenApiBody): AuthTokenApiResponse {
        return httpClient.post("${BASE_URL_Note_APi}$authTokenEndPoint") {
            contentType(ContentType.Application.Json)
            setBody(
                mapOf(
                    "deviceId" to request.deviceId,
                    "deviceType" to "android"
                )
            )
        }.body()
    }


    @OptIn(InternalAPI::class)
    suspend fun submitOnboarding(
        context: Context,
        answers: Map<String, List<String>>
    ): OnBoardingApiResponse {
        return httpClient.submitFormWithBinaryData(
            url = "${BASE_URL_Note_APi}$onboardingEndPoint",
            formData = formData {
                answers.forEach { (key, values) ->
                    values.forEach { value ->
                        append(key, value)
                        timberD("**HTTP answers:-key-->${key},value-->${value}")
                    }
                    if (key == "selfie") {
                        timberD("**HTTP answers:-key-->${key},value-->${values}")
                        val selfiePath = values.firstOrNull() ?: ""
                        val inputStream =
                            context.contentResolver.openInputStream(selfiePath.toUri())
                        val imageByteArray = inputStream?.readBytes()

                        val selfieFile = File(selfiePath)
//                        if (selfieFile.exists()) {
                        val timestamp = System.currentTimeMillis() / 1000
                        val fileExtension = getMimeTypeExtension(selfieFile)
                        val fileName = "photo_$timestamp.$fileExtension"
                        val mimeType = getMimeType(selfieFile)

//                            val byteArray = selfieFile.readBytes()

                        imageByteArray?.let {
                            append(
                                "selfie",
                                it,
                                Headers.build {
                                    append(
                                        HttpHeaders.ContentType,
                                        mimeType
                                    )
                                    append(HttpHeaders.ContentDisposition, "filename=$fileName")
                                })
                        }
                    }
//                    }

                }
            }
        ).body()
    }

    suspend fun getRoutine(): GetRoutine {
        return httpClient.get(routineEndPoint).body<GetRoutine>()
    }

    suspend fun deleteStep(stepId: String) {
        httpClient.delete(deleteStepUrl(stepId)) {

        }
    }


    suspend fun completeRoutine(id: String, requestBody: CompleteRequest) {
        return httpClient.put(completeRoutineUrl(id)) {
            contentType(ContentType.Application.Json)
            setBody(requestBody)
        }.body()
    }

    suspend fun createStep(stepId: String, req: StepReq) {
        httpClient.submitFormWithBinaryData(
            url = createStepUrl(stepId),
            formData = formData {


                append("description", req.description)
                append("order", req.order.toString())
                append("stepProductName", req.stepProductName)
                append("stepType", req.stepType)
                if (req.stepProductImageUrl?.isNotEmpty() == true) {
                    append("stepProductImageUrl", req.stepProductImageUrl)
                } else {
                    req.stepProductImage?.let {


                        val inputStream =
                            context.contentResolver.openInputStream(it.toUri())
                        val imageByteArray = inputStream?.readBytes()


                        val selfieFile = File(it)
                        val timestamp = System.currentTimeMillis() / 1000
                        val fileExtension = getMimeTypeExtension(selfieFile)
                        val fileName = "photo_$timestamp.$fileExtension"
                        val mimeType = getMimeType(selfieFile)

                        imageByteArray?.let {
                            append(
                                "stepProductImage",
                                it,
                                Headers.build {
                                    append(
                                        HttpHeaders.ContentType,
                                        mimeType
                                    )
                                    append(HttpHeaders.ContentDisposition, "filename=$fileName")
                                })
                        }
                    }
                }


            }
        )
    }

    suspend fun createProductInStep(stepId: String, req: NewProduct) {
        val formData = formData {
            append("products[0][description]", req.description)
            append("products[0][_id]", req.id)
            append("products[0][name]", req.name)

            req.image.let { imagePath ->
                val inputStream = context.contentResolver.openInputStream(imagePath.toUri())
                val imageByteArray = inputStream?.readBytes()

                val selfieFile = File(imagePath)
                val timestamp = System.currentTimeMillis() / 1000
                val fileExtension = getMimeTypeExtension(selfieFile)
                val fileName = "photo_$timestamp.$fileExtension"
                val mimeType = getMimeType(selfieFile)

                imageByteArray?.let { bytes ->
                    append(
                        "products[0].productImage",
                        bytes,
                        Headers.build {
                            append(HttpHeaders.ContentType, mimeType)
                            append(HttpHeaders.ContentDisposition, "filename=$fileName")
                        }
                    )
                }
            }
        }

        httpClient.request(createProductInStepUrl(stepId)) {
            method = HttpMethod.Put
            setBody(MultiPartFormDataContent(formData))
        }
    }


    suspend fun createDailyRoutine(
        request: CreateRoutineRequest
    ): CreateRoutineResponse {
        val json = Json { encodeDefaults = false */
/* will not send parameter declare null*//*
 }
        return httpClient.submitFormWithBinaryData(
            url = routineEndPoint,
            formData = formData {
                append("frequency", request.frequency)
                append("name", request.name)
                append("reminderTime", request.reminderTime)
                append("routineType", request.routineType)
                append("stepType", request.stepType)
                append("startDate", request.startDate)
                append("endDate", request.endDate)

                request.routineImage?.let {

                    val inputStream =
                        context.contentResolver.openInputStream(it.toUri())
                    val imageByteArray = inputStream?.readBytes()


                    val selfieFile = File(it)
//                        if (selfieFile.exists()) {
                    val timestamp = System.currentTimeMillis() / 1000
                    val fileExtension = getMimeTypeExtension(selfieFile)
                    val fileName = "photo_$timestamp.$fileExtension"
                    val mimeType = getMimeType(selfieFile)


                    imageByteArray?.let {
                        append(
                            "routineImage",
                            it,
                            Headers.build {
                                append(
                                    HttpHeaders.ContentType,
                                    mimeType
                                )
                                append(HttpHeaders.ContentDisposition, "filename=$fileName")
                            })
                    }
                }


                request.weeklyDay?.let { weekly ->
                    append("weeklyDay", weekly)
                }

                request.dayOfMonth?.let { day ->
                    append("dayOfMonth", day.toString())
                }

                request.repeatDays?.let { days ->
                    append(
                        "repeatDays",
                        json.encodeToString(days),
                        Headers.build {
                            append(HttpHeaders.ContentType, ContentType.Application.Json.toString())
                        }
                    )
                }

                if (request.steps.isNotEmpty()) {
                    val filesToUpload =
                        mutableListOf<Triple<String, ByteArray, String>>()
                    val stepsMeta = request.steps.mapIndexed { idx, step ->
                        val maybeFileName = step.stepProductImage?.let { uriString ->
                            val ext = getMimeTypeExtension(File(uriString))
                            val fileName = "product_${System.currentTimeMillis()}_$idx.$ext"

                            context.contentResolver.openInputStream(uriString.toUri())
                                ?.use { input ->
                                    val bytes = input.readBytes()
                                    filesToUpload.add(
                                        Triple(
                                            "stepProductImage[$idx]",
                                            bytes,
                                            fileName
                                        )
                                    )
                                }
                            fileName
                        }

                        StepReq(
                            description = step.description,
                            order = step.order,
                            stepProductImage = maybeFileName,
                            stepProductName = step.stepProductName,
                            stepType = step.stepType,
                            stepProductImageUrl = ""
                        )
                    }

                    append(
                        "steps",
                        json.encodeToString(stepsMeta),
                        Headers.build {
                            append(HttpHeaders.ContentType, ContentType.Application.Json.toString())
                        }
                    )

                    filesToUpload.forEach { (fieldName, bytes, fileName) ->
                        val mimeType = getMimeType(File(fileName))
                        append(
                            fieldName,
                            bytes,
                            Headers.build {
                                append(HttpHeaders.ContentType, mimeType)
                                append(HttpHeaders.ContentDisposition, "filename=$fileName")
                            }
                        )
                    }
                }

            }

        ).body()
    }

    @OptIn(InternalAPI::class)
    suspend fun againSkinReportEndPoint(
        context: Context,
        selfiePath: String
    ): GetSkinReport {
        return httpClient.submitFormWithBinaryData(
            url = "${BASE_URL_Note_APi}$againSkinReportEndPoint",
            formData = formData {
                timberD("**selfiePath-->${selfiePath}")

                val inputStream =
                    context.contentResolver.openInputStream(selfiePath.toUri())
                val imageByteArray = inputStream?.readBytes()


                val selfieFile = File(selfiePath)

                val timestamp = System.currentTimeMillis() / 1000
                val fileExtension = getMimeTypeExtension(selfieFile)
                val fileName = "photo_$timestamp.$fileExtension"
                val mimeType = getMimeType(selfieFile)
                imageByteArray?.let {
                    append(
                        "selfie",
                        it,
                        Headers.build {
                            append(
                                HttpHeaders.ContentType,
                                mimeType
                            )
                            append(HttpHeaders.ContentDisposition, "filename=$fileName")
                        })
                }


            }
        ).body()
    }


    suspend fun hitDashboardApi(): DashboardApiResponse {
        return httpClient.get("${BASE_URL_Note_APi}$dashboardEndPoint") {
            contentType(ContentType.Application.Json)
        }.body()
    }

    suspend fun hitStreakApi(): StreakApiResponse {
        return httpClient.get("${BASE_URL_Note_APi}$streakEndPoint") {
            contentType(ContentType.Application.Json)
        }.body()
    }


    suspend fun hitSkinCompareApi(requestBody: SkinCompareApiBody): SkinCompareApiResponse {
        return httpClient.post("${BASE_URL_PYTHON_APi}$skinCompareEndPoint") {
            contentType(ContentType.Application.Json)
            setBody(requestBody)
        }.body()
    }

    suspend fun searchProductEndPoint(requestBody: String): JsonProductParserWrapper? {
        return httpClient.submitFormWithBinaryData(
            url = "${BASE_URL_PYTHON_APi}$searchProductEndPoint",
            formData = formData {
                append("SearchQuery", "$requestBody skin product")
            }
        ).body()
    }

    suspend fun scanProductEndPoint(requestBody: ScanProductBody): ScanProductResponse? {
        return httpClient.submitFormWithBinaryData(
            url = "${BASE_URL_Note_APi}$scanProductEndPoint",
            formData = formData {
                requestBody.searchQuery?.let { append("searchQuery", it) }
                append("type", requestBody.type)
            }
        ).body()
    }

    suspend fun previousSkinReportPoint(previousDate: String): PreviousSkinReportResponse? {
        return httpClient.get("$BASE_URL_Note_APi$previousSkinReportPoint") {
            url {
                parameters.append("date", previousDate)
            }
        }.body()
    }

}

private fun getMimeType(file: File): String {
    val extension = file.extension.lowercase()
    return when (extension) {
        "jpg", "jpeg" -> "image/jpeg"
        "png" -> "image/png"
        "gif" -> "image/gif"
        "bmp" -> "image/bmp"
        "webp" -> "image/webp"
        else -> "image/jpeg"
    }
}

private fun getMimeTypeExtension(file: File): String {
    val extension = file.extension.lowercase()
    return extension.ifEmpty { "jpg" }
}


class Constants {
    companion object {


        const val RELEASE_BASE_URL_Note_APi = "https://api-prod-skin-care-ios-app-688994731168.europe-west1.run.app/"
        const val DUBUG_BASE_URL_Note_APi = "https://api-staging-skin-care-ios-app-688994731168.europe-west1.run.app/"
        const val BASE_URL_PYTHON_APi = "https://api-cosmeticcare-python-vzt2zxsi7q-uc.a.run.app/"
        const val local_URl = "http://192.168.13.39:7002/"

        const val BASE_URL_Note_APi = DUBUG_BASE_URL_Note_APi
    }
}





*/
