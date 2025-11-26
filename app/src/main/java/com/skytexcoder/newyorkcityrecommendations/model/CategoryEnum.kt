package com.skytexcoder.newyorkcityrecommendations.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChildCare
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Dining
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.Park
import androidx.compose.ui.graphics.vector.ImageVector

enum class Category(val title: String, val icon: ImageVector) {
    Coffee("Coffee Shops", Icons.Default.Coffee),
    Restaurants("Restaurants", Icons.Default.Dining),
    Parks("Parks", Icons.Default.Park),
    Shopping("Shopping Places", Icons.Default.LocalMall),
    Kids("Kid Friendly Places", Icons.Default.ChildCare)
}