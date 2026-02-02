package mo.study.brochures.navigation

import androidx.compose.ui.Modifier
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import mo.study.brochures.brochures.BrochureScreen

const val BROCHURES_ROUTE = "brochures"

fun NavGraphBuilder.brochuresGraph(
    modifier: Modifier = Modifier
) {
    composable(route = BROCHURES_ROUTE) {
        BrochureScreen(modifier = modifier)
    }
}
