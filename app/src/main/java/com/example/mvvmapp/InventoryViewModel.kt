package com.example.mvvmapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class InventoryViewModel(private val repository: InventoryRepository) : ViewModel() {

    val allItems: Flow<List<InventoryItem>> = repository.getAllItems()

    fun addItem(name: String, quantity: Int) {
        val item = InventoryItem(name = name, quantity = quantity)
        viewModelScope.launch {
            repository.insert(item)
        }
    }

    fun deleteItem(item: InventoryItem) {
        viewModelScope.launch {
            repository.delete(item)
        }
    }
}