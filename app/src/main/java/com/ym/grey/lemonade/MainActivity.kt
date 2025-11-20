package com.ym.grey.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.currentCompositeKeyHash
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ym.grey.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                LemonadeApp(
                    modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.Center)
                )
            }
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun LemonadeAppPreview() {
        LemonadeTheme {
            LemonadeApp(
                modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.Center)
            )
        }
    }

    @Composable
    fun LemonadeApp(modifier: Modifier = Modifier) {
        var step by remember { mutableIntStateOf(1) }
        var squeezeCount by remember { mutableIntStateOf(1) }
        var isSqueezed by remember { mutableStateOf(false) }

        val onClick: () -> Unit = {
            when (step) {
                1 -> {
                    step++
                    squeezeCount = (2..4).random()
                }
                2 -> if (isSqueezed) {
                    step++
                } else if (squeezeCount == 1) {
                    isSqueezed = true
                    step++
                } else {
                    squeezeCount--
                }
                3 -> step++
                else -> {
                    step = 1
                    isSqueezed = false
                }
            }
        }


        val currentResource: CurrentResource = when (step) {
            1 -> CurrentResource(
                imgId = R.drawable.lemon_tree,
                imgLabel = R.string.lemon_tree_label,
                imgDesc = R.string.lemon_tree_desc
            )

            2 -> CurrentResource(
                imgId = R.drawable.lemon_squeeze,
                imgLabel = R.string.lemon_keep_squeeze_label,
                imgDesc = R.string.lemon_squeeze_desc
            )

            3 -> CurrentResource(
                imgId = R.drawable.lemon_drink,
                imgLabel = R.string.lemon_drink_label,
                imgDesc = R.string.lemon_drink_desc
            )

            4 -> CurrentResource(
                imgId = R.drawable.lemon_restart,
                imgLabel = R.string.lemon_restart_label,
                imgDesc = R.string.lemon_restart_desc
            )
            else -> {
                CurrentResource(
                    imgId = R.drawable.lemon_tree,
                    imgLabel = R.string.lemon_tree_label,
                    imgDesc = R.string.lemon_tree_desc
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .clickable{ onClick() }
                    .background(
                        shape = RoundedCornerShape(48.dp),
                        color = Color(0xFFC3ECD2)
                    )
                    .size(240.dp)
            ) {
                Image(
                    painter = painterResource(id = currentResource.image),
                    contentDescription = stringResource(id = currentResource.description)
                )
            }
            Spacer(
                modifier = Modifier.height(16.dp)
            )
            Text(
                text = stringResource(id = currentResource.label),
                fontSize = 18.sp
            )
        }
    }
}

class CurrentResource(
    @DrawableRes imgId: Int,
    @StringRes imgLabel: Int,
    @StringRes imgDesc: Int
) {
    val image = imgId
    var label = imgLabel
    val description = imgDesc
}
