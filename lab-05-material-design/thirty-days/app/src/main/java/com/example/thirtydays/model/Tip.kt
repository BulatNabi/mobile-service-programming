package com.example.thirtydays.model

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector

data class Tip(
    val day: Int,
    @StringRes val titleRes: Int,
    @StringRes val descriptionRes: Int,
    val icon: ImageVector
)
