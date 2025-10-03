package com.ginaf.rekomendasibubur.ui.alternative

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.ginaf.rekomendasibubur.R
import com.ginaf.rekomendasibubur.data.room.Alternative
import com.ginaf.rekomendasibubur.data.room.AlternativeDatabase
import com.ginaf.rekomendasibubur.data.room.AlternativeRepository
import com.google.android.material.textfield.TextInputEditText

class AddAlternativeActivity : AppCompatActivity() {

    private val viewModel: AlternativeViewModel by viewModels {
        val dao = AlternativeDatabase.getDatabase(application).alternativeDao()
        AlternativeViewModelFactory(AlternativeRepository(dao))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_alternative)

        val etName = findViewById<TextInputEditText>(R.id.etName)
        val etTotalSales = findViewById<TextInputEditText>(R.id.etTotalSales)
        val etPrice = findViewById<TextInputEditText>(R.id.etPrice)
        val etFlavor = findViewById<TextInputEditText>(R.id.etFlavor)
        val etSize = findViewById<TextInputEditText>(R.id.etSize)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val name = etName.text.toString()
            val totalSales = etTotalSales.text.toString().toDoubleOrNull()
            val price = etPrice.text.toString().toDoubleOrNull()
            val flavor = etFlavor.text.toString().toDoubleOrNull()
            val size = etSize.text.toString().toDoubleOrNull()

            if (name.isEmpty() || totalSales == null || price == null || flavor == null || size == null) {
                Toast.makeText(this, "Please fill all fields correctly", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val alternative = Alternative(
                name = name,
                scoreTotalSales = totalSales,
                scorePrice = price,
                scoreFlavor = flavor,
                scoreSize = size
            )

            viewModel.insert(alternative)
            Toast.makeText(this, "Alternative added", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}