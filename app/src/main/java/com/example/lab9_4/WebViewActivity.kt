package com.example.lab9_4

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class WebViewActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var tvUrl: TextView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_webview)

        webView = findViewById(R.id.webView)
        tvUrl = findViewById(R.id.tvUrl)

        // Получаем URL из Intent
        val url = intent.data?.toString() ?: "http://nstu.ru"

        // Настройка WebView
        webView.settings.javaScriptEnabled = true
        webView.settings.builtInZoomControls = true
        webView.settings.displayZoomControls = false

        // Устанавливаем WebViewClient для обработки навигации
        webView.webViewClient = MyWebViewClient()

        // Загружаем страницу
        tvUrl.text = "Загрузка: $url"
        webView.loadUrl(url)
    }

    // Обработка кнопки "Назад"
    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }


    inner class MyWebViewClient : WebViewClient() {

        // Для новых устройств
        override fun shouldOverrideUrlLoading(
            view: WebView,
            request: WebResourceRequest
        ): Boolean {
            val url = request.url.toString()

            // Загружаем все ссылки внутри нашего WebView
            view.loadUrl(url)
            tvUrl.text = url
            return true
        }

        // Для старых устройств
        override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
            // Загружаем все ссылки внутри нашего WebView
            view.loadUrl(url)
            tvUrl.text = url
            return true
        }

        // Когда страница загружена
        override fun onPageFinished(view: WebView, url: String) {
            super.onPageFinished(view, url)
            tvUrl.text = url
        }
    }
}