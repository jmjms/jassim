package com.example.tv
import android.os.Bundle; import android.webkit.*; import androidx.appcompat.app.AppCompatActivity
class MainActivity:AppCompatActivity(){ lateinit var w:WebView
 override fun onCreate(s:Bundle?){super.onCreate(s); w=WebView(this); setContentView(w)
  w.settings.javaScriptEnabled=true; w.settings.domStorageEnabled=true; w.settings.mediaPlaybackRequiresUserGesture=false
  w.webViewClient=WebViewClient(); w.webChromeClient=WebChromeClient()
  w.loadUrl("file:///android_asset/index.html") }
 override fun onBackPressed(){ if(w.canGoBack()) w.goBack() else super.onBackPressed() } }
