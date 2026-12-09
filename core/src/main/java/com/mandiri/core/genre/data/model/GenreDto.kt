package com.mandiri.core.genre.data.model

data class GenreResponse(val genres: List<GenreDto>)

data class GenreDto(val id: Int, val name: String)