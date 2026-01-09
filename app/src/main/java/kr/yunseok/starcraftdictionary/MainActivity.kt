package kr.yunseok.starcraftdictionary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import kr.yunseok.starcraftdictionary.navigation.AppNavHost
import kr.yunseok.starcraftdictionary.ui.theme.StarCraftDictionaryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StarCraftDictionaryTheme {
                val navController = rememberNavController()
                AppNavHost(navController = navController)
            }
        }
    }
}
