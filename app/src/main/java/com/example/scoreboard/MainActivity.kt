package com.example.scoreboard

import android.app.AlertDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var pontuacaoA = 0
    private var pontuacaoB = 0
    private var faltasA = 0
    private var faltasB = 0
    private var jogoAtivo = true

    private lateinit var pA: TextView
    private lateinit var pB: TextView
    private lateinit var bFaltaA: Button
    private lateinit var bFaltaB: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        pA = findViewById(R.id.placarTimeA)
        pB = findViewById(R.id.placarTimeB)
        bFaltaA = findViewById(R.id.btnFaltaA)
        bFaltaB = findViewById(R.id.btnFaltaB)

        findViewById<Button>(R.id.tresPontosA).setOnClickListener { adicionar(3, "A") }
        findViewById<Button>(R.id.doisPontosA).setOnClickListener { adicionar(2, "A") }
        findViewById<Button>(R.id.tiroLivreA).setOnClickListener { adicionar(1, "A") }

        findViewById<Button>(R.id.tresPontosB).setOnClickListener { adicionar(3, "B") }
        findViewById<Button>(R.id.doisPontosB).setOnClickListener { adicionar(2, "B") }
        findViewById<Button>(R.id.tiroLivreB).setOnClickListener { adicionar(1, "B") }

        bFaltaA.setOnClickListener { if(jogoAtivo) { faltasA++; bFaltaA.text = "FALTAS: $faltasA" } }
        bFaltaB.setOnClickListener { if(jogoAtivo) { faltasB++; bFaltaB.text = "FALTAS: $faltasB" } }

        val botaoSairPlacar = findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.btnSair)
        botaoSairPlacar.setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.reiniciarPartida).setOnClickListener { reiniciar() }
    }

    private fun adicionar(pts: Int, time: String) {
        if (!jogoAtivo) return
        if (time == "A") {
            pontuacaoA += pts
            pA.text = pontuacaoA.toString()
            if (pontuacaoA >= 21) finalizar("TIME A")
        } else {
            pontuacaoB += pts
            pB.text = pontuacaoB.toString()
            if (pontuacaoB >= 21) finalizar("TIME B")
        }
    }

    private fun finalizar(vencedor: String) {
        jogoAtivo = false
        val resumo = "Fim de Jogo: $vencedor venceu!"
        HistoryManager.saveMatch(this, resumo)

        AlertDialog.Builder(this)
            .setTitle("Vencedor!")
            .setMessage(resumo)
            .setPositiveButton("OK") { _, _ -> reiniciar() }
            .show()
    }

    private fun reiniciar() {
        pontuacaoA = 0; pontuacaoB = 0; faltasA = 0; faltasB = 0
        pA.text = "0"; pB.text = "0"
        bFaltaA.text = "FALTAS: 0"; bFaltaB.text = "FALTAS: 0"
        jogoAtivo = true
    }
}