package kr.yunseok.starcraftdictionary.data.model

import androidx.annotation.DrawableRes

data class StarCraftUnit(
    val id: String,
    val name: String,
    val race: Race,
    @DrawableRes val portraitRes: Int,
    val health: Int,
    val armor: Int,
    val attack: Int,
    val description: String
)
