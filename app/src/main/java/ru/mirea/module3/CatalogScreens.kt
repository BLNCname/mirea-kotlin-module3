package ru.mirea.module3

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    width: WindowWidthSizeClass,
    selected: Planet,
    count: Int,
    onIncrease: () -> Unit,
    onSelect: (Planet) -> Unit,
    onOpenDetails: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column {
            Text("Солнечная система", style = MaterialTheme.typography.headlineMedium)
            TextButton(onClick = onOpenDetails) { Text("Открыть Details") }
        }
        Surface(
            color = MaterialTheme.colorScheme.secondaryContainer,
            shape = MaterialTheme.shapes.large
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Счётчик: $count",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium
                )
                Button(onClick = onIncrease) { Text("Увеличить") }
            }
        }
        AdaptiveCatalog(width, selected, Modifier.weight(1f), onSelect, onOpenDetails)
    }
}

@Composable
private fun AdaptiveCatalog(
    width: WindowWidthSizeClass,
    selected: Planet,
    modifier: Modifier,
    onSelect: (Planet) -> Unit,
    onOpenDetails: () -> Unit
) {
    when (width) {
        WindowWidthSizeClass.Compact -> PlanetList(modifier) {
            onSelect(it)
            onOpenDetails()
        }
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
            Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                PlanetList(Modifier.weight(1f), onPlanetClick = onSelect)
                Surface(
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    shape = MaterialTheme.shapes.large
                ) {
                    PlanetDetails(selected, Modifier.padding(14.dp))
                }
            }
        }
        else -> PlanetList(modifier, onPlanetClick = onSelect)
    }
}

@Composable
fun DetailsScreen(planet: Planet, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp, vertical = 8.dp)) {
        TextButton(onClick = onBack) { Text("Назад") }
        PlanetDetails(planet, Modifier.weight(1f))
    }
}

@Composable
private fun PlanetDetails(planet: Planet, modifier: Modifier) {
    Column(
        modifier = modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(planet.title, style = MaterialTheme.typography.headlineSmall)
        Text(planet.description, style = MaterialTheme.typography.bodyLarge)
        Image(
            painter = painterResource(planet.imageRes),
            contentDescription = planet.title,
            modifier = Modifier.fillMaxWidth()
                .heightIn(max = 260.dp)
                .aspectRatio(16f / 9f)
                .clip(MaterialTheme.shapes.medium),
            contentScale = ContentScale.Crop
        )
    }
}
