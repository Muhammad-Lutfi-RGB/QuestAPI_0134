package com.example.pertemu11.uicontroller.route

import com.example.pertemu11.R

object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_Siswa"
    override val titleRes = R.string.detail_siswa
    const val itemIdArg = "itemId"
    val routeWithArgs = "$route/{$itemIdArg}"
}