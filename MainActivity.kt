package com.microfinance.santepriceindex

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.microfinance.santepriceindex.databinding.ActivityMainBinding
import com.microfinance.santepriceindex.ui.PriceWatchFragment
import com.microfinance.santepriceindex.ui.ProfitCalculatorFragment
import com.microfinance.santepriceindex.ui.TrendsFragment

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupBottomNavigation()
        
        // Load default fragment
        if (savedInstanceState == null) {
            loadFragment(PriceWatchFragment())
        }
        
        // Price Board button
        binding.fabPriceBoard.setOnClickListener {
            startActivity(Intent(this, PriceBoardActivity::class.java))
        }
    }
    
    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_price_watch -> {
                    loadFragment(PriceWatchFragment())
                    true
                }
                R.id.nav_calculator -> {
                    loadFragment(ProfitCalculatorFragment())
                    true
                }
                R.id.nav_trends -> {
                    loadFragment(TrendsFragment())
                    true
                }
                else -> false
            }
        }
    }
    
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
