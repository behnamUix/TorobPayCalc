package com.behnamuix.torobpay

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.behnamuix.torobpay.data.RatesRepository
import com.behnamuix.torobpay.ui.MainScreen
import com.behnamuix.torobpay.ui.MainViewModel
import com.behnamuix.torobpay.ui.theme.TorobPayTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels {
        MainViewModel.Factory(RatesRepository(applicationContext))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TorobPayTheme {
                MainScreen(viewModel = viewModel)
            }
        }
    }
}
