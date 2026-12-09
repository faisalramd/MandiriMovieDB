package com.mandiri.core.genre.data.mapper

import com.mandiri.core.genre.data.model.GenreDto
import com.mandiri.core.genre.data.model.GenreResponse
import com.mandiri.core.genre.domain.model.Genre

fun GenreDto.toDomain() = Genre(id = id, name = name)
fun GenreResponse.toDomain() = genres.map { it.toDomain() }