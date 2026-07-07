package com.safiks.tuykalem
import android.os.Bundle
import android.widget.SearchView
import android.widget.ListView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private val ulkeListesi = arrayOf(
        "Turkey 🇹🇷 (TDK)", "United Kingdom 🇬🇧 (Oxford)", 
        "United States 🇺🇸 (Merriam-Webster)", "Germany 🇩🇪 (Duden)", 
        "France 🇫🇷 (Académie Française)", "Spain 🇸🇪 (RAE)"
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dilAyarla("en")
        setContentView(R.layout.activity_main)
        val aramaCubugu = findViewById<SearchView>(R.id.ulkeAramaCubugu)
        val listeGorunumu = findViewById<ListView>(R.id.ulkeListesi)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, ulkeListesi)
        listeGorunumu.adapter = adapter
        aramaCubugu.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean { return false }
            override fun onQueryTextChange(newText: String?): Boolean {
                adapter.filter.filter(newText)
                return true
            }
        })
        listeGorunumu.setOnItemClickListener { _, _, position, _ ->
            val secilen = adapter.getItem(position).toString()
            if (secilen.contains("Turkey")) {
                dilAyarla("tr")
                recreate()
            }
        }
    }
    private fun dilAyarla(dilKodu: String) {
        val locale = Locale(dilKodu)
        Locale.setDefault(locale)
        val config = resources.configuration
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
    }
}
