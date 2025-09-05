package com.code.countries.presentation.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.Support
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.code.countries.usecases.model.Country
import com.code.countries.presentation.model.DetailUiEvent
import com.code.countries.presentation.model.InfoItem
import com.code.countries.presentation.ui.detail.viewmodel.CountryDetailViewModel
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryDetailScreen(
    viewModel: CountryDetailViewModel = hiltViewModel(),
    onNavigateUp: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(key1 = true) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is DetailUiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(message = event.message)
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = state.country?.commonName ?: "Country Details") },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                state.error != null -> {
                    Text(
                        text = state.error ?: "Error",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                state.country != null -> {
                    CountryDetailContent(country = state.country!!)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CountryDetailContent(country: Country) {
    val infoItems = remember(key1 = country) {
        listOfNotNull(
            InfoItem(
                label = "Coat of Arms",
                value = country.coatOfArms.toString(),
                icon = Icons.Default.Shield
            ),
            InfoItem(
                label = "Population",
                value = country.population?.toString() ?: "N/A",
                icon = Icons.Default.People
            ),
            country.languages.takeIf { it.isNotEmpty() }?.let {
                InfoItem(
                    label = "Languages",
                    value = it.joinToString(separator = "\n"),
                    icon = Icons.Default.Language
                )
            },
            InfoItem(
                label = "Region",
                value = country.region ?: "N/A",
                icon = Icons.Default.Public
            ),
            InfoItem(
                label = "Driving Side",
                value = country.car?.replaceFirstChar { it.uppercase() } ?: "N/A",
                Icons.Default.DirectionsCar),
            InfoItem(
                label = "Subregion",
                value = country.subregion ?: "N/A",
                icon = Icons.Default.Map
            ),
            country.currencies.takeIf { it.isNotEmpty() }?.let {
                InfoItem(
                    label = "Currencies",
                    value = it.joinToString(separator = "\n") { c -> "${c.symbol} (${c.name})" },
                    icon = Icons.Default.AttachMoney
                )
            },
            InfoItem(
                label = "Capital",
                value = country.capital ?: "N/A",
                icon = Icons.Default.LocationCity
            ),
            country.timezones.takeIf { it.isNotEmpty() }?.let {
                InfoItem(
                    label = "Timezones",
                    value = it.joinToString(separator = "\n"),
                    icon = Icons.Default.Schedule
                )
            },
            InfoItem(
                label = "Area (km²)",
                value = country.area?.toString() ?: "N/A",
                icon = Icons.Default.Straighten
            )
        ).filter { it.value != "N/A" && it.value.isNotBlank() }
    }

    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(count = 2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(all = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(space = 16.dp),
        verticalItemSpacing = 16.dp
    ) {
        item(span = StaggeredGridItemSpan.FullLine) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AsyncImage(
                    model = country.flagUrlPng,
                    contentDescription = "Flag of ${country.commonName}",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(height = 200.dp)
                )
                Spacer(modifier = Modifier.height(height = 16.dp))
                Text(
                    text = country.commonName,
                    style = MaterialTheme.typography.headlineLarge,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = country.officialName,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(height = 8.dp))
                HorizontalDivider()
            }
        }

        itemsIndexed(infoItems) { index, item ->
            when (item.label) {
                "Coat of Arms" -> {
                    CoatOfArmsInfo(item = item, url = item.value)
                }

                "Driving Side" -> {
                    DrivingSideInfo(item = item, drivingSide = item.value)
                }

                else -> {
                    InfoGridCell(item = item)
                }
            }
        }
    }
}

@Composable
private fun InfoGridCell(item: InfoItem) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.label,
                modifier = Modifier.size(size = 28.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(height = 8.dp))
            Text(
                text = item.label,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(height = 4.dp))
            Text(
                text = item.value,
                style = MaterialTheme.typography.labelLarge,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun CoatOfArmsInfo(item: InfoItem, url: String?) {

    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.label,
                modifier = Modifier.size(size = 28.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(height = 8.dp))
            Text(
                text = item.label,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(height = 8.dp))
            AsyncImage(
                model = url,
                contentDescription = "Coat of Arms",
                modifier = Modifier
                    .size(size = 100.dp)
                    .padding(all = 8.dp)
            )
        }
    }
}

@Composable
private fun DrivingSideInfo(item: InfoItem, drivingSide: String) {
    val isLeftDisabled = drivingSide.lowercase() == "right"
    val isRightDisabled = drivingSide.lowercase() == "left"

    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.label,
                modifier = Modifier.size(size = 28.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(height = 8.dp))
            Text(
                text = item.label,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(height = 8.dp))
            Row {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.alpha(alpha = if (isLeftDisabled) 0.2f else 1f)
                ) {
                    Icon(imageVector = Icons.Default.Support, contentDescription = null)
                    Spacer(modifier = Modifier.width(width = 6.dp))
                    Text(text = "Left")
                }
                Spacer(modifier = Modifier.width(width = 10.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.alpha(alpha = if (isRightDisabled) 0.5f else 1f)
                ) {
                    Icon(imageVector = Icons.Default.Support, contentDescription = null)
                    Spacer(modifier = Modifier.width(width = 6.dp))
                    Text(text = "Right")
                }
            }
        }
    }
}

@Preview
@Composable
fun CountryDetailScreenPreview() {
    CountryDetailScreen(onNavigateUp = {})
}