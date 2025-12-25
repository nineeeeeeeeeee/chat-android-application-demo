package com.example.mywebapp

import android.os.Bundle
import android.util.Log
import android.webkit.ConsoleMessage
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        WindowCompat.setDecorFitsSystemWindows(window, false)


        setContent {
            MyWebViewApp()
        }
    }
}

//@Composable
//fun MyWebViewApp() {
//    MaterialTheme {
////        Surface(
////            // ------------------- 修改位置 -------------------
////            modifier = androidx.compose.ui.Modifier.fillMaxSize()  // Surface 占满屏幕
////            // ------------------- 修改结束 -------------------
////        ) {
////            AndroidView(
////                factory = { context ->
////                    WebView(context).apply {
////                        settings.javaScriptEnabled = true
////                        webViewClient = WebViewClient()
////                        loadUrl("http://10.0.2.2:8080")
////                    }
////                },
////                // ------------------- 修改位置 -------------------
////                modifier = androidx.compose.ui.Modifier.fillMaxSize() // WebView 也占满 Surface
////                // ------------------- 修改结束 -------------------
////            )
////        }
//        Surface(modifier = Modifier.fillMaxSize().consumeWindowInsets(WindowInsets.systemBars)) {
//            AndroidView(
//                factory = { context ->
//                    WebView(context).apply {
//                        settings.javaScriptEnabled = true
//                        settings.loadWithOverviewMode = true
//                        settings.useWideViewPort = true
//                        webViewClient = WebViewClient()
//                        loadUrl("http://10.0.2.2:8080")
//                    }
//                },
//                modifier = Modifier.fillMaxSize()
//            )
//        }
//
//    }
//}

@Composable
fun MyWebViewApp() {
    MaterialTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                // ------------------- 核心修复 -------------------
                // 使用 windowInsetsPadding 来给系统栏留出空间
                // 这会自动计算状态栏高度和底部导航栏高度，并添加对应的 Padding
                .windowInsetsPadding(WindowInsets.systemBars)
            // ------------------- 修复结束 -------------------
        ) {
            AndroidView(
                factory = { context ->
                    WebView(context).apply {
                        settings.apply {
                            javaScriptEnabled = true
                            // 开启 DOM 存储，很多现代 Web App 需要这个才能正常显示
                            domStorageEnabled = true
                            loadWithOverviewMode = true
                            useWideViewPort = false
                            // 允许缩放，方便调试查看是否只是缩放问题
                            setSupportZoom(true)
                            builtInZoomControls = false
                        }
                        webViewClient = WebViewClient()
                        // 1. 设置 WebViewClient (处理页面加载)
                        //webViewClient = WebViewClient()

                        // 2. ------------------- 新增: 设置 WebChromeClient (处理 JS 日志) -------------------
                        webChromeClient = object : WebChromeClient() {
                            override fun onConsoleMessage(consoleMessage: ConsoleMessage?): Boolean {
                                consoleMessage?.apply {
                                    Log.d("WebViewConsole", "${message()} -- From line ${lineNumber()} of ${sourceId()}")
                                }
                                return true
                            }
                        }
                        loadUrl("http://10.0.2.2:8080")
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
