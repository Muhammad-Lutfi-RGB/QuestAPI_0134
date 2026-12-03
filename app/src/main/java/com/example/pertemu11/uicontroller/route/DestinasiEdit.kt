package com.example.pertemu11.uicontroller.route

import com.example.pertemu11.R

object DestinasiEdit: DestinasiNavigasi {
    override val route = "Edit_Siswa"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "itemId"
    val routeWithArgs = "$route/{$itemIdArg}"
}