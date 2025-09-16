package com.example.myfinalassignment

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myfinalassignment.model.DashboardResponse
import com.example.myfinalassignment.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DashboardActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: EntityAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        recyclerView = findViewById(R.id.recyclerViewDashboard)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // ✅ get keypass from LoginActivity (it will be "Bearer fitness")
        val keypass = intent.getStringExtra("keypass") ?: ""

        if (keypass.isNotEmpty()) {
            fetchDashboardData(keypass)
        } else {
            Toast.makeText(this, "No keypass provided", Toast.LENGTH_SHORT).show()
        }
    }

    private fun fetchDashboardData(keypass: String) {
        RetrofitClient.apiService.getDashboard(keypass)
            .enqueue(object : Callback<List<DashboardResponse>> {
                override fun onResponse(
                    call: Call<List<DashboardResponse>>,
                    response: Response<List<DashboardResponse>>
                ) {
                    if (response.isSuccessful) {
                        val list = response.body() ?: emptyList()
                        adapter = EntityAdapter(list) { item ->
                            // ✅ on item click → go to DetailsActivity
                            val intent = Intent(this@DashboardActivity, DetailsActivity::class.java)
                            intent.putExtra("exerciseName", item.exerciseName)
                            intent.putExtra("muscleGroup", item.muscleGroup)
                            intent.putExtra("equipment", item.equipment)
                            intent.putExtra("difficulty", item.difficulty)
                            intent.putExtra("caloriesBurnedPerHour", item.caloriesBurnedPerHour)
                            intent.putExtra("description", item.description)
                            startActivity(intent)
                        }
                        recyclerView.adapter = adapter
                    } else {
                        Toast.makeText(this@DashboardActivity, "Failed to load dashboard", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<List<DashboardResponse>>, t: Throwable) {
                    Toast.makeText(this@DashboardActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}
