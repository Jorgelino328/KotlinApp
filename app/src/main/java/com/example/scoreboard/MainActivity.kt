package com.example.scoreboard

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private var pontuacaoTimeA: Int = 0
    private var pontuacaoTimeB: Int = 0
    private var faltasA: Int = 0
    private var faltasB: Int = 0

    private lateinit var pTimeA: TextView
    private lateinit var pTimeB: TextView
    private lateinit var fTimeA: TextView
    private lateinit var fTimeB: TextView
    private lateinit var nameTimeA: EditText
    private lateinit var nameTimeB: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        pTimeA = findViewById(R.id.placarTimeA)
        pTimeB = findViewById(R.id.placarTimeB)
        fTimeA = findViewById(R.id.faltasTimeA)
        fTimeB = findViewById(R.id.faltasTimeB)
        nameTimeA = findViewById(R.id.editTimeA)
        nameTimeB = findViewById(R.id.editTimeB)

        // Botões Time A
        findViewById<Button>(R.id.tresPontosA).setOnClickListener { adicionarPontos(3, "A") }
        findViewById<Button>(R.id.doisPontosA).setOnClickListener { adicionarPontos(2, "A") }
        findViewById<Button>(R.id.tiroLivreA).setOnClickListener { adicionarPontos(1, "A") }

        // Botões Time B
        findViewById<Button>(R.id.tresPontosB).setOnClickListener { adicionarPontos(3, "B") }
        findViewById<Button>(R.id.doisPontosB).setOnClickListener { adicionarPontos(2, "B") }
        findViewById<Button>(R.id.tiroLivreB).setOnClickListener { adicionarPontos(1, "B") }

        // Faltas
        findViewById<Button>(R.id.btnFaltaA).setOnClickListener {
            faltasA++
            fTimeA.text = "FALTAS: $faltasA"
        }
        findViewById<Button>(R.id.btnFaltaB).setOnClickListener {
            faltasB++
            fTimeB.text = "FALTAS: $faltasB"
        }

        val btnSair: View = findViewById(R.id.btnSair)
        btnSair.setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.reiniciarPartida).setOnClickListener { reiniciarPartida() }
    }

    private fun adicionarPontos(pontos: Int, time: String) {
        if (time == "A") {
            pontuacaoTimeA += pontos
            pTimeA.text = pontuacaoTimeA.toString()
            checkWinner(pontuacaoTimeA, nameTimeA.text.toString().ifEmpty { "TIME A" })
        } else {
            pontuacaoTimeB += pontos
            pTimeB.text = pontuacaoTimeB.toString()
            checkWinner(pontuacaoTimeB, nameTimeB.text.toString().ifEmpty { "TIME B" })
        }
    }

    private fun checkWinner(score: Int, teamName: String) {
        if (score >= 21) {
            val labelA = nameTimeA.text.toString().ifEmpty { "TIME A" }
            val labelB = nameTimeB.text.toString().ifEmpty { "TIME B" }

            val resumo = "$labelA ($pontuacaoTimeA) x ($pontuacaoTimeB) $labelB"
            HistoryManager.saveMatch(this, resumo)

            // Criando Alerta Visual
            val builder = android.app.AlertDialog.Builder(this)
            builder.setTitle("FIM DE JOGO!")
            builder.setMessage("VITORIA: $teamName\n\nPlacar Final:\n$resumo")
            builder.setCancelable(false) // Força o usuário a clicar no botão
            builder.setPositiveButton("NOVA PARTIDA") { _, _ ->
                reiniciarPartida()
            }
            builder.setNegativeButton("SAIR") { _, _ ->
                finish()
            }

            val alert = builder.create()
            alert.show()

            alert.getButton(android.app.AlertDialog.BUTTON_POSITIVE).setTextColor(android.graphics.Color.parseColor("#FF8C00"))
            alert.getButton(android.app.AlertDialog.BUTTON_NEGATIVE).setTextColor(android.graphics.Color.RED)
        }
    }

    private fun reiniciarPartida() {
        pontuacaoTimeA = 0; pontuacaoTimeB = 0; faltasA = 0; faltasB = 0
        pTimeA.text = "0"; pTimeB.text = "0"
        fTimeA.text = "FALTAS: 0"; fTimeB.text = "FALTAS: 0"
        Toast.makeText(this, "Placar reiniciado", Toast.LENGTH_SHORT).show()
    }
}