package com.example.scoreboard

import android.app.AlertDialog
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.*

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val listView = findViewById<ListView>(R.id.listHistory)
        val btnClear = findViewById<Button>(R.id.btnClearHistory)
        val btnSair: View = findViewById(R.id.btnSairHistory)

        atualizarLista()

        listView.setOnItemLongClickListener { _, _, position, _ ->
            val itemSelecionado = listView.adapter.getItem(position) as String

            AlertDialog.Builder(this)
                .setTitle("Excluir Partida")
                .setMessage("Deseja remover este registro do histórico?")
                .setPositiveButton("Sim") { _, _ ->
                    HistoryManager.deleteMatch(this, itemSelecionado)
                    atualizarLista() // Atualiza a tela
                    Toast.makeText(this, "Partida removida", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Cancelar", null)
                .show()

            true
        }

        btnClear.setOnClickListener {
            HistoryManager.clearHistory(this)
            atualizarLista()
            Toast.makeText(this, "Histórico limpo", Toast.LENGTH_SHORT).show()
        }

        btnSair.setOnClickListener {
            finish()
        }
    }

    private fun atualizarLista() {
        val listView = findViewById<ListView>(R.id.listHistory)
        val historyData = HistoryManager.getHistory(this)

        val adapter = object : ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, historyData) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = super.getView(position, convertView, parent)
                val text = view.findViewById<TextView>(android.R.id.text1)
                text.setTextColor(Color.parseColor("#FF8C00"))
                text.textSize = 18f
                return view
            }
        }
        listView.adapter = adapter
    }

}