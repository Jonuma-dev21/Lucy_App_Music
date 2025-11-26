package fr.univlille.tac.lucy.domain.repository

import fr.univlille.tac.lucy.data.model.Photo

interface PhotoRepository {
    suspend fun getPhotos(): List<Photo>
}

