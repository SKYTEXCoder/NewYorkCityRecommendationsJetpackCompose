package com.skytexcoder.newyorkcityrecommendations.ui

import androidx.lifecycle.ViewModel
import com.skytexcoder.newyorkcityrecommendations.model.Category
import com.skytexcoder.newyorkcityrecommendations.model.Recommendation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class NycUiState(
    val selectedCategory: Category? = null,
    val selectedRecommendation: Recommendation? = null,
    val isDetailVisible: Boolean = false
)

class RecommendationViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(NycUiState())
    val uiState: StateFlow<NycUiState> = _uiState.asStateFlow()

    fun selectCategory(category: Category) {
        _uiState.update {
            it.copy(
                selectedCategory = category,
                selectedRecommendation = null,
                isDetailVisible = false
            )
        }
    }

    fun selectRecommendation(recommendation: Recommendation) {
        _uiState.update {
            it.copy(
                selectedRecommendation = recommendation,
                isDetailVisible = true
            )
        }
    }

    fun closeDetail() {
        _uiState.update { it.copy(isDetailVisible = false, selectedRecommendation = null) }
    }

    fun resetCategory() {
        _uiState.update { it.copy(selectedCategory = null, selectedRecommendation = null, isDetailVisible = false) }
    }
}