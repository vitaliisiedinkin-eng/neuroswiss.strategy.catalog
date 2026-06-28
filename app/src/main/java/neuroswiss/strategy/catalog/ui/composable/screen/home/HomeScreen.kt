package neuroswiss.strategy.catalog.ui.composable.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.CloudQueue
import androidx.compose.material.icons.outlined.Memory
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import neuroswiss.strategy.catalog.R
import neuroswiss.strategy.catalog.data.model.ServiceModel
import neuroswiss.strategy.catalog.ui.composable.shared.SVQEFContentWrapper
import neuroswiss.strategy.catalog.ui.composable.shared.SVQEFEmptyView
import neuroswiss.strategy.catalog.ui.state.DataUiState
import neuroswiss.strategy.catalog.ui.theme.SVQEFGradientEnd
import neuroswiss.strategy.catalog.ui.theme.SVQEFGradientStart
import neuroswiss.strategy.catalog.ui.theme.SVQEFMuted
import neuroswiss.strategy.catalog.ui.viewmodel.ServiceViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: ServiceViewModel = koinViewModel(),
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
) {
    val servicesState by viewModel.servicesState.collectAsState()

    HomeContent(
        servicesState = servicesState,
        modifier = modifier,
        onNavigateToServiceDetails = onNavigateToServiceDetails
    )
}

@Composable
private fun HomeContent(
    servicesState: DataUiState<List<ServiceModel>>,
    modifier: Modifier = Modifier,
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
) {
    Column(modifier = modifier) {
        SVQEFContentWrapper(
            dataState = servicesState,
            dataPopulated = {
                ServicesPopulated(
                    services = (servicesState as DataUiState.Populated).data,
                    onNavigateToServiceDetails = onNavigateToServiceDetails,
                )
            },
            dataEmpty = {
                SVQEFEmptyView(
                    primaryText = stringResource(R.string.svqef_services_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun ServicesPopulated(
    services: List<ServiceModel>,
    modifier: Modifier = Modifier,
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
) {
    val categories = services.distinctBy { it.category }
    val nearest = services.first()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Spacer(Modifier.height(4.dp))
            NextAvailableBanner(nearest)
        }

        item {
            Text(
                text = "Consulting categories",
                style = MaterialTheme.typography.titleMedium,
            )
            Spacer(Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(categories) { service ->
                    CategoryCard(service)
                }
            }
        }

        item {
            Text(
                text = "Service catalog",
                style = MaterialTheme.typography.titleMedium,
            )
        }

        items(services, key = { it.id }) { service ->
            ServiceCard(
                service = service,
                onClick = { onNavigateToServiceDetails(service.id) },
            )
        }

        item {
            SectionTitle("Portfolio")
            PortfolioRow(services = services.take(3), onNavigateToServiceDetails = onNavigateToServiceDetails)
        }

        item {
            SectionTitle("Knowledge base")
            KnowledgeBase(onNavigateToServiceDetails = onNavigateToServiceDetails)
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun NextAvailableBanner(service: ServiceModel) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(SVQEFGradientStart, SVQEFGradientEnd)))
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "Next available",
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.82f),
                style = MaterialTheme.typography.labelLarge,
            )
            Text(
                text = "${service.name} at ${service.availableTime?.firstOrNull() ?: "09:00"}",
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.titleLarge,
            )
            Text(
                text = "Primary audit sessions can be held online or at the office at the scheduled time.",
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

@Composable
private fun CategoryCard(service: ServiceModel) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(
            modifier = Modifier
                .size(width = 132.dp, height = 112.dp)
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Icon(
                imageVector = iconFor(service.category),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(34.dp),
            )
            Text(
                text = service.category,
                style = MaterialTheme.typography.labelLarge,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun ServiceCard(service: ServiceModel, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AsyncImage(
                model = service.imageUrl,
                contentDescription = stringResource(R.string.svqef_service_image_description),
                modifier = Modifier
                    .size(104.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop,
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    Text(
                        text = service.name,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    AssistChip(
                        onClick = onClick,
                        label = { Text("Book Now") },
                    )
                }
                Text(
                    text = service.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SVQEFMuted,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "From £${service.price.toInt()} · ${service.durationMinutes} min",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(top = 4.dp, bottom = 10.dp),
    )
}

@Composable
private fun PortfolioRow(
    services: List<ServiceModel>,
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(services) { service ->
            Card(
                modifier = Modifier
                    .size(width = 238.dp, height = 170.dp)
                    .clickable { onNavigateToServiceDetails(service.id) },
                shape = RoundedCornerShape(8.dp),
            ) {
                Box {
                    AsyncImage(
                        model = service.imageUrl,
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize()
                            .aspectRatio(1.4f),
                        contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(androidx.compose.ui.graphics.Color.Transparent, androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.72f))
                                )
                            )
                    )
                    Text(
                        text = when (service.id) {
                            1 -> "European SaaS roadmap reset"
                            2 -> "Security controls uplift"
                            else -> "Cloud operating model launch"
                        },
                        color = androidx.compose.ui.graphics.Color.White,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(12.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun KnowledgeBase(onNavigateToServiceDetails: (serviceId: Int) -> Unit) {
    val articles = listOf(
        Triple("AI governance before pilots", "Define ownership, review gates, and model-use policies before teams scale experiments.", 5),
        Triple("Cloud cost drift signals", "Watch idle environments, unchecked data egress, and duplicated monitoring tools during migration.", 3),
        Triple("Digital audit evidence", "Keep controls, integration maps, and recovery tests current so audit work is not recreated every quarter.", 6),
    )
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        articles.forEach { (title, body, serviceId) ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigateToServiceDetails(serviceId) },
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(title, style = MaterialTheme.typography.titleMedium)
                    Text(body, style = MaterialTheme.typography.bodyMedium, color = SVQEFMuted)
                }
            }
        }
    }
}

private fun iconFor(category: String): ImageVector {
    return when {
        category.contains("Cyber", ignoreCase = true) -> Icons.Outlined.Security
        category.contains("Cloud", ignoreCase = true) -> Icons.Outlined.CloudQueue
        category.contains("AI", ignoreCase = true) -> Icons.Outlined.Memory
        category.contains("Process", ignoreCase = true) -> Icons.Outlined.Tune
        else -> Icons.Outlined.Analytics
    }
}
