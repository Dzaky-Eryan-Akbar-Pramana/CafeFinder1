package com.projek.cafefinder

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {

    private lateinit var tvEmail: TextView
    private lateinit var btnLogout: ImageButton
    private lateinit var cvCariKafe: CardView
    private lateinit var cvKafeFavorit: CardView
    private lateinit var cvRiwayatKunjungan: CardView
    private lateinit var cvLihatLokasi: CardView
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        auth = FirebaseAuth.getInstance()

        tvEmail = findViewById(R.id.tvEmail)
        btnLogout = findViewById(R.id.btnLogout)
        cvCariKafe = findViewById(R.id.cvCariKafe)
        cvKafeFavorit = findViewById(R.id.cvKafeFavorit)
        cvRiwayatKunjungan = findViewById(R.id.cvRiwayatKunjungan)
        cvLihatLokasi = findViewById(R.id.cvLihatLokasi)

        val email = intent.getStringExtra("EXTRA_EMAIL") ?: auth.currentUser?.email ?: "User"
        tvEmail.text = email

        btnLogout.setOnClickListener {
            auth.signOut()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        cvCariKafe.setOnClickListener {
            val intent = Intent(this, MapsActivity::class.java)
            intent.putExtra("QUERY", "cafe di yogyakarta")
            startActivity(intent)
        }

        cvKafeFavorit.setOnClickListener {
            startActivity(Intent(this, FavoriteActivity::class.java))
        }

        cvRiwayatKunjungan.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        cvLihatLokasi.setOnClickListener {
            startActivity(Intent(this, MapsActivity::class.java))
        }
    }
}
