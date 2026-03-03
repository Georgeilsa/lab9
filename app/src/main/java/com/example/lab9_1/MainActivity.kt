package com.example.lab9_1

import android.content.Context
import android.graphics.Color
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.net.InetSocketAddress
import java.net.Socket
import java.net.UnknownHostException
import java.util.concurrent.Executors

class MainActivity : AppCompatActivity() {

    private lateinit var btnCheckInternet: ImageButton
    private lateinit var tvStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnCheckInternet = findViewById(R.id.btnCheckInternet)
        tvStatus = findViewById(R.id.tvStatus)

        // Устанавливаем начальное состояние (фон и изображение)
        resetToInitialState()

        btnCheckInternet.setOnClickListener {
            checkInternetConnection()
        }
    }

    /**
     * Сброс к начальному состоянию
     */
    private fun resetToInitialState() {
        // Устанавливаем изображение двери из XML
        btnCheckInternet.setImageResource(R.drawable.door)
        // Устанавливаем начальный фон (фиолетовый)
        btnCheckInternet.setBackgroundColor(Color.parseColor("#6200EE"))
        tvStatus.text = "Нажмите на кнопку для проверки"
        tvStatus.setTextColor(Color.parseColor("#666666"))
    }

    private fun checkInternetConnection() {
        // Сначала проверяем, есть ли вообще сетевое подключение
        val hasNetworkConnection = hasNetworkConnection()

        if (!hasNetworkConnection) {
            // Если нет даже подключения к сети
            updateUINoInternet()
            return
        }

        // Если есть подключение к сети, проверяем реальный доступ в интернет
        checkRealInternetAccess()
    }

    /**
     * Проверяет, есть ли подключение к сети (Wi-Fi или мобильная сеть)
     */
    private fun hasNetworkConnection(): Boolean {
        val connectivityManager = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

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

    /**
     * Проверяет реальный доступ в интернет через пинг
     */
    private fun checkRealInternetAccess() {
        // Показываем, что идет проверка
        tvStatus.text = "Проверка доступа в интернет..."
        tvStatus.setTextColor(Color.parseColor("#FF9800")) // Оранжевый

        // Запускаем проверку в отдельном потоке
        val executor = Executors.newSingleThreadExecutor()
        val handler = Handler(Looper.getMainLooper())

        executor.execute {
            // Пытаемся подключиться к надежному серверу
            val isOnline = try {
                val socket = Socket()
                // Пробуем подключиться к DNS Google (всегда доступен)
                socket.connect(InetSocketAddress("8.8.8.8", 53), 1500)
                socket.close()
                true
            } catch (e: UnknownHostException) {
                false
            } catch (e: Exception) {
                false
            }

            // Возвращаемся в главный поток для обновления UI
            handler.post {
                if (isOnline) {
                    updateUIInternetConnected()
                } else {
                    updateUINoInternet()
                }
            }
        }
    }

    /**
     * Обновляет UI для состояния "Интернет подключен"
     */
    private fun updateUIInternetConnected() {
        btnCheckInternet.setBackgroundColor(Color.parseColor("#4CAF50")) // Зеленый
        tvStatus.text = "Статус: Интернет подключен ✓"
        tvStatus.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_dark))

        Toast.makeText(
            applicationContext,
            "Подключение есть\nДобро пожаловать в приложение!",
            Toast.LENGTH_LONG
        ).show()
    }

    /**
     * Обновляет UI для состояния "Нет интернета"
     */
    private fun updateUINoInternet() {
        btnCheckInternet.setBackgroundColor(Color.parseColor("#F44336")) // Красный
        tvStatus.text = "Статус: Нет подключения ✗"
        tvStatus.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark))

        Toast.makeText(
            applicationContext,
            "Нет подключения\nРазрешите доступ и повторите попытку",
            Toast.LENGTH_LONG
        ).show()
    }
}