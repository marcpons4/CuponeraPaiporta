package com.example.cuponerapaiporta.domain.repository
import com.example.cuponerapaiporta.domain.model.Comercio
import com.example.cuponerapaiporta.domain.model.Cupon

interface HomeRepository {
    suspend fun obtenerComerciosDestacados(): List<Comercio>
    suspend fun obtenerCuponesDestacados(): List<Cupon>
}
