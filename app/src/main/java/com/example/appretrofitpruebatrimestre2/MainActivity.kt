package com.example.appretrofitpruebatrimestre2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appretrofitpruebatrimestre2.presentation.viewmodel.ProductViewModel
import com.example.appretrofitpruebatrimestre2.screens.ProductsScreen
import com.example.appretrofitpruebatrimestre2.ui.theme.AppRetrofitPruebaTrimestre2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppRetrofitPruebaTrimestre2Theme {
                Surface{
                    val vm: ProductViewModel = viewModel()
                    ProductsScreen(vm)
                }
            }
        }
    }
}
