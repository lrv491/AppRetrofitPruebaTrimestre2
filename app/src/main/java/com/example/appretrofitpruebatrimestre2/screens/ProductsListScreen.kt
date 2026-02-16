package com.example.appretrofitpruebatrimestre2.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.appretrofitpruebatrimestre2.data.model.Product
import com.example.appretrofitpruebatrimestre2.presentation.viewmodel.ProductViewModel
import com.example.appretrofitpruebatrimestre2.presentation.viewmodel.UiState
import androidx.compose.foundation.lazy.items


@Composable
fun ProductsScreen(vm: ProductViewModel){

    when(val state = vm.state){
        UiState.Loading -> Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            CircularProgressIndicator()
        }

        is UiState.Error -> Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ){
            Column {
                Text("Error: ${state.msg}")
                Spacer(Modifier.height(12.dp))
                Button(onClick = { vm.loadProducts() }) {
                    Text("Reintentar")
                }
            }
        }

        is UiState.Success -> LazyColumn (
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ){
            items(state.data){ product ->
                VistaProducto(product)
            }
        }
    }
}

@Composable
fun VistaProducto(producto: Product){
    Card(
        modifier = Modifier.fillMaxWidth()
            .padding(10.dp)
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = producto.name,
                style = MaterialTheme.typography.titleMedium,
                color = Color.Magenta
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = producto.description,
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(modifier = Modifier.height(4.dp))
            AsyncImage(
                model = producto.image,
                contentDescription = "Imagen del producto " + producto.name,
                modifier = Modifier.size(350.dp),
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text("Precio: ${producto.price} €",
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(modifier = Modifier.height(4.dp))

            Text("Categoría: ${producto.category}",
                style = MaterialTheme.typography.bodyMedium,
            )

            Spacer(modifier = Modifier.height(4.dp))
            if(producto.active){
                Text("En Stock",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF177D05)
                )
            }else{
                Text("Sin Stock",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Red
                )
            }
        }

    }
    Spacer(Modifier.height(10.dp))
    /*Column(modifier = Modifier.fillMaxWidth()
        .background(
            Color(0xFF2C2C2C)
        )
        .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {



    }*/

}