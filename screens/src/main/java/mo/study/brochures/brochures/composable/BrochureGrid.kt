package mo.study.brochures.brochures.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import mo.study.brochures.domain.brochures.models.Brochure
import mo.study.brochures.brochures.mock.mockBrochures
import mo.study.core_ui.theme.BrochuresTheme

@Composable
fun BrochureGrid(
    brochures: List<Brochure>,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val columns = if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) 3 else 2

    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = brochures,
            key = { it.id },
            span = { brochure ->
                if (brochure.isPremium) {
                    GridItemSpan(maxLineSpan)
                } else {
                    GridItemSpan(1)
                }
            }
        ) { brochure ->
            BrochureCard(brochure = brochure)
        }
    }
}

@PreviewScreenSizes
@Composable
private fun BrochureGridPreview(){
    BrochuresTheme {
        BrochureGrid(mockBrochures)
    }
}