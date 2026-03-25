package com.example.scoreboard

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private var pontuacaoTimeA: Int = 0
    private var pontuacaoTimeB: Int = 0

    private lateinit var pTimeA: TextView
    private lateinit var pTimeB: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        pTimeA = findViewById(R.id.placarTimeA)
        pTimeB = findViewById(R.id.placarTimeB)

        val bTresA: Button = findViewById(R.id.tresPontosA)
        val bDoisA: Button = findViewById(R.id.doisPontosA)
        val bLivreA: Button = findViewById(R.id.tiroLivreA)

        bTresA.setOnClickListener { adicionarPontos(3, "A") }
        bDoisA.setOnClickListener { adicionarPontos(2, "A") }
        bLivreA.setOnClickListener { adicionarPontos(1, "A") }

        val bTresB: Button = findViewById(R.id.tresPontosB)
        val bDoisB: Button = findViewById(R.id.doisPontosB)
        val bLivreB: Button = findViewById(R.id.tiroLivreB)

        bTresB.setOnClickListener { adicionarPontos(3, "B") }
        bDoisB.setOnClickListener { adicionarPontos(2, "B") }
        bLivreB.setOnClickListener { adicionarPontos(1, "B") }

        val bReiniciar: Button = findViewById(R.id.reiniciarPartida)
        bReiniciar.setOnClickListener { reiniciarPartida() }
    }

    fun adicionarPontos(pontos: Int, time: String) {
        if (time == "A") {
            pontuacaoTimeA += pontos
            pTimeA.text = pontuacaoTimeA.toString()
        } else {
            pontuacaoTimeB += pontos
            pTimeB.text = pontuacaoTimeB.toString()
        }
    }

    fun reiniciarPartida() {
        pontuacaoTimeA = 0
        pontuacaoTimeB = 0
        pTimeA.text = "0"
        pTimeB.text = "0"
        Toast.makeText(this, "Placar reiniciado", Toast.LENGTH_SHORT).show()
    }
}