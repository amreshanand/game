package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.model.Case

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CaseScreen(
    case: Case,
    viewModel: CaseViewModel = viewModel(),
    onExit: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    
    // Initialize case in viewModel
    LaunchedEffect(case) {
        viewModel.selectCase(case)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(case.title) },
                navigationIcon = {
                    Button(onClick = onExit) {
                        Text("Exit")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            when (uiState) {
                is CaseUiState.Briefing -> BriefingView(case) { viewModel.startInvestigation() }
                is CaseUiState.Investigation -> InvestigationView { viewModel.startInterrogation() }
                is CaseUiState.Interrogation -> InterrogationView { viewModel.startMiniPuzzle() }
                is CaseUiState.MiniPuzzle -> CipherPuzzleView { viewModel.startDeduction() }
                is CaseUiState.Deduction -> DeductionView { viewModel.solveCase(true) }
                is CaseUiState.Results -> ResultsView(uiState as CaseUiState.Results, onExit)
            }
        }
    }
}

@Composable
fun BriefingView(case: Case, onStart: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Case Briefing", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Text(case.description)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onStart) {
            Text("Start Investigation")
        }
    }
}

@Composable
fun InvestigationView(onNext: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Scene Exploration", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        Text("You found a torn note in the janitor's closet!")
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onNext) {
            Text("Examine Note")
        }
    }
}

@Composable
fun InterrogationView(onNext: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Interrogation", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        Text("The Security Guard says he was on the rooftop. The Curator claims he was in his office.")
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onNext) {
            Text("Solve the Cipher")
        }
    }
}

@Composable
fun CipherPuzzleView(onSolved: () -> Unit) {
    var input by remember { mutableStateOf("") }
    val solution = "HELP ME THE TRUTH"
    
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Decode the Note", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        Text("8 - 5 - 12 - 16  |  13 - 5  |  20 - 8 - 5  |  20 - 18 - 21 - 20 - 8", fontWeight = FontWeight.Bold)
        Text("Rule: A=1, B=2 ... Z=26")
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = input,
            onValueChange = { input = it.uppercase() },
            label = { Text("Your Answer") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { if (input == solution) onSolved() },
            enabled = input.isNotBlank()
        ) {
            Text("Check Answer")
        }
    }
}

@Composable
fun DeductionView(onSolve: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Deduction Board", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Who stole the necklace?")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onSolve) {
            Text("Accuse the Curator")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {}) {
            Text("Accuse the Security Guard")
        }
    }
}

@Composable
fun ResultsView(results: CaseUiState.Results, onExit: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Case Closed!", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Rating: ${results.stars} Stars")
        Text("XP Earned: ${results.xpEarned}")
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onExit) {
            Text("Return to Academy")
        }
    }
}
