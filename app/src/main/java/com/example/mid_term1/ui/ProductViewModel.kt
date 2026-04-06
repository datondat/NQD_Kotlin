package com.example.mid_term1.ui

import android.net.Uri
import androidx.lifecycle.ViewModel
import com.example.mid_term1.data.Product
import com.example.mid_term1.data.ProductUiState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProductViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance().collection("products")
    private val storage = FirebaseStorage.getInstance().reference

    private val _uiState = MutableStateFlow(ProductUiState())
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init {
        // Lấy dữ liệu Real-time (Yêu cầu 1)
        db.addSnapshotListener { snapshot, _ ->
            val list = snapshot?.toObjects(Product::class.java) ?: emptyList()
            _uiState.update { it.copy(products = list) }
        }
    }

    // Đăng ký tài khoản
    fun register(email: String, pass: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        if (email.isEmpty() || pass.isEmpty()) {
            onError("Vui lòng điền đủ Email và Pass")
            return
        }
        auth.createUserWithEmailAndPassword(email, pass)
            .addOnSuccessListener {
                _uiState.update { it.copy(userEmail = email, isAdmin = email.contains("admin")) }
                onSuccess()
            }
            .addOnFailureListener { onError("Lỗi đăng ký: ${it.message}") }
    }

    // Đăng nhập (Chỉ giữ 1 hàm duy nhất này)
    fun login(email: String, pass: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        if (email.isEmpty() || pass.isEmpty()) {
            onError("Vui lòng điền đủ Email và Pass")
            return
        }
        auth.signInWithEmailAndPassword(email, pass)
            .addOnSuccessListener {
                _uiState.update { it.copy(userEmail = email, isAdmin = email.contains("admin")) }
                onSuccess()
            }
            .addOnFailureListener { onError("Lỗi đăng nhập: ${it.message}") }
    }

    fun logout() {
        auth.signOut()
        _uiState.update { it.copy(userEmail = null, isAdmin = false) }
    }

    fun saveProduct(id: String?, name: String, type: String, price: String, uri: Uri?) {
        val docRef = db.document()
        val id = docRef.id
        if (uri != null) {
            val fileRef = storage.child("midterm/$id.jpg")
            fileRef.putFile(uri).addOnSuccessListener {
                fileRef.downloadUrl.addOnSuccessListener { downloadUrl ->
                    docRef.set(Product(id, name, type, price.toLongOrNull() ?: 0, downloadUrl.toString()))
                }
            }
        } else {
            docRef.set(Product(id, name, type, price.toLongOrNull() ?: 0, ""))
        }
    }

    fun deleteProduct(id: String) {
        db.document(id).delete()
    }
}