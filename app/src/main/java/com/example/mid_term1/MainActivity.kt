package com.example.mid_term1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mid_term1.ui.AdminScreen
import com.example.mid_term1.ui.AuthScreen
import com.example.mid_term1.ui.ProductViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: ProductViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsState()

            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    if (uiState.userEmail == null) {
                        // Chưa đăng nhập
                        AuthScreen(viewModel = viewModel, onAuthSuccess = { /* Tự động cập nhật qua uiState */ })
                    } else {
                        // Đã đăng nhập -> Vào màn hình chính (Admin)
                        AdminScreen(viewModel = viewModel)
                    }
                }
            }
        }
    }
}