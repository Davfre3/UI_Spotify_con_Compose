package com.example.uispotifyconcompose.model

data class Playlist(
    val title: String,
    val coverUrl: String,
    val songs: List<Song>
)

