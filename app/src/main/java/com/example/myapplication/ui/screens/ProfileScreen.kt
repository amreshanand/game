package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(profile: PlayerProfile, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Detective Profile") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Text("←")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(text = "Detective ${profile.name}", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text(text = profile.rank.rankName, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            }
            
            item {
                Divider()
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Skills", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            
            items(profile.skills.toList()) { (skill, level) ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = skill.name)
                    Text(text = "Lvl $level", fontWeight = FontWeight.Bold)
                }
            }
            
            item {
                Divider()
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Companion", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            
            item {
                if (profile.selectedPet != null) {
                    PetCard(pet = profile.selectedPet)
                } else {
                    Text(text = "No companion selected.")
                }
            }
        }
    }
}

@Composable
fun PetCard(pet: Pet) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = pet.petName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(text = pet.bonus, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
