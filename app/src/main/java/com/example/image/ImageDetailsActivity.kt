package com.example.image

import android.app.AlertDialog
import android.net.Uri
import android.os.Bundle
import android.provider.DocumentsContract
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ImageDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_image_details)

        val uriString = intent.getStringExtra("IMAGE_URI")
        val uri = Uri.parse(uriString)
        val name = intent.getStringExtra("IMAGE_NAME") ?: "Unknown"
        val size = intent.getLongExtra("IMAGE_SIZE", 0)
        val dateMillis = intent.getLongExtra("IMAGE_DATE", 0)

        findViewById<ImageView>(R.id.ivFullImage).setImageURI(uri)
        findViewById<TextView>(R.id.tvImageName).text = "Name: $name"
        findViewById<TextView>(R.id.tvImagePath).text = "Path: $uriString"
        findViewById<TextView>(R.id.tvImageSize).text = "Size: ${size / 1024} KB"
        findViewById<TextView>(R.id.tvImageDate).text = "Date: ${SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date(dateMillis))}"

        findViewById<Button>(R.id.btnDelete).setOnClickListener {
            showDeleteConfirmation(uri)
        }
    }

    private fun showDeleteConfirmation(uri: Uri) {
        AlertDialog.Builder(this)
            .setTitle("Delete Image")
            .setMessage("Are you sure you want to delete this image?")
            .setPositiveButton("Delete") { _, _ ->
                deleteImage(uri)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun deleteImage(uri: Uri) {
        try {
            if (DocumentsContract.deleteDocument(contentResolver, uri)) {
                Toast.makeText(this, "Image deleted", Toast.LENGTH_SHORT).show()
                finish() // Go back to Gallery
            } else {
                Toast.makeText(this, "Failed to delete image", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
}
