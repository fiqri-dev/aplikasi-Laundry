package com.example.fiqrilaundryapp.data.model

data class LaundryOrder(
    val nama: String,
    val berat: String,
    val layanan: String,
    val antarJemput: Boolean,
    val parfumPremium: Boolean,
    val lipatRapi: Boolean,
    val tanggal: String,
    val jam: String
)
