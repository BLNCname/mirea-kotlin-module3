package ru.mirea.module3

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun CatalogNavigation(
    width: WindowWidthSizeClass,
    count: Int,
    onIncrease: () -> Unit
) {
    val navController = rememberNavController()
    var selectedId by rememberSaveable { mutableIntStateOf(planets.first().imageRes) }
    val selected = planets.first { it.imageRes == selectedId }

    Surface(Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = "Home",
            modifier = Modifier.safeDrawingPadding()
        ) {
            composable("Home") {
                HomeScreen(
                    width = width,
                    selected = selected,
                    count = count,
                    onIncrease = onIncrease,
                    onSelect = { selectedId = it.imageRes },
                    onOpenDetails = { navController.navigate("Details") }
                )
            }
            composable("Details") {
                DetailsScreen(selected, onBack = { navController.popBackStack() })
            }
        }
    }
}
