package com.jij.notiftracker

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val notifs by AppDatabase.get(this).dao().getAll().collectAsState(initial = emptyList())
            var filter by remember { mutableStateOf("Alle") }

            MaterialTheme {
                Column(Modifier.padding(16.dp)) {
                    Text("Notif Tracker", style = MaterialTheme.typography.headlineMedium)
                    Button(onClick = {
                        startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
                    }) {
                        Text("Geef Melding-toegang")
                    }
                    Row {
                        listOf("Alle","Sociaal","Geld","Systeem","Overig").forEach { cat ->
                            FilterChip(selected = filter == cat, onClick = { filter = cat }, label = { Text(cat) }, modifier = Modifier.padding(2.dp))
                        }
                    }
                    LazyColumn {
                        items(notifs.filter { filter == "Alle" || it.category == filter }) { n ->
                            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                                Column(Modifier.padding(12.dp)) {
                                    Text("${n.app} • ${n.category}", style = MaterialTheme.typography.labelSmall)
                                    Text(n.title, style = MaterialTheme.typography.titleMedium)
                                    Text(n.text)
                                    Text(SimpleDateFormat("HH:mm dd-MM", Locale.getDefault()).format(Date(n.time)), style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
