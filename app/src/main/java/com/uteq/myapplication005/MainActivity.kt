package com.uteq.myapplication005

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException

class MainActivity : AppCompatActivity() {

    private val listaJournals = mutableListOf<Journals>()
    private lateinit var adapter: JournalsAdapter
    private lateinit var rvJournals: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        rvJournals = findViewById(R.id.rvRevistas)
        rvJournals.layoutManager = LinearLayoutManager(this)
        adapter = JournalsAdapter(listaJournals) { journal ->
            val intent = Intent(this, IssuesActivity::class.java)
            intent.putExtra("JOURNAL_ID", journal.journal_id)
            startActivity(intent)
        }
        rvJournals.adapter = adapter

        obtenerJournals()
    }

    private fun obtenerJournals() {
        val url = "https://revistas.uteq.edu.ec/ws/journals.php"
        val queue = Volley.newRequestQueue(this)
        val request = JsonArrayRequest(
            Request.Method.GET, url, null,
            { response ->
                try {
                    listaJournals.clear()
                    for (i in 0 until response.length()) {
                        val jsonObject = response.getJSONObject(i)
                        val journal = Journals(
                            journal_id = jsonObject.optString("journal_id", ""),
                            name = jsonObject.optString("name", "Sin nombre"),
                            description = jsonObject.optString("description", "Sin descripción"),
                            portadas = jsonObject.optString("portadas", "")
                        )
                        listaJournals.add(journal)
                    }
                    adapter.notifyDataSetChanged()
                } catch (e: JSONException) {
                    Log.e("ErrorApp", "Error JSON: ${e.message}")
                }
            },
            { error ->
                Log.e("ErrorApp", "Error Volley: ${error.message}")
            }
        )
        queue.add(request)
    }
}