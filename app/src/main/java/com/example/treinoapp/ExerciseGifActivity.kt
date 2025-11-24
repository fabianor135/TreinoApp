package com.example.treinoapp

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ExerciseGifActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise_gif)

        val tvTitle = findViewById<TextView>(R.id.tvGifTitle)
        val webView = findViewById<WebView>(R.id.wvGif)

        val exerciseName = intent.getStringExtra("exerciseName") ?: ""
        val gifUrl = intent.getStringExtra("gifUrl") ?: ""

        tvTitle.text = exerciseName

        webView.settings.javaScriptEnabled = true
        webView.webViewClient = WebViewClient()
        webView.loadUrl(gifUrl)
    }
}
