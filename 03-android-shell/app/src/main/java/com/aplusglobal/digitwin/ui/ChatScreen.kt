package com.aplusglobal.digitwin.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.aplusglobal.digitwin.net.ChatResult
import com.aplusglobal.digitwin.net.ManusClient
import kotlinx.coroutines.launch

private data class Msg(
    val fromUser: Boolean,
    val text: String,
    val taskId: String? = null,
    val taskStatus: String? = null,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen() {
    val scope = rememberCoroutineScope()
    var input by remember { mutableStateOf("") }
    var sending by remember { mutableStateOf(false) }
    val messages = remember { mutableStateListOf<Msg>() }

    Scaffold(
        topBar = { TopAppBar(title = { Text("DigiTwin") }) },
        bottomBar = {
            Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Ask DigiTwin to do something…") },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    enabled = !sending,
                )
                Spacer(Modifier.width(8.dp))
                Button(
                    enabled = input.isNotBlank() && !sending,
                    onClick = {
                        val text = input.trim()
                        input = ""
                        messages += Msg(true, text)
                        sending = true
                        scope.launch {
                            try {
                                val res: ChatResult = ManusClient.sendMessage("demo-user", text)
                                messages += Msg(false, res.reply, res.taskId, res.taskStatus)
                            } catch (e: Exception) {
                                messages += Msg(false, "Connection error: ${e.message}")
                            } finally {
                                sending = false
                            }
                        }
                    },
                ) { Text("Send") }
            }
        },
    ) { padding ->
        LazyColumn(
            Modifier.fillMaxSize().padding(padding).padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(messages) { message ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(message.text, style = MaterialTheme.typography.bodyLarge)
                        if (message.taskId != null) {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Task ${message.taskId.take(8)} • ${message.taskStatus ?: "queued"}",
                                style = MaterialTheme.typography.labelSmall,
                            )
                        }
                    }
                }
            }
        }
    }
}
