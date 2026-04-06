package com.example.mid_term1.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun AdminScreen(viewModel: ProductViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    var name by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var selectedUri by remember { mutableStateOf<Uri?>(null) }

    // Dùng 1 biến ID duy nhất để quản lý việc Sửa
    var editingId by remember { mutableStateOf<String?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? -> selectedUri = uri }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "QUẢN LÝ SẢN PHẨM", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Tên sản phẩm") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = type, onValueChange = { type = it }, label = { Text("Loại sản phẩm") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Giá sản phẩm") }, modifier = Modifier.fillMaxWidth())

        Row(modifier = Modifier.padding(vertical = 8.dp)) {
            Button(onClick = { launcher.launch("image/*") }) {
                Text(if (selectedUri != null) "ĐÃ CHỌN ẢNH" else "CHỌN ẢNH")
            }
            if (editingId != null) {
                TextButton(onClick = {
                    editingId = null; name = ""; type = ""; price = ""; selectedUri = null
                }) {
                    Text("HỦY SỬA", color = Color.Red)
                }
            }
        }

        Button(
            onClick = {
                // Truyền đúng thứ tự: id, name, type, price, uri
                viewModel.saveProduct(editingId, name, type, price, selectedUri)

                // Reset form
                editingId = null; name = ""; type = ""; price = ""; selectedUri = null
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = name.isNotEmpty()
        ) {
            Text(if (editingId == null) "THÊM SẢN PHẨM" else "CẬP NHẬT SẢN PHẨM")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Danh sách sản phẩm:", style = MaterialTheme.typography.titleMedium)

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(uiState.products) { product ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Hiển thị ảnh
                    if (product.fileUrl.isNotEmpty()) {
                        AsyncImage(model = product.fileUrl, contentDescription = null, modifier = Modifier.size(50.dp))
                    }

                    Column(modifier = Modifier.weight(1f).padding(start = 8.dp)) {
                        Text(text = product.name, style = MaterialTheme.typography.titleMedium)
                        Text(text = "${product.price} VND", style = MaterialTheme.typography.bodySmall)
                    }

                    // NÚT SỬA
                    IconButton(onClick = {
                        name = product.name
                        type = product.type
                        price = product.price.toString()
                        editingId = product.id
                    }) {
                        Icon(Icons.Default.Edit, contentDescription = "Sửa", tint = Color.Blue)
                    }

                    // NÚT XÓA
                    IconButton(onClick = { viewModel.deleteProduct(product.id) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Xóa", tint = Color.Red)
                    }
                }
                HorizontalDivider()
            }
        }
    }
}