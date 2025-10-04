package com.example.uispotifyconcompose.data

import com.example.uispotifyconcompose.model.Playlist
import com.example.uispotifyconcompose.model.Song

private val songsTopHits = listOf(
    Song(
        "Busy Woman", "Sabrina Carpenter",
        "https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4"
    ),
    Song(
        "Die With A Smile", "Lady Gaga, Bruno Mars",
        "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f"
    ),
    Song(
        "Messy", "Lola Young",
        "https://images.unsplash.com/photo-1507874457470-272b3c8d8ee2"
    )
)

private val songsVivaLatino = listOf(
    Song(
        "Morena", "Nicky Jam, Peso Pluma",
        "https://images.unsplash.com/photo-1515378791036-0648a3ef77b2"
    ),
    Song(
        "7 Días", "Gabito Ballesteros",
        "https://images.unsplash.com/photo-1502772066658-3006ff41449a"
    ),
    Song(
        "Bailé Inolvidable", "Bad Bunny",
        "https://images.unsplash.com/photo-1487215078519-e21cc028cb29"
    )
)

private val songsRapCaviar = listOf(
    Song(
        "Gimme a Hug", "Drake",
        "https://images.unsplash.com/photo-1492684223066-81342ee5ff30"
    ),
    Song(
        "TV Off", "Kendrick Lamar",
        "https://images.unsplash.com/photo-1485579149621-3123dd979885"
    ),
    Song(
        "Brian Steele", "Drake",
        "https://images.unsplash.com/photo-1470225620780-dba8ba36b745"
    )
)

val demoPlaylists = listOf(
    Playlist(
        "Today's Top Hits",
        "https://picsum.photos/800/400?random=1",
        songsTopHits
    ),
    Playlist(
        "Viva Latino",
        "https://picsum.photos/800/400?random=2",
        songsVivaLatino
    ),
    Playlist(
        "RapCaviar",
        "https://picsum.photos/800/400?random=3",
        songsRapCaviar
    )
)
