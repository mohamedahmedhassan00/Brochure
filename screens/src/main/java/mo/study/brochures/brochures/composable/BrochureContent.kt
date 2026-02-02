package mo.study.brochures.brochures.composable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import mo.study.brochures.brochures.mock.mockBrochures
import mo.study.brochures.domain.brochures.models.Brochure
import mo.study.core_ui.theme.BrochuresTheme

@Composable
fun BrochureContent(
    brochures: List<Brochure>,
    modifier: Modifier = Modifier
) {
    if (brochures.isEmpty()) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(text = "No brochures within 5 km")
        }
    } else {
        BrochureGrid(
            brochures = brochures,
            modifier = modifier
        )
    }
}

@PreviewScreenSizes
@Composable
private fun BrochureContentPreview() {
    BrochuresTheme {
        BrochureContent(mockBrochures)
    }
}
