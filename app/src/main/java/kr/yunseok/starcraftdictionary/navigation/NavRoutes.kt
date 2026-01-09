package kr.yunseok.starcraftdictionary.navigation

object NavRoutes {
    const val RACE_SELECTION = "race_selection"
    const val UNIT_LIST = "unit_list/{race}"
    const val UNIT_DETAIL = "unit_detail/{unitId}"

    fun unitList(race: String) = "unit_list/$race"
    fun unitDetail(unitId: String) = "unit_detail/$unitId"
}
