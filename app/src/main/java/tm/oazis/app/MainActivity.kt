package tm.oazis.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import tm.oazis.app.ui.navigation.AppNavHost
import tm.oazis.app.ui.theme.OazisTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            OazisTheme {
                AppNavHost()
            }
        }
    }
}
