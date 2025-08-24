package com.okru.app.model

import com.google.firebase.database.IgnoreExtraProperties

@IgnoreExtraProperties
data class User(
    val name: String? = null,
    val firstName: String? = null,
    val photoURL: String? = null,
    val email: String? = null,
    val uid: String? = null,
    val userID: String? = null
)
