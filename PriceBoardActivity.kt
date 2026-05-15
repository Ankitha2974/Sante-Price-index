package com.microfinance.santepriceindex

import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.microfinance.santepriceindex.adapters.PriceBoardAdapter
import com.microfinance.santepriceindex.databinding.ActivityPriceBoardBinding
import com.microfinance.santepriceindex.viewmodel.PriceViewModel

class PriceBoardActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityPriceBoardBinding
    private lateinit var viewModel: PriceViewModel
    private lateinit var adapter: PriceBoardAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPriceBoardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Make fullscreen
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN
            or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        )
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        
        viewModel = ViewModelProvider(this)[PriceViewModel::class.java]
        
        setupRecyclerView()
        observeViewModel()
        
        binding.btnClose.setOnClickListener {
            finish()
        }
    }
    
    private fun setupRecyclerView() {
        adapter = PriceBoardAdapter()
        binding.recyclerViewPriceBoard.apply {
            layoutManager = LinearLayoutManager(this@PriceBoardActivity)
            adapter = this@PriceBoardActivity.adapter
        }
    }
    
    private fun observeViewModel() {
        viewModel.products.observe(this) { products ->
            adapter.submitList(products)
        }
        
        viewModel.vendorSettings.observe(this) { settings ->
            binding.tvShopName.text = settings.vendorName
            adapter.setDefaultSettings(settings)
        }
    }
}
