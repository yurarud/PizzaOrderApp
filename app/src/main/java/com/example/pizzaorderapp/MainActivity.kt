package com.example.pizzaorder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.icons.Icons
import androidx.compose.material3.icons.filled.Done
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.flowlayout.FlowRow
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PizzaOrderScreen() {
    val snackbarHostState = rememberSnackbarHostState()
    val scope = rememberCoroutineScope()

    var selectedSize by remember { mutableStateOf("Маленька") }
    var selectedType by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Замовлення піци") })
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                if (selectedType.isEmpty()) {
                    scope.launch {
                        snackbarHostState.showSnackbar("Оберіть тип піци")
                    }
                } else {
                    scope.launch {
                        snackbarHostState.showSnackbar("Піцу \"$selectedType $selectedSize\" замовлено")
                    }
                }
            }) {
                Icon(Icons.Filled.Done, contentDescription = "Замовити")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Оберіть розмір:", style = MaterialTheme.typography.titleMedium)
            listOf("Маленька", "Середня", "Велика").forEach { size ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = selectedSize == size,
                        onClick = { selectedSize = size }
                    )
                    Text(size)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Оберіть тип піци:", style = MaterialTheme.typography.titleMedium)
            val chips = listOf("Вегетаріанська", "Гостра", "М’ясна")
            FlowRow(
                mainAxisSpacing = 8.dp,
                crossAxisSpacing = 8.dp
            ) {
                chips.forEach { type ->
                    FilterChip(
                        selected = selectedType == type,
                        onClick = { selectedType = type },
                        label = { Text(type) }
                    )
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "order") {
        composable("order") { PizzaOrderScreen() }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNavigation()
            }
        }
    }
}
