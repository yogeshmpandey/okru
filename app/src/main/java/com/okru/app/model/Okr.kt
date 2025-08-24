package com.okru.app.model

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class Okr(
    val id: Int? = null,
    val title: String? = null,
    val description: String? = null,
    val failureMode: String? = null,
    val category: String? = null,
    val keyResults: List<KeyResult>? = null
)
