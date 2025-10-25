package com.calyrsoft.ucbp1.features.movie.domain.usecase

import com.calyrsoft.ucbp1.features.movie.domain.repository.IMoviesRepository

// PASO 5: CREAR EL USE CASE
class GetMovieCountUseCase(private val repository: IMoviesRepository) {
    suspend fun execute(): Int {
        return repository.getMovieCount()
    }
}