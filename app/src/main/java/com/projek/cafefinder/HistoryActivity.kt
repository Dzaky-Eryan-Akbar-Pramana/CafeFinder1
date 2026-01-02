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

class HistoryActivity : AppCompatActivity() {

    private lateinit var toolbar: MaterialToolbar
    private lateinit var rvHistoryCafes: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvEmpty: TextView

    private lateinit var cafeAdapter: CafeAdapter
    private val historyCafeList = mutableListOf<Cafe>()

    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        toolbar = findViewById(R.id.toolbar_history)
        rvHistoryCafes = findViewById(R.id.rv_history_cafes)
        progressBar = findViewById(R.id.progress_bar_history)
        tvEmpty = findViewById(R.id.tv_empty_history)

        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()

        setupToolbar()
        setupRecyclerView()
        loadHistoryCafes()
    }

    private fun setupToolbar() {
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressed() }
    }

    private fun setupRecyclerView() {
        cafeAdapter = CafeAdapter(historyCafeList)
        rvHistoryCafes.layoutManager = LinearLayoutManager(this)
        rvHistoryCafes.adapter = cafeAdapter
    }

    private fun loadHistoryCafes() {
        progressBar.visibility = View.VISIBLE
        tvEmpty.visibility = View.GONE
        rvHistoryCafes.visibility = View.GONE

        val userId = auth.currentUser?.uid
        if (userId == null) {
            progressBar.visibility = View.GONE
            tvEmpty.visibility = View.VISIBLE
            tvEmpty.text = "Silakan login untuk melihat riwayat kunjungan"
            return
        }

        firestore.collection("users").document(userId).collection("history")
            .get()
            .addOnSuccessListener { documents ->
                if (documents.isEmpty) {
                    progressBar.visibility = View.GONE
                    tvEmpty.visibility = View.VISIBLE
                } else {
                    historyCafeList.clear()
                    for (document in documents) {
                        val cafe = document.toObject(Cafe::class.java)
                        historyCafeList.add(cafe)
                    }
                    cafeAdapter.notifyDataSetChanged()
                    progressBar.visibility = View.GONE
                    rvHistoryCafes.visibility = View.VISIBLE
                }
            }
            .addOnFailureListener { exception ->
                progressBar.visibility = View.GONE
                tvEmpty.visibility = View.VISIBLE
                tvEmpty.text = "Gagal memuat data: ${exception.message}"
            }
    }
}
