package br.edu.ifpe.aquarelapapelaria.ui.theme

// Fronteira: tema Material 3 do app, usando as cores do PRD.

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EsquemaClaro = lightColorScheme(
    primary = AzulAquarela,
    onPrimary = BrancoPuro,
    primaryContainer = AzulAquarela.copy(alpha = 0.1f),
    onPrimaryContainer = AzulEscuro,
    secondary = LaranjaSuave,
    onSecondary = BrancoPuro,
    secondaryContainer = LaranjaSuave.copy(alpha = 0.1f),
    onSecondaryContainer = LaranjaEscuro,
    background = FundoClaro,
    surface = BrancoPuro,
    onBackground = TextoEscuro,
    onSurface = TextoEscuro,
    surfaceVariant = FundoClaro,
    onSurfaceVariant = TextoCinza,
    outline = TextoCinza.copy(alpha = 0.5f),
    error = ErroVermelho,
    onError = BrancoPuro
)

@Composable
fun AquarelaPapelariaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaClaro,
        typography = Typography,
        content = content
    )
}
