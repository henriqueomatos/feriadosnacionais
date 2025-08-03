package com.example.feriadoscomposeapp.ui

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.feriadoscomposeapp.model.Holiday
import com.example.feriadoscomposeapp.viewmodel.HolidaysViewModel
import com.example.feriadoscomposeapp.viewmodel.UiState


fun formatDate(isoDate: String): String {
    return try {
        val parser = java.text.SimpleDateFormat("yyyy-MM-dd")
        val formatter = java.text.SimpleDateFormat("dd/MM/yyyy")
        val date = parser.parse(isoDate)
        formatter.format(date)
    } catch (e: Exception) {
        isoDate
    }
}


fun translateType(type: String?): String {
    return when (type?.lowercase()) {
        "national" -> "Nacional"
        "state" -> "Estadual"
        "municipal" -> "Municipal"
        else -> type ?: "Desconhecido"
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HolidaysScreen(viewModel: HolidaysViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Feriados Nacionais 2025") })
        }
    ) { padding ->
        Box(modifier = Modifier
            .padding(padding)
            .fillMaxSize()) {
            when (state) {
                is UiState.Loading -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                is UiState.Error -> Text("Erro: ${(state as UiState.Error).message}", modifier = Modifier.align(Alignment.Center))
                is UiState.Success -> HolidayList((state as UiState.Success).holidays)
            }
        }
    }
}

@Composable
fun HolidayList(holidays: List<Holiday>) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(holidays) { holiday ->
            HolidayItem(holiday)
        }
    }
}

@Composable
fun HolidayItem(holiday: Holiday) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = formatDate(holiday.date), style = MaterialTheme.typography.titleMedium)

            Text(text = holiday.name, style = MaterialTheme.typography.bodyLarge)
            holiday.type?.let {
                Spacer(modifier = Modifier.height(4.dp))
                holiday.type?.let {
                    Text(text = "Tipo: ${translateType(it)}", style = MaterialTheme.typography.bodySmall)
                }

            }
        }
    }
}
