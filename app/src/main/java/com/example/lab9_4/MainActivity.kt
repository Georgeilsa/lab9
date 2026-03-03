package com.example.lab9_4

import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLink1 = findViewById<Button>(R.id.btnLink1)
        val btnLink2 = findViewById<Button>(R.id.btnLink2)
        val btnLink3 = findViewById<Button>(R.id.btnLink3)

        btnLink1.setOnClickListener { openLink("http://nstu.ru") }
        btnLink2.setOnClickListener { openLink("https://yandex.ru") }
        btnLink3.setOnClickListener { openLink("https://google.com") }
    }

    private fun openLink(url: String) {
        // Проверяем интернет
        if (!isInternetAvailable()) {
            Toast.makeText(this, "Нет подключения к интернету", Toast.LENGTH_LONG).show()
            return
        }

        // Создаем Intent для открытия в нашей WebViewActivity
        val intent = Intent(this, WebViewActivity::class.java).apply {
            data = Uri.parse(url)
        }

        // Используем createChooser для выбора приложения
        val chooser = Intent.createChooser(intent, "Открыть ссылку с помощью...")
        startActivity(chooser)
    }

    private fun isInternetAvailable(): Boolean {
        val connectivityManager = getSystemService(CONNECTIVITY_SERVICE) as ConnectivityManager

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val network = connectivityManager.activeNetwork ?: return false
            val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false

            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                    capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                    capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
        } else {
            @Suppress("DEPRECATION")
            val networkInfo = connectivityManager.activeNetworkInfo
            @Suppress("DEPRECATION")
            networkInfo != null && networkInfo.isConnected
        }
    }
}