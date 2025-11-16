package com.example.mvvmapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

// MainActivity.kt
class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: InventoryViewModel
    private lateinit var editTextItemName: EditText
    private lateinit var editTextQuantity: EditText
    private lateinit var buttonAdd: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: InventoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize ViewModel directly (no factory)
        val database = InventoryDatabase.getDatabase(applicationContext)
        val repository = InventoryRepository(database.inventoryDao())
        viewModel = InventoryViewModel(repository)

        setupViews()
        setupRecyclerView()
        setupClickListeners()
        observeData()
    }

    private fun setupViews() {
        editTextItemName = findViewById(R.id.editTextItemName)
        editTextQuantity = findViewById(R.id.editTextQuantity)
        buttonAdd = findViewById(R.id.buttonAdd)
        recyclerView = findViewById(R.id.recyclerView)
    }

    private fun setupRecyclerView() {
        adapter = InventoryAdapter { item ->
            viewModel.deleteItem(item)
        }
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun setupClickListeners() {
        buttonAdd.setOnClickListener {
            addNewItem()
        }
    }

    private fun addNewItem() {
        val name = editTextItemName.text.toString().trim()
        val quantityText = editTextQuantity.text.toString().trim()

        if (name.isNotEmpty() && quantityText.isNotEmpty()) {
            val quantity = quantityText.toIntOrNull() ?: 0
            if (quantity > 0) {
                viewModel.addItem(name, quantity)
                editTextItemName.text.clear()
                editTextQuantity.text.clear()
            }
        }
    }

    private fun observeData() {
        lifecycleScope.launch {
            viewModel.allItems.collect { items ->
                adapter.submitList(items)
            }
        }
    }
}