
package br.edu.ifpe.aquarelapapelaria

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.*
import kotlinx.coroutines.delay
import br.edu.ifpe.aquarelapapelaria.ui.navigation.AppNavGraph
import br.edu.ifpe.aquarelapapelaria.ui.theme.AquarelaPapelariaTheme
import br.edu.ifpe.aquarelapapelaria.ui.theme.AzulAquarela

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AquarelaPapelariaTheme {

                var mostrarSplash by remember {
                    mutableStateOf(true)
                }

                LaunchedEffect(Unit) {
                    delay(2000)
                    mostrarSplash = false
                }

                if (mostrarSplash) {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(AzulAquarela),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(
                                id = R.drawable.ic_launcher_foreground
                            ),
                            contentDescription = "Logo Aquarela Papelaria",
                            modifier = Modifier.size(190.dp)
                        )
                    }

                } else {
                    AppNavGraph()
                }
            }
        }
    }
}

