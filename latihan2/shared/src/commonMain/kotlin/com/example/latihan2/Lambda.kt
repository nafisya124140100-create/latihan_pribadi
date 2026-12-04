package com.example.latihan2

fun ulangi(jumlah: Int, aksi: (Int) -> Unit) {
    for (i in 1..jumlah) {
        aksi(i)
    }
}
fun main() {
    ulangi(5) { indeks ->
        println("Ini adalah pengulangan ke-$indeks")
    }
}