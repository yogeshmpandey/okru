package com.okru.app.model

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class KeyResult(
    val result: String? = null,
    val metric: String? = null,
    val progress: List<Int>? = null
)
