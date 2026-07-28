package com.ahmad.raza.dailypulse.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.ahmad.raza.dailypulse.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Toolbar(title: String, onBackButtonClick: () -> Unit) {
    TopAppBar(
        title = { Text(text = title) },
        navigationIcon = {
            IconButton(onBackButtonClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_back),
                    contentDescription = "Back Button"
                )
            }
        }

    )
}