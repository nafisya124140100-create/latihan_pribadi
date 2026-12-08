package com.example.latihan2.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

const val BASE_URL = "https://6b17b4ea130972d84bdc4964.mockapi.io/api/v1"

fun buatClient() = HttpClient {
    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true
        })
    }
}

class LaporanApi(private val client: HttpClient = buatClient()) {

    suspend fun getSemua(): List<LaporanDto> =
        client.get("$BASE_URL/laporan").body()

    suspend fun getSatu(id: Int): LaporanDto =
        client.get("$BASE_URL/laporan/$id").body()

    suspend fun kirim(baru: LaporanBaruDto): LaporanDto =
        client.post("$BASE_URL/laporan") {
            contentType(ContentType.Application.Json)
            setBody(baru)
        }.body()
}