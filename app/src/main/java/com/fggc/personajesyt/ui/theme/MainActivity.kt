package com.fggc.personajesyt.ui.theme

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.rickmortyretrofit.ui.adapter.CharacterAdapter
import com.example.rickmortyretrofit.vm.MainViewModel
import com.fggc.personajesyt.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val vm: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvCharacters.layoutManager = LinearLayoutManager(this)

        observeViewModel()

        binding.swipe.setOnRefreshListener {
            vm.loadCharacters(1)
        }
    }

    private fun observeViewModel() {
        vm.characters.observe(this) { list ->
            binding.swipe.isRefreshing = false
            binding.tvError.visibility = if (list.isNullOrEmpty()) View.VISIBLE else View.GONE
            binding.tvError.text = if (list.isNullOrEmpty()) "No characters found" else ""
            binding.rvCharacters.adapter = CharacterAdapter(list)
        }

        vm.error.observe(this) { err ->
            binding.swipe.isRefreshing = false
            if (!err.isNullOrEmpty()) {
                binding.tvError.visibility = View.VISIBLE
                binding.tvError.text = err
            } else {
                binding.tvError.visibility = View.GONE
            }
        }
    }
}
