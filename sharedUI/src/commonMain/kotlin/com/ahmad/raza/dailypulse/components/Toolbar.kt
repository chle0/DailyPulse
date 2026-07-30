package com.ahmad.raza.dailypulse.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import com.ahmad.raza.dailypulse.utils.appBarWindowInsets
import dailypulse.sharedui.generated.resources.Res
import dailypulse.sharedui.generated.resources.ic_back
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Toolbar(title: String, onBackButtonClick: () -> Unit) {
    TopAppBar(
        windowInsets = appBarWindowInsets,
        title = { Text(text = title) },
        navigationIcon = {
            IconButton(onClick = onBackButtonClick) {
                Icon(
                    painter = painterResource(Res.drawable.ic_back),
                    contentDescription = null
                )
            }
        }

    )
}