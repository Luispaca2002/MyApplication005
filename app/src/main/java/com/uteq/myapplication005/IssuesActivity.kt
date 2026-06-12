package com.uteq.myapplication005

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException

class IssuesActivity : AppCompatActivity() {

    private val listaIssues = mutableListOf<Issues>()
    private lateinit var adapter: IssuesAdapter
    private lateinit var rvIssues: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_volumes)

        val journalId = intent.getStringExtra("JOURNAL_ID") ?: ""

        rvIssues = findViewById(R.id.rvVolumes)
        rvIssues.layoutManager = LinearLayoutManager(this)
        adapter = IssuesAdapter(listaIssues) { issue ->
            val intent = Intent(this, PubsActivity::class.java)
            intent.putExtra("ISSUE_ID", issue.issue_id)
            startActivity(intent)
        }
        rvIssues.adapter = adapter

        obtenerIssues(journalId)
    }

    private fun obtenerIssues(journalId: String) {
        val url = "https://revistas.uteq.edu.ec/ws/issues.php?j_id=$journalId"
        val queue = Volley.newRequestQueue(this)
        val request = JsonArrayRequest(
            Request.Method.GET, url, null,
            { response ->
                try {
                    listaIssues.clear()
                    for (i in 0 until response.length()) {
                        val jsonObject = response.getJSONObject(i)
                        val issue = Issues(
                            issue_id = jsonObject.optString("issue_id", ""),
                            volume = jsonObject.optString("volume", ""),
                            number = jsonObject.optString("number", ""),
                            year = jsonObject.optString("year", ""),
                            date_published = jsonObject.optString("date_published", ""),
                            title = jsonObject.optString("title", ""),
                            doi = jsonObject.optString("doi", ""),
                            cover = jsonObject.optString("cover", "")
                        )
                        listaIssues.add(issue)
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