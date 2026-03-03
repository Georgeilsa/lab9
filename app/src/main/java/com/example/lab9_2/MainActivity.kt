package com.example.lab9_2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnPhone1: Button
    private lateinit var btnPhone2: Button
    private lateinit var btnPhone3: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация кнопок
        btnPhone1 = findViewById(R.id.btnPhone1)
        btnPhone2 = findViewById(R.id.btnPhone2)
        btnPhone3 = findViewById(R.id.btnPhone3)

        // Установка обработчиков
        btnPhone1.setOnClickListener {
            dialPhoneNumber("+79268888888")
        }

        btnPhone2.setOnClickListener {
            dialPhoneNumber("+74951234567")
        }

        btnPhone3.setOnClickListener {
            dialPhoneNumber("88005553535")
        }
    }

    /**
     * Метод для вызова приложения Телефон с указанным номером
     */
    private fun dialPhoneNumber(phoneNumber: String) {
        try {
            // Создаем Intent с действием ACTION_DIAL
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$phoneNumber")
            }

            // Упрощенный вариант - всегда пытаемся запустить
            startActivity(intent)

        } catch (e: Exception) {
            // Если не получилось открыть звонилку, показываем номер
            Toast.makeText(
                this,
                "Номер для звонка: $phoneNumber",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}