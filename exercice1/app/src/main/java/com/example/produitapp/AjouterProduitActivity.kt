package com.example.produitapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AjouterProduitActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ajouter_produit)

        val tvBienvenue = findViewById<TextView>(R.id.tvBienvenue)
        val etTitre = findViewById<EditText>(R.id.etTitre)
        val etPrix = findViewById<EditText>(R.id.etPrix)
        val btnCancel = findViewById<Button>(R.id.btnCancel)
        val btnCreate = findViewById<Button>(R.id.btnCreate)

        val username = intent.getStringExtra("username")
        tvBienvenue.text = "Bienvenue " + username

        btnCreate.setOnClickListener {
            val titre = etTitre.text.toString()
            val prix = etPrix.text.toString().toDouble()
            val produit = Produit(titre, prix, android.R.drawable.ic_menu_gallery)
            Toast.makeText(this, "Produit : " + produit.titre + " " + produit.prix, Toast.LENGTH_SHORT).show()
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }
}
