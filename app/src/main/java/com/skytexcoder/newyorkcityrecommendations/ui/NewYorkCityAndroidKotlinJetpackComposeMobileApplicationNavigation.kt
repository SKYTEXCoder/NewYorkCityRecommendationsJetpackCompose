package com.skytexcoder.newyorkcityrecommendations.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.skytexcoder.newyorkcityrecommendations.data.LocalRecommendationsDataProvider
import com.skytexcoder.newyorkcityrecommendations.model.Category
import com.skytexcoder.newyorkcityrecommendations.ui.screens.CategoryScreen
import com.skytexcoder.newyorkcityrecommendations.ui.screens.RecommendationDetailScreen
import com.skytexcoder.newyorkcityrecommendations.ui.screens.RecommendationListScreen
import androidx.compose.runtime.getValue

@Composable
fun NewYorkCityApplication(viewModel: RecommendationViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    BoxWithConstraints {
        if (maxWidth < 600.dp) {
            NewYorkCityMobileApplication(uiState, viewModel)
        } else {
            NewYorkCityTabletApplication(uiState, viewModel)
        }
    }
}

@Composable
fun NewYorkCityMobileApplication(
    uiState: NycUiState,
    viewModel: RecommendationViewModel,
    navController: NavHostController = rememberNavController()
) {
    BackHandler(enabled = uiState.selectedCategory != null) {
        if (uiState.selectedRecommendation != null) {
            viewModel.closeDetail()
            navController.popBackStack()
        } else if (uiState.selectedCategory != null) {
            viewModel.resetCategory()
            navController.popBackStack()
        }
    }
    NavHost(
        navController = navController,
        startDestination = "categories"
    ) {
        composable("categories") {
            CategoryScreen(
                onCategoryClick = { category ->
                    viewModel.selectCategory(category)
                    navController.navigate("recommendations")
                }
            )
        }
        composable("recommendations") {
            uiState.selectedCategory?.let { category ->
                RecommendationListScreen(
                    category = category,
                    recommendations = LocalRecommendationsDataProvider.allRecommendations.filter { it.category == category },
                    onRecommendationClick = { rec ->
                        viewModel.selectRecommendation(rec)
                        navController.navigate("detail")
                    },
                    onBackClick = {
                        viewModel.resetCategory()
                        navController.popBackStack()
                    }
                )
            }
        }
        composable("detail") {
            uiState.selectedRecommendation?.let { rec ->
                RecommendationDetailScreen(
                    recommendation = rec,
                    onBackClick = {
                        viewModel.closeDetail()
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

@Composable
fun NewYorkCityTabletApplication(
    uiState: NycUiState,
    viewModel: RecommendationViewModel
) {
    Row(modifier = Modifier.fillMaxSize()) {
        NavigationRail(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.width(80.dp)
        ) {
            Category.entries.forEach { category ->
                NavigationRailItem(
                    selected = uiState.selectedCategory == category,
                    onClick = { viewModel.selectCategory(category) },
                    icon = { Icon(category.icon, contentDescription = category.title) },
                    label = { Text(category.title.take(3), style = MaterialTheme.typography.labelSmall) }
                )
            }
        }

        Box(modifier = Modifier.weight(1f)) {
            if (uiState.selectedCategory != null) {
                val recs = LocalRecommendationsDataProvider.allRecommendations.filter { it.category == uiState.selectedCategory }
                RecommendationListScreen(
                    category = uiState.selectedCategory!!,
                    recommendations = recs,
                    onRecommendationClick = { viewModel.selectRecommendation(it) },
                    onBackClick = null
                )
            } else {
                EmptyStateScreen("Select a Category from the left")
            }
        }
        Box(modifier = Modifier.weight(1.5f)) {
            if (uiState.selectedRecommendation != null) {
                RecommendationDetailScreen(
                    recommendation = uiState.selectedRecommendation!!,
                    onBackClick = null
                )
            } else {
                EmptyStateScreen("Select a place to see details")
            }
        }
    }
}

@Composable
fun EmptyStateScreen(message: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Default.Place,
                contentDescription = null,
                modifier = Modifier.size(64.dp),
                tint = MaterialTheme.colorScheme.outline
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.outline
            )
        }
    }
}