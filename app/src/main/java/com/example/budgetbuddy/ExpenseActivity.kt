package com.example.budgetbuddy

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class ExpenseActivity : AppCompatActivity() {
    private val PICK_IMAGE = 1
    private var photoUri: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_expense)

        val btnUpload = findViewById<Button>(R.id.btnUploadPhoto)
        btnUpload.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            startActivityForResult(intent, PICK_IMAGE)
        }

        val btnSave = findViewById<Button>(R.id.btnSaveExpense)
        btnSave.setOnClickListener {
            val db = AppDatabase.getDatabase(this)
            lifecycleScope.launch {
                db.expenseDao().insert(
                    Expense(
                        category = "Food",
                        amount = 100.0,
                        description = "Lunch",
                        date = "2026-06-15",
                        photoUri = photoUri?.toString()
                    )
                )
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK) {
            photoUri = data?.data
        }
    }
}
