package kr.yunseok.starcraftdictionary.data.model

import androidx.annotation.DrawableRes
import kr.yunseok.starcraftdictionary.R

enum class Race(
    val displayName: String,
    @DrawableRes val imageRes: Int,
    val primaryColor: Long
) {
    PROTOSS("프로토스", R.drawable.race_protoss, 0xFFFFD700),
    TERRAN("테란", R.drawable.race_terran, 0xFF4169E1),
    ZERG("저그", R.drawable.race_zerg, 0xFF8B008B)
}
