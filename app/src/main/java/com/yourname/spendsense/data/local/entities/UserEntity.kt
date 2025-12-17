package com.yourname.spendsense.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val email: String,
    val password: String, // In production, this should be hashed
    val fullName: String,
    val isAdmin: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val profilePicture: String = "",
    val phoneNumber: String = ""
)