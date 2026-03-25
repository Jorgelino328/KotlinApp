package com.example.scoreboard

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.*
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private var pontuacaoA = 0
    private var pontuacaoB = 0
    private var faltasA = 0
    private var faltasB = 0
    private var jogoAtivo = true

    private lateinit var pA: TextView
    private lateinit var pB: TextView
    private lateinit var fA: TextView
    private lateinit var fB: TextView
    private lateinit var editA: EditText
    private lateinit var editB: EditText
    private lateinit var tvWinnerA: TextView
    private lateinit var tvWinnerB: TextView
    private lateinit var layoutA: LinearLayout
    private lateinit var layoutB: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        pA = findViewById(R.id.placarTimeA)
        pB = findViewById(R.id.placarTimeB)

        fA = findViewById(R.id.faltasTimeA)
        fB = findViewById(R.id.faltasTimeB)
        val btnAddFaltaA: View = findViewById(R.id.btnFaltaA)
        val btnAddFaltaB: View = findViewById(R.id.btnFaltaB)

        editA = findViewById(R.id.editTimeA)
        editB = findViewById(R.id.editTimeB)
        tvWinnerA = findViewById(R.id.tvWinnerA)
        tvWinnerB = findViewById(R.id.tvWinnerB)
        layoutA = findViewById(R.id.layoutTimeA)
        layoutB = findViewById(R.id.layoutTimeB)

        findViewById<Button>(R.id.tresPontosA).setOnClickListener { adicionar(3, "A") }
        findViewById<Button>(R.id.doisPontosA).setOnClickListener { adicionar(2, "A") }
        findViewById<Button>(R.id.tiroLivreA).setOnClickListener { adicionar(1, "A") }
        findViewById<Button>(R.id.tresPontosB).setOnClickListener { adicionar(3, "B") }
        findViewById<Button>(R.id.doisPontosB).setOnClickListener { adicionar(2, "B") }
        findViewById<Button>(R.id.tiroLivreB).setOnClickListener { adicionar(1, "B") }

        btnAddFaltaA.setOnClickListener { if (jogoAtivo) { faltasA++; fA.text = "FALTAS: $faltasA" } }
        btnAddFaltaB.setOnClickListener { if (jogoAtivo) { faltasB++; fB.text = "FALTAS: $faltasB" } }

        findViewById<Button>(R.id.reiniciarPartida).setOnClickListener { reiniciar() }
        findViewById<FloatingActionButton>(R.id.btnSair).setOnClickListener { finish() }
    }

    private fun adicionar(pts: Int, time: String) {
        if (!jogoAtivo) return
        if (time == "A") {
            pontuacaoA += pts
            pA.text = pontuacaoA.toString()
            if (pontuacaoA >= 21) finalizar("A")
        } else {
            pontuacaoB += pts
            pB.text = pontuacaoB.toString()
            if (pontuacaoB >= 21) finalizar("B")
        }
    }

    private fun finalizar(lado: String) {
        jogoAtivo = false
        val nomeA = editA.text.toString().ifEmpty { "CASA" }
        val nomeB = editB.text.toString().ifEmpty { "VISITANTE" }
        HistoryManager.saveMatch(this, "$nomeA ($pontuacaoA) x ($pontuacaoB) $nomeB")

        if (lado == "A") {
            tvWinnerA.visibility = View.VISIBLE
            layoutA.setBackgroundColor(Color.parseColor("#FFD700")) // Destaque Dourado
        } else {
            tvWinnerB.visibility = View.VISIBLE
            layoutB.setBackgroundColor(Color.parseColor("#FFD700")) // Destaque Dourado
        }
    }

    private fun reiniciar() {
        pontuacaoA = 0; pontuacaoB = 0; faltasA = 0; faltasB = 0
        pA.text = "0"; pB.text = "0"
        fA.text = "FALTAS: 0"; fB.text = "FALTAS: 0"
        tvWinnerA.visibility = View.GONE
        tvWinnerB.visibility = View.GONE
        layoutA.setBackgroundColor(Color.parseColor("#FF8C00"))
        layoutB.setBackgroundColor(Color.parseColor("#121212"))
        jogoAtivo = true
    }
}