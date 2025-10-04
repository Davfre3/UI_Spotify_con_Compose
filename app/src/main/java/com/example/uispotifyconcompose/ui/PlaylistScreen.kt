package com.example.uispotifyconcompose.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.uispotifyconcompose.model.Playlist

@Composable
fun PlaylistScreen(
    playlist: Playlist,
    onPlayClick: () -> Unit = {}
) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            // Imagen con gradiente
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp) // un poco más grande
            ) {
                AsyncImage(
                    model = playlist.coverUrl,
                    contentDescription = playlist.title,
                    modifier = Modifier.matchParentSize(),
                    contentScale = ContentScale.Crop
                )
                // Degradado negro en la parte inferior
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.7f),
                                    Color.Transparent
                                ),
                                startY = 600f,
                                endY = 0f
                            )
                        )
                )
                // Título sobre la portada
                Text(
                    text = playlist.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                )
                // Botón play flotante
                FloatingActionButton(
                    onClick = onPlayClick,
                    containerColor = Color(0xFF1DB954),
                    contentColor = Color.Black,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                        .size(60.dp)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = "Play")
                }
            }
        }
        // Lista de canciones
        items(playlist.songs) { song ->
            SongItem(song = song)
        }
        item { Spacer(Modifier.height(24.dp)) }
    }
}
