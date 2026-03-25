package com.example.scoreboard

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private var pontuacaoTimeA: Int = 0
    private var pontuacaoTimeB: Int = 0
    private var faltasA: Int = 0
    private var faltasB: Int = 0

    private lateinit var pTimeA: TextView
    private lateinit var pTimeB: TextView
    private lateinit var textFaltasA: TextView
    private lateinit var textFaltasB: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        pTimeA = findViewById(R.id.placarTimeA)
        pTimeB = findViewById(R.id.placarTimeB)
        textFaltasA = findViewById(R.id.faltasTimeA)
        textFaltasB = findViewById(R.id.faltasTimeB)

        findViewById<Button>(R.id.tresPontosA).setOnClickListener { adicionarPontos(3, "A") }
        findViewById<Button>(R.id.doisPontosA).setOnClickListener { adicionarPontos(2, "A") }
        findViewById<Button>(R.id.tiroLivreA).setOnClickListener { adicionarPontos(1, "A") }
        findViewById<Button>(R.id.tresPontosB).setOnClickListener { adicionarPontos(3, "B") }
        findViewById<Button>(R.id.doisPontosB).setOnClickListener { adicionarPontos(2, "B") }
        findViewById<Button>(R.id.tiroLivreB).setOnClickListener { adicionarPontos(1, "B") }

        findViewById<Button>(R.id.btnFaltaA).setOnClickListener {
            faltasA++
            textFaltasA.text = "Faltas: $faltasA"
        }
        findViewById<Button>(R.id.btnFaltaB).setOnClickListener {
            faltasB++
            textFaltasB.text = "Faltas: $faltasB"
        }

        findViewById<Button>(R.id.reiniciarPartida).setOnClickListener { reiniciarPartida() }
    }

    fun adicionarPontos(pontos: Int, time: String) {
        if (time == "A") {
            pontuacaoTimeA += pontos
            pTimeA.text = pontuacaoTimeA.toString()
            checkWinner(pontuacaoTimeA, "Time A")
        } else {
            pontuacaoTimeB += pontos
            pTimeB.text = pontuacaoTimeB.toString()
            checkWinner(pontuacaoTimeB, "Time B")
        }
    }

    private fun checkWinner(score: Int, teamName: String) {
        if (score >= 21) {
            Toast.makeText(this, "Vitória do $teamName!", Toast.LENGTH_LONG).show()
            reiniciarPartida()
        }
    }

    fun reiniciarPartida() {
        pontuacaoTimeA = 0; pontuacaoTimeB = 0; faltasA = 0; faltasB = 0
        pTimeA.text = "0"; pTimeB.text = "0"
        textFaltasA.text = "Faltas: 0"; textFaltasB.text = "Faltas: 0"
        Toast.makeText(this, "Placar Zerado", Toast.LENGTH_SHORT).show()
    }
}