package com.example.travelupa.data.dao

import androidx.room.*
import com.example.travelupa.data.entity.ImageEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ImageDao {

    // --- Query Section ---

    @Query("SELECT * FROM images")
    fun getAllImages(): Flow<List<ImageEntity>>

    @Query("SELECT * FROM images WHERE id = :imageId")
    fun getImageById(imageId: Long): ImageEntity?

    @Query("SELECT * FROM images WHERE tempatWisataId = :firestoreId")
    fun getImageByTempatWisataId(firestoreId: String): ImageEntity?

    // --- Transaction Section ---

    @Delete
    fun delete(image: ImageEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(image: ImageEntity): Long
}