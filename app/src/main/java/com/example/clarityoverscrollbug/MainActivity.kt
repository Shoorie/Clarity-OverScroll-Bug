package com.example.clarityoverscrollbug

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.microsoft.clarity.Clarity
import com.microsoft.clarity.ClarityConfig

class MainActivity : ComponentActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    enableEdgeToEdge()
    initClarity()

    setContent {
      MaterialTheme {
        Scaffold { padding ->
          JankReproScreen(
            modifier = Modifier.padding(padding)
          )
        }
      }
    }
  }

  private fun initClarity() {
    val config = ClarityConfig(projectId = "YOUR_PROJECT_ID")
    Clarity.initialize(applicationContext, config)
  }
}

@Composable
private fun JankReproScreen(modifier: Modifier = Modifier) {
  val items = (1..100).map { "Item #$it" }

  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp)
  ) {
    items(items, key = { it }) { item ->
      ListItem(text = item)
    }
  }
}

@Composable
private fun ListItem(
  text: String,
  modifier: Modifier = Modifier
) {
  Card(modifier = modifier.fillMaxWidth()) {
    Column(modifier = Modifier.padding(16.dp)) {
      Text(
        text = text,
        style = MaterialTheme.typography.titleMedium
      )
      Text(
        text = "Scroll rapidly and trigger overscroll stretch effect",
        style = MaterialTheme.typography.bodyMedium
      )
    }
  }
}
