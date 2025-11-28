package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artspace.ui.theme.GreetingCardTheme

class ArtSpace : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingCardTheme {
                CenteredImageWithButtons()
            }
        }
    }
}
@Composable
fun CenteredImageWithButtons(modifier: Modifier = Modifier) {

    val resources = listOf(
        ImageAndText(image = R.drawable.image1, text = R.string.title1),
        ImageAndText(image = R.drawable.image2, text = R.string.title2),
        ImageAndText(image = R.drawable.image3, text = R.string.title3),
        ImageAndText(image = R.drawable.image4, text = R.string.title4),
        ImageAndText(image = R.drawable.image5, text = R.string.title5),
        ImageAndText(image = R.drawable.image6, text = R.string.title6)
    )


    var viewIndex by remember { mutableStateOf(0) }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = resources[viewIndex].image),
            contentDescription = null,
            modifier = Modifier.size(400.dp)
        )
        Text(
            text = stringResource(resources[viewIndex].text),
            modifier =
                Modifier.background(
                    color = Color.LightGray,
                    shape = RoundedCornerShape(2.dp)
                )
                .padding(8.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(
                onClick = {
                    viewIndex = (viewIndex - 1 + 6) % 6
                }
            ) {
                Text("Назад")
            }

            Button(
                onClick = {
                    viewIndex = (viewIndex + 1) % 6
                }
            ) {
                Text("Вперед")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    GreetingCardTheme {
        CenteredImageWithButtons()
    }
}

data class ImageAndText(
    val image: Int,
    val text: Int
)