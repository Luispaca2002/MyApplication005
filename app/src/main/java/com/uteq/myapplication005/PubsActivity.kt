package com.uteq.myapplication005

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException

class PubsActivity : AppCompatActivity() {

    private val listaPubs = mutableListOf<Pubs>()
    private lateinit var adapter: PubsAdapter
    private lateinit var rvPubs: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_articles)

        val issueId = intent.getStringExtra("ISSUE_ID") ?: ""

        rvPubs = findViewById(R.id.rvArticles)
        rvPubs.layoutManager = LinearLayoutManager(this)
        adapter = PubsAdapter(listaPubs) { pub ->
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(pub.doi))
            startActivity(browserIntent)
        }
        rvPubs.adapter = adapter

        obtenerPubs(issueId)
    }

    private fun obtenerPubs(issueId: String) {
        val url = "https://revistas.uteq.edu.ec/ws/pubs.php?i_id=$issueId"
        val queue = Volley.newRequestQueue(this)
        val request = JsonArrayRequest(
            Request.Method.GET, url, null,
            { response ->
                try {
                    listaPubs.clear()
                    for (i in 0 until response.length()) {
                        val jsonObject = response.getJSONObject(i)
                        val pub = Pubs(
                            section = jsonObject.optString("section", ""),
                            title = jsonObject.optString("title", "Sin título"),
                            doi = jsonObject.optString("doi", ""),
                            abstract = jsonObject.optString("abstract", "Sin resumen")
                        )
                        listaPubs.add(pub)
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