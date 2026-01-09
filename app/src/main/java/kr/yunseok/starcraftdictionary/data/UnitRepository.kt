package kr.yunseok.starcraftdictionary.data

import kr.yunseok.starcraftdictionary.R
import kr.yunseok.starcraftdictionary.data.model.Race
import kr.yunseok.starcraftdictionary.data.model.StarCraftUnit

object UnitRepository {

    private val allUnits = listOf(
        // 프로토스 유닛
        StarCraftUnit(
            id = "probe",
            name = "프로브",
            race = Race.PROTOSS,
            portraitRes = R.drawable.unit_probe,
            health = 20,
            armor = 0,
            attack = 5,
            description = "프로토스의 일꾼 유닛. 미네랄과 가스를 채취하고 건물을 소환한다. 전투력은 약하지만 경제의 핵심이다."
        ),
        StarCraftUnit(
            id = "zealot",
            name = "질럿",
            race = Race.PROTOSS,
            portraitRes = R.drawable.unit_zealot,
            health = 100,
            armor = 1,
            attack = 16,
            description = "프로토스의 기본 근접 전투 유닛. 강력한 사이오닉 블레이드를 사용하며 '나의 삶을 아이어를 위해!'라는 대사로 유명하다."
        ),
        StarCraftUnit(
            id = "dragoon",
            name = "드라군",
            race = Race.PROTOSS,
            portraitRes = R.drawable.unit_dragoon,
            health = 100,
            armor = 1,
            attack = 20,
            description = "전사한 기사의 영혼이 담긴 보행 전투 병기. 원거리 공격이 가능하며 공중 유닛도 공격할 수 있다."
        ),
        StarCraftUnit(
            id = "high_templar",
            name = "하이 템플러",
            race = Race.PROTOSS,
            portraitRes = R.drawable.unit_high_templar,
            health = 40,
            armor = 0,
            attack = 0,
            description = "강력한 사이오닉 능력을 가진 유닛. 사이오닉 스톰으로 적 무리를 쓸어버리거나, 두 명이 합체하여 아콘이 될 수 있다."
        ),
        StarCraftUnit(
            id = "carrier",
            name = "캐리어",
            race = Race.PROTOSS,
            portraitRes = R.drawable.unit_carrier,
            health = 300,
            armor = 4,
            attack = 48,
            description = "프로토스의 최강 공중 유닛. 인터셉터를 발진시켜 공격하며, 최대 8기의 인터셉터를 탑재할 수 있다."
        ),

        // 테란 유닛
        StarCraftUnit(
            id = "scv",
            name = "SCV",
            race = Race.TERRAN,
            portraitRes = R.drawable.unit_scv,
            health = 60,
            armor = 0,
            attack = 5,
            description = "테란의 일꾼 유닛. 자원을 채취하고 건물을 직접 건설한다. 건물과 기계 유닛을 수리할 수 있다."
        ),
        StarCraftUnit(
            id = "marine",
            name = "마린",
            race = Race.TERRAN,
            portraitRes = R.drawable.unit_marine,
            health = 40,
            armor = 0,
            attack = 6,
            description = "테란의 기본 보병 유닛. 가우스 라이플로 무장하며 스팀팩을 사용하면 이동속도와 공격속도가 증가한다."
        ),
        StarCraftUnit(
            id = "firebat",
            name = "파이어뱃",
            race = Race.TERRAN,
            portraitRes = R.drawable.unit_firebat,
            health = 50,
            armor = 1,
            attack = 16,
            description = "화염방사기로 무장한 근접 보병. 소형 유닛에게 강력하며 스팀팩을 사용할 수 있다."
        ),
        StarCraftUnit(
            id = "siege_tank",
            name = "시즈 탱크",
            race = Race.TERRAN,
            portraitRes = R.drawable.unit_siege_tank,
            health = 150,
            armor = 1,
            attack = 70,
            description = "테란의 주력 지상 유닛. 시즈 모드로 변형하면 장거리 포격이 가능하며 스플래시 데미지를 준다."
        ),
        StarCraftUnit(
            id = "battlecruiser",
            name = "배틀크루저",
            race = Race.TERRAN,
            portraitRes = R.drawable.unit_battlecruiser,
            health = 500,
            armor = 3,
            attack = 25,
            description = "테란의 최강 공중 전함. 야마토 캐논으로 260의 대미지를 줄 수 있다. '전투 순항 작전 개시'로 유명하다."
        ),

        // 저그 유닛
        StarCraftUnit(
            id = "drone",
            name = "드론",
            race = Race.ZERG,
            portraitRes = R.drawable.unit_drone,
            health = 40,
            armor = 0,
            attack = 5,
            description = "저그의 일꾼 유닛. 자원을 채취하고 건물로 변태한다. 건물이 되면 드론은 사라진다."
        ),
        StarCraftUnit(
            id = "zergling",
            name = "저글링",
            race = Race.ZERG,
            portraitRes = R.drawable.unit_zergling,
            health = 35,
            armor = 0,
            attack = 5,
            description = "저그의 기본 근접 유닛. 빠른 이동속도와 저렴한 비용이 특징이며 한 번에 두 마리씩 생산된다."
        ),
        StarCraftUnit(
            id = "hydralisk",
            name = "히드라리스크",
            race = Race.ZERG,
            portraitRes = R.drawable.unit_hydralisk,
            health = 80,
            armor = 0,
            attack = 10,
            description = "저그의 주력 원거리 유닛. 지상과 공중 모두 공격 가능하며 러커로 변태할 수 있다."
        ),
        StarCraftUnit(
            id = "mutalisk",
            name = "뮤탈리스크",
            race = Race.ZERG,
            portraitRes = R.drawable.unit_mutalisk,
            health = 120,
            armor = 0,
            attack = 9,
            description = "저그의 기본 공중 유닛. 빠른 이동속도와 바운스 공격이 특징이며 가디언이나 디바우러로 변태 가능하다."
        ),
        StarCraftUnit(
            id = "ultralisk",
            name = "울트라리스크",
            race = Race.ZERG,
            portraitRes = R.drawable.unit_ultralisk,
            health = 400,
            armor = 1,
            attack = 20,
            description = "저그의 최강 지상 유닛. 거대한 카이저 블레이드로 적을 베어버리며 높은 체력과 방어력을 자랑한다."
        )
    )

    fun getUnitsByRace(race: Race): List<StarCraftUnit> {
        return allUnits.filter { it.race == race }
    }

    fun getUnitById(id: String): StarCraftUnit? {
        return allUnits.find { it.id == id }
    }
}
