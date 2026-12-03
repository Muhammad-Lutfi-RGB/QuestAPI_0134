package com.example.pertemu11.viewmodel

sealed interface StatusUIDetail {
    data class success(val satuSiswa: DataSiswa) : StatusUIDetail
    object Error : StatusUIDetail
    object Loading : StatusUIDetail
}
