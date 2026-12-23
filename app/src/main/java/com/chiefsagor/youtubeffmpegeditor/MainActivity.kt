package com.chiefsagor.youtubeffmpegeditor

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.chiefsagor.youtubeffmpegeditor.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var sourceUri: Uri? = null
    private var loopUri: Uri? = null

    private val sourcePicker =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            if (uri != null) {
                runCatching {
                    contentResolver.takePersistableUriPermission(
                        uri,
                        android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )
                }
                sourceUri = uri
                binding.sourceName.text = uri.lastPathSegment ?: uri.toString()
            }
        }

    private val loopPicker =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            if (uri != null) {
                runCatching {
                    contentResolver.takePersistableUriPermission(
                        uri,
                        android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )
                }
                loopUri = uri
                binding.loopName.text = uri.lastPathSegment ?: uri.toString()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.selectSource.setOnClickListener {
            sourcePicker.launch(arrayOf("video/*"))
        }

        binding.selectLoop.setOnClickListener {
            loopPicker.launch(arrayOf("video/*"))
        }

        binding.startProcess.setOnClickListener {
            if (sourceUri == null || loopUri == null) {
                Toast.makeText(
                    this,
                    "সোর্স এবং Loop—দুটি ভিডিও নির্বাচন করুন",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            binding.status.text =
                "দুটি ভিডিও নির্বাচন হয়েছে। এই প্রাথমিক সংস্করণে FFmpeg ইঞ্জিন এখনো যুক্ত হয়নি।"
            Toast.makeText(
                this,
                "এটি প্রাথমিক UI; এখনো ভিডিও রেন্ডার করে না।",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
