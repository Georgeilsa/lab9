package com.example.lab9_3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etEmailTo: EditText
    private lateinit var etEmailSubject: EditText
    private lateinit var etEmailBody: EditText
    private lateinit var btnClear: Button
    private lateinit var btnSend: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация полей
        etEmailTo = findViewById(R.id.etEmailTo)
        etEmailSubject = findViewById(R.id.etEmailSubject)
        etEmailBody = findViewById(R.id.etEmailBody)
        btnClear = findViewById(R.id.btnClear)
        btnSend = findViewById(R.id.btnSend)

        // Кнопка "Очистить"
        btnClear.setOnClickListener {
            clearForm()
        }

        // Кнопка "Отправить"
        btnSend.setOnClickListener {
            sendEmail()
        }
    }

    /**
     * Очистка всех полей формы
     */
    private fun clearForm() {
        etEmailTo.text.clear()
        etEmailSubject.text.clear()
        etEmailBody.text.clear()

        Toast.makeText(this, "Форма очищена", Toast.LENGTH_SHORT).show()
    }

    /**
     * Отправка email через Intent
     */
    private fun sendEmail() {
        // Получаем данные из полей
        val to = etEmailTo.text.toString().trim()
        val subject = etEmailSubject.text.toString().trim()
        val body = etEmailBody.text.toString().trim()

        // Проверка на пустые поля
        if (to.isEmpty()) {
            Toast.makeText(this, "Введите email получателя", Toast.LENGTH_SHORT).show()
            etEmailTo.requestFocus()
            return
        }

        if (subject.isEmpty()) {
            Toast.makeText(this, "Введите тему письма", Toast.LENGTH_SHORT).show()
            etEmailSubject.requestFocus()
            return
        }

        if (body.isEmpty()) {
            Toast.makeText(this, "Введите текст письма", Toast.LENGTH_SHORT).show()
            etEmailBody.requestFocus()
            return
        }

        // Создаем Intent для отправки email
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "message/rfc822" // Специальный тип для email
            putExtra(Intent.EXTRA_EMAIL, arrayOf(to))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }

        // Запускаем с выбором приложения
        try {
            startActivity(Intent.createChooser(intent, "Отправить email через..."))
        } catch (e: Exception) {
            Toast.makeText(this, "Нет приложений для отправки email", Toast.LENGTH_LONG).show()
        }
    }
}