package kr.yunseok.starcraftdictionary.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import kr.yunseok.starcraftdictionary.data.UnitRepository
import kr.yunseok.starcraftdictionary.data.model.Race
import kr.yunseok.starcraftdictionary.ui.screen.RaceSelectionScreen
import kr.yunseok.starcraftdictionary.ui.screen.UnitDetailScreen
import kr.yunseok.starcraftdictionary.ui.screen.UnitListScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = NavRoutes.RACE_SELECTION
    ) {
        composable(NavRoutes.RACE_SELECTION) {
            RaceSelectionScreen(
                onRaceSelected = { race ->
                    navController.navigate(NavRoutes.unitList(race.name))
                }
            )
        }

        composable(
            route = NavRoutes.UNIT_LIST,
            arguments = listOf(navArgument("race") { type = NavType.StringType })
        ) { backStackEntry ->
            val raceName = backStackEntry.arguments?.getString("race") ?: return@composable
            val race = Race.valueOf(raceName)

            UnitListScreen(
                race = race,
                onUnitSelected = { unit ->
                    navController.navigate(NavRoutes.unitDetail(unit.id))
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = NavRoutes.UNIT_DETAIL,
            arguments = listOf(navArgument("unitId") { type = NavType.StringType })
        ) { backStackEntry ->
            val unitId = backStackEntry.arguments?.getString("unitId") ?: return@composable
            val unit = UnitRepository.getUnitById(unitId) ?: return@composable

            UnitDetailScreen(
                unit = unit,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
