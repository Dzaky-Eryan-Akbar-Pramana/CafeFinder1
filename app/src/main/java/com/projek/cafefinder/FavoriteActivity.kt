package com.projek.cafefinder

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class FavoriteActivity : AppCompatActivity() {

    private lateinit var toolbar: MaterialToolbar
    private lateinit var rvFavoriteCafes: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvEmpty: TextView

    private lateinit var cafeAdapter: CafeAdapter
    private val favoriteCafeList = mutableListOf<Cafe>()

    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorite)

        toolbar = findViewById(R.id.toolbar_favorite)
        rvFavoriteCafes = findViewById(R.id.rv_favorite_cafes)
        progressBar = findViewById(R.id.progress_bar)
        tvEmpty = findViewById(R.id.tv_empty)

        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()

        setupToolbar()
        setupRecyclerView()
        loadFavoriteCafes()
    }

    private fun setupToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressed() }
    }

    private fun setupRecyclerView() {
        cafeAdapter = CafeAdapter(favoriteCafeList)
        rvFavoriteCafes.layoutManager = LinearLayoutManager(this)
        rvFavoriteCafes.adapter = cafeAdapter
    }

    private fun loadFavoriteCafes() {
        progressBar.visibility = View.VISIBLE
        tvEmpty.visibility = View.GONE
        rvFavoriteCafes.visibility = View.GONE

        val userId = auth.currentUser?.uid
        if (userId == null) {
            progressBar.visibility = View.GONE
            tvEmpty.visibility = View.VISIBLE
            tvEmpty.text = "Silakan login untuk melihat kafe favorit"
            return
        }

        firestore.collection("users").document(userId).collection("favorites")
            .get()
            .addOnSuccessListener { documents ->
                if (documents.isEmpty) {
                    progressBar.visibility = View.GONE
                    tvEmpty.visibility = View.VISIBLE
                } else {
                    favoriteCafeList.clear()
                    for (document in documents) {
                        val cafe = document.toObject(Cafe::class.java)
                        favoriteCafeList.add(cafe)
                    }
                    cafeAdapter.notifyDataSetChanged()
                    progressBar.visibility = View.GONE
                    rvFavoriteCafes.visibility = View.VISIBLE
                }
            }
            .addOnFailureListener { exception ->
                progressBar.visibility = View.GONE
                tvEmpty.visibility = View.VISIBLE
                tvEmpty.text = "Gagal memuat data: ${exception.message}"
            }
    }
}
