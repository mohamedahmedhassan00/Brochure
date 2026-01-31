package mo.study.brochures

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import mo.study.brochures.ui.theme.BrochuresTheme
import mo.study.brochures.ui.BrochureScreen

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BrochuresTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BrochureScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
