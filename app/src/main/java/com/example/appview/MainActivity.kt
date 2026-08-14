package com.example.appview

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val bt: Button = findViewById(R.id.button)
        val edtNome: EditText = findViewById(R.id.editTextText)
        val edtSenha: EditText = findViewById(R.id.editTextTextPassword)
        val resp: TextView = findViewById(R.id.textView4)
        val img: ImageView = findViewById(R.id.imageView)

        img.visibility = View.INVISIBLE

        val usuarioCorreto = "Hugo"
        val senhaCorreta = "teste123"

        bt.setOnClickListener {
            val nomeDigitado = edtNome.text.toString().trim()
            val senhaDigitada = edtSenha.text.toString()


            img.visibility = View.VISIBLE

            if (nomeDigitado == usuarioCorreto && senhaDigitada == senhaCorreta) {
                resp.text = "Olá, $nomeDigitado. Bem vindo!"
                resp.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))
                img.setImageResource(R.drawable.foto)
            }
            else {
                resp.text = "Usuário ou senha incorretos!"
                resp.setTextColor(resources.getColor(android.R.color.holo_red_dark, null))
                img.setImageResource(R.drawable.erro)
            }
        }
    }
}
