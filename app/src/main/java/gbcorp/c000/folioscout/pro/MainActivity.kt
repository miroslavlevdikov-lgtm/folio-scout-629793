package gbcorp.c000.folioscout.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import gbcorp.c000.folioscout.pro.ui.composable.approot.AppRoot
import gbcorp.c000.folioscout.pro.ui.theme.ProductAppHJVLLTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProductAppHJVLLTheme {
                AppRoot()
            }
        }
    }
}