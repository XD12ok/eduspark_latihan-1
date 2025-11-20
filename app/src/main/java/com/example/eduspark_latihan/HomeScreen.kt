package com.example.eduspark_latihan

import android.content.Intent
import android.os.Bundle
import android.util.Log.e
import android.view.animation.Interpolator
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.eduspark_latihan.Adapter.GameAdapter
import com.example.eduspark_latihan.HttpHandler.Http
import com.example.eduspark_latihan.Model.Games
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONArray
import java.net.URL
import kotlin.jvm.java

class HomeScreen : AppCompatActivity() {
    private lateinit var rvGames: RecyclerView
    private val games = mutableListOf<Games>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        rvGames = findViewById(R.id.RvGames)

        setupRv()
        loadGames()
    }

    private fun setupRv() {
        val gameAdapter = GameAdapter(games) { game ->
            Intent(this, GameScreen::class.java).also {
                it.putExtra("GAME_ID", game.ID)
                startActivity(it)
            }
        }
        rvGames.apply {
            adapter = gameAdapter
            layoutManager = LinearLayoutManager(this@HomeScreen)
            setHasFixedSize(true)
        }
    }

    fun getGames(endpoint: String): List<Games> {
        val games = mutableListOf<Games>()
        try {
            val response = Http.getRequest(endpoint)
            if (response.isNotEmpty()) {
                val jsonArray = JSONArray(response)
                parseGamesFromJson(games, jsonArray)
            } else {
                return emptyList()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return games
    }

    private fun parseGamesFromJson(games: MutableList<Games>, jsonArray: JSONArray) {
        for (i in 0 until jsonArray.length()) {
            try {
                val jsonObject = jsonArray.getJSONObject(i)
                games.add(
                    Games(
                        ID = jsonObject.getInt("id"),
                        Name = jsonObject.getString("name"),
                        CategoryId = jsonObject.getString("category"),
                        TotalPlayers = jsonObject.getInt("totalPlayer")
                    )
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun loadGames() {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = getGames("games")
                if (response.isNotEmpty()) {
                    lifecycleScope.launch(Dispatchers.Main) {
                        games.clear()
                        games.addAll(response)
                        rvGames.adapter?.notifyDataSetChanged()
                    }
                }
            } catch (e: Exception) {
                lifecycleScope.launch(Dispatchers.Main) {
                    e.printStackTrace()
                }
            }
        }
    }
}