package com.example.uispotifyconcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.uispotifyconcompose.data.demoPlaylists
import com.example.uispotifyconcompose.ui.BottomBar
import com.example.uispotifyconcompose.ui.HomeScreen
import com.example.uispotifyconcompose.ui.theme.UISpotifyConComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UISpotifyConComposeTheme {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    Column {
                        HomeScreen(playlists = demoPlaylists)
                        BottomBar() // opcional
                    }
                }
            }
        }
    }
}
