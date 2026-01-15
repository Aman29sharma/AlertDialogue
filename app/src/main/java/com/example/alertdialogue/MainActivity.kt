package com.example.alertdialogue

import android.content.DialogInterface
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.alertdialogue.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var selectedItem = 0
    private val selectedItems = BooleanArray(3)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btn1.setOnClickListener {

            val builder = AlertDialog.Builder(this)
            builder.setTitle("Are You Sure?")
            builder.setMessage("Do you want to close the App?")
            builder.setIcon(android.R.drawable.ic_dialog_alert)

            builder.setPositiveButton("Yes") { _, _ ->
                finish()
            }

            builder.setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }

            builder.show()
        }

        binding.btn2.setOnClickListener {

            val options = arrayOf("Gulab Jamun", "Rasmalai", "Kaju Katli")

            val builder2 = AlertDialog.Builder(this)
            builder2.setTitle("What is Your Favourite Sweet?")

            builder2.setSingleChoiceItems(options, 0) { _, which ->
                selectedItem = which
            }

            builder2.setPositiveButton("Submit") { _, _ ->
                Toast.makeText(
                    this,
                    "You selected: ${options[selectedItem]}",
                    Toast.LENGTH_SHORT
                ).show()
            }

            builder2.setNegativeButton("Decline") { dialog, _ ->
                dialog.dismiss()
            }

            builder2.show()
        }

        binding.btn3.setOnClickListener {

            val options = arrayOf("Gulab Jamun", "Rasmalai", "Kaju Katli")

            val builder3 = AlertDialog.Builder(this)
            builder3.setTitle("Select Your Favourite Sweets")

            builder3.setMultiChoiceItems(options, selectedItems) { _, which, isChecked ->
                selectedItems[which] = isChecked
            }

            builder3.setPositiveButton("Submit") { _, _ ->
                val result = StringBuilder()
                for (i in options.indices) {
                    if (selectedItems[i]) {
                        result.append(options[i]).append(" ")
                    }
                }

                Toast.makeText(
                    this,
                    "You selected: $result",
                    Toast.LENGTH_SHORT
                ).show()
            }

            builder3.setNegativeButton("Decline") { dialog, _ ->
                dialog.dismiss()
            }

            builder3.show()
        }
    }
}
