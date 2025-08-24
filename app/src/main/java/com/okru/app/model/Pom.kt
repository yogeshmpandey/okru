package com.okru.app.model

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class Pom(
    val elapsed: Long? = null,
    val modifiedUTC: Long? = null,
    val startUTC: Long? = null,
    val status: String? = null, // "inprogress", "pause", or "finished"
    val text: String? = null
)
