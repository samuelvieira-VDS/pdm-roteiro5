package com.example.aula_6

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ContatoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contato)

        val btnTelefone = findViewById<Button>(R.id.btnTelefone)
        val btnEmail = findViewById<Button>(R.id.btnEmail)
        val btnLinkedin = findViewById<Button>(R.id.btnLinkedin)
        val btnPartilhar = findViewById<Button>(R.id.btnPartilhar)


        btnTelefone.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:+5511999999999")
            }
            startActivity(intent)
        }


        btnEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:seuemail@exemplo.com")
                putExtra(Intent.EXTRA_SUBJECT, "Contato via App Cartão de Visitas")
            }
            startActivity(intent)
        }


        btnLinkedin.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("https://www.linkedin.com/in/seuperfil")
            }
            startActivity(intent)
        }


        btnPartilhar.setOnClickListener {
            val textoPartilha = """
                Contato: Seu Nome
                Profissão: Desenvolvedor Android
                Telefone: (11) 99999-9999
                E-mail: seuemail@exemplo.com
            """.trimIndent()

            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, textoPartilha)
            }

            startActivity(Intent.createChooser(intent, "Partilhar contato usando..."))
        }
    }
}