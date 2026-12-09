package prsentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.example.myapplication.CarouselItem

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    var checked by remember { mutableStateOf(true) }

    var currentSelection: String = "list_1";

    val itemMap: Map<String, List<CarouselItem>> = mapOf(
        "list_1" to listOf(
            CarouselItem(colorName = "Red", colorHex = Color.Red.toArgb()),
            CarouselItem(colorName = "Blue", colorHex = Color.Blue.toArgb()),)
        "list_2" to listOf(
            CarouselItem(colorName = "Green", colorHex = Color.Green.toArgb()),
            CarouselItem(colorName = "Gray", colorHex = Color.Gray.toArgb()),)
    )

    val pagerState = rememberPagerState(pageCount = {
        itemList.size
    })

    Column(modifier = modifier.padding(16.dp)) {
        HorizontalPager(state = pagerState) { pageIndex ->
            val itemList = itemMap[currentSelection]

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(height = 64.dp)
                    .padding(vertical = 16.dp)
                    .background(color = Color(itemList?.get(pageIndex)?.colorHex ?: Color()) )
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = { checked = it }
        )
        TextButton(onClick = { /* Handle click */ }) {
            Text("Text Button")
        }
        TextButton(onClick = { /* Handle click */ }) {
            Text("Text Button")
        }
        TextButton(onClick = { /* Handle click */ }) {
            Text("Text Button")
        }
    }

}