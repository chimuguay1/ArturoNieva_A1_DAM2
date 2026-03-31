package com.example.ringtones

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    private var mediaPlayer: MediaPlayer? = null

    private val ringtoneList = listOf(
        Ringtone("Ringtone 1", R.raw.audio1),
        Ringtone("Ringtone 2", R.raw.audio2),
        Ringtone("Ringtone 3", R.raw.audio3),
        Ringtone("Ringtone 4", R.raw.audio4),
        Ringtone("Ringtone 5", R.raw.audio5),
        Ringtone("Ringtone 6", R.raw.audio6),
        Ringtone("Ringtone 7", R.raw.audio7),
        Ringtone("Ringtone 8", R.raw.audio8),
        Ringtone("Ringtone 9", R.raw.audio9),
        Ringtone("Ringtone 10", R.raw.audio10)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                RingtonesScreen(
                    ringtoneList = ringtoneList,
                    onPlayClick = { ringtone ->
                        playAudio(ringtone.audioResId)
                    },
                    onStopClick = {
                        stopAudio()
                    }
                )
            }
        }
    }

    private fun playAudio(audioResId: Int) {
        try {
            stopAudio()
            mediaPlayer = MediaPlayer.create(this, audioResId)
            mediaPlayer?.start()

            mediaPlayer?.setOnCompletionListener {
                Toast.makeText(this, "Audio finalizado", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error al reproducir el audio", Toast.LENGTH_SHORT).show()
            e.printStackTrace()
        }
    }

    private fun stopAudio() {
        mediaPlayer?.let {
            if (it.isPlaying) {
                it.stop()
            }
            it.release()
        }
        mediaPlayer = null
    }

    override fun onDestroy() {
        super.onDestroy()
        stopAudio()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RingtonesScreen(
    ringtoneList: List<Ringtone>,
    onPlayClick: (Ringtone) -> Unit,
    onStopClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Ringtones")
                        Text(
                            text = "Galería moderna de tonos MP3",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF8F7FF)
                )
            )
        },
        containerColor = Color(0xFFF5F7FB)
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(ringtoneList) { index, ringtone ->
                RingtoneCard(
                    ringtone = ringtone,
                    description = "Tono ${index + 1} listo para reproducirse",
                    onPlayClick = { onPlayClick(ringtone) },
                    onStopClick = onStopClick
                )
            }
        }
    }
}

@Composable
fun RingtoneCard(
    ringtone: Ringtone,
    description: String,
    onPlayClick: () -> Unit,
    onStopClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {
            Text(
                text = ringtone.name,
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF1C1B1F)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF6B7280)
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onPlayClick,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6750A4)
                    )
                ) {
                    Text("Reproducir")
                }

                Button(
                    onClick = onStopClick,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFDC2626)
                    )
                ) {
                    Text("Detener")
                }
            }
        }
    }
}