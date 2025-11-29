package com.example.contact.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "Contacts")
 data class Contact(
    @PrimaryKey(autoGenerate = true)
    val id : Long = 0,
    val name : String = "",
    val  phoneNumber : String = "",
    val email : String? = null,
    val profilePicture : String? = null,
    val isFavorite : Boolean = false,
    val createAt : Long = System.currentTimeMillis()

)
