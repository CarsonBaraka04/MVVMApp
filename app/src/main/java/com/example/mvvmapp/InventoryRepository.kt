package com.example.mvvmapp

import kotlinx.coroutines.flow.Flow

class InventoryRepository(private val inventoryDao: InventoryDao) {

    fun getAllItems(): Flow<List<InventoryItem>> = inventoryDao.getAllItems()

    suspend fun insert(item: InventoryItem) = inventoryDao.insert(item)

    suspend fun update(item: InventoryItem) = inventoryDao.update(item)

    suspend fun delete(item: InventoryItem) = inventoryDao.delete(item)
}