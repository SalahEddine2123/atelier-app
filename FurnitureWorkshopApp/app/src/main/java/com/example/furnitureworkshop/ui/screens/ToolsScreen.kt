package com.example.furnitureworkshop.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.furnitureworkshop.model.Tool
import com.example.furnitureworkshop.model.ToolCategory
import com.example.furnitureworkshop.model.ToolCondition

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToolsScreen(
    tools: List<Tool>,
    onBackClick: () -> Unit,
    onAddTool: () -> Unit
) {
    var selectedCategory by remember { mutableStateOf<ToolCategory?>(null) }
    var showOnlyAvailable by remember { mutableStateOf(false) }

    val filteredTools = tools.filter { tool ->
        (selectedCategory == null || tool.category == selectedCategory) &&
        (!showOnlyAvailable || tool.isAvailable)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Outils") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddTool,
                containerColor = MaterialTheme.colorScheme.secondary
            ) {
                Text("+")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Filters
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = !showOnlyAvailable,
                    onClick = { showOnlyAvailable = false },
                    label = { Text("Tous") }
                )
                FilterChip(
                    selected = showOnlyAvailable,
                    onClick = { showOnlyAvailable = true },
                    label = { Text("Disponibles") }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Category filter
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                item {
                    FilterChip(
                        selected = selectedCategory == null,
                        onClick = { selectedCategory = null },
                        label = { Text("Toutes catégories") }
                    )
                }
                items(ToolCategory.values()) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(category.name) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tools list
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredTools) { tool ->
                    ToolCard(tool = tool)
                }
            }
        }
    }
}

@Composable
fun ToolCard(tool: Tool) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = tool.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                
                AssistChip(
                    onClick = { },
                    label = { Text(tool.category.name) }
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                val availabilityColor = if (tool.isAvailable) {
                    MaterialTheme.colorScheme.tertiary
                } else {
                    MaterialTheme.colorScheme.error
                }
                
                Text(
                    text = if (tool.isAvailable) "✓ Disponible" else "✗ Indisponible",
                    style = MaterialTheme.typography.bodyMedium,
                    color = availabilityColor,
                    fontWeight = FontWeight.Bold
                )
                
                ConditionBadge(condition = tool.condition)
            }
            
            tool.location?.let {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Emplacement: $it",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            tool.serialNumber?.let {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "N° Série: $it",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            tool.notes?.let {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Notes: $it",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun ConditionBadge(condition: ToolCondition) {
    val color = when (condition) {
        ToolCondition.EXCELLENT -> MaterialTheme.colorScheme.tertiary
        ToolCondition.GOOD -> MaterialTheme.colorScheme.secondary
        ToolCondition.FAIR -> MaterialTheme.colorScheme.outline
        ToolCondition.POOR -> MaterialTheme.colorScheme.error
        ToolCondition.NEEDS_REPAIR -> MaterialTheme.colorScheme.errorContainer
    }
    
    AssistChip(
        onClick = { },
        label = { 
            Text(
                text = condition.name,
                style = MaterialTheme.typography.labelSmall,
                color = color
            )
        }
    )
}
