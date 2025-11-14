package com.example.kmmapplication.data.remote.model.chat

/*
import com.example.skincarecompose.data.remote.ApiService
import com.example.skincarecompose.data.remote.model.chat.ChatResponse
import com.example.skincarecompose.data.remote.model.chat.LikeDislikeReq
import com.example.skincarecompose.domain.appModels.UiState
import com.example.skincarecompose.ui.compnents.commons.AppDataStore
import com.example.skincarecompose.utils.toResultFlow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class ChatRepo(private val apiService: ApiService, private val appDataStore: AppDataStore) {

    fun chat(req: ChatReq): Flow<UiState<ChatResponse>> {
        return toResultFlow {
            apiService.chat(req)
        }
    }

    fun getChatHistory(): Flow<UiState<ChatResponse>> {
        return toResultFlow {
            apiService.getChatHistory(appDataStore.getUserId().firstOrNull() ?: "")
        }
    }

    suspend fun likeDislikeChat(req: LikeDislikeReq) {
        apiService.likeDisLikeChat(req)
    }
}*/
