package com.example.topplaygroundcompose.data.mapper

import com.example.topplaygroundcompose.data.local.entity.SavedSongEntity
import com.example.topplaygroundcompose.data.remote.dto.SongDto
import com.example.topplaygroundcompose.domain.model.Song

fun SongDto.toDomain(): Song {
    val artworkUrl = attributes.artwork?.url?.replace("{w}", "300")?.replace("{h}", "300")
    val previewUrl = attributes.previews?.firstOrNull()?.url
    
    return Song(
        id = id,
        name = attributes.name,
        artistName = attributes.artistName,
        albumName = attributes.albumName,
        artworkUrl = artworkUrl,
        previewUrl = previewUrl,
        url = attributes.url
    )
}

fun Song.toEntity(): SavedSongEntity {
    return SavedSongEntity(
        id = id,
        name = name,
        artistName = artistName,
        albumName = albumName,
        artworkUrl = artworkUrl,
        previewUrl = previewUrl,
        url = url
    )
}

fun SavedSongEntity.toDomain(): Song {
    return Song(
        id = id,
        name = name,
        artistName = artistName,
        albumName = albumName,
        artworkUrl = artworkUrl,
        previewUrl = previewUrl,
        url = url
    )
}

