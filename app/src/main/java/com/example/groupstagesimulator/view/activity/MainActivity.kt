package com.example.groupstagesimulator.view.activity

import android.os.Bundle
import android.widget.Button
import android.widget.TableLayout
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.RecyclerView
import com.example.groupstagesimulator.R
import com.example.groupstagesimulator.model.GroupViewModel
import com.example.groupstagesimulator.model.GroupViewModelFactory
import kotlinx.coroutines.launch
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.groupstagesimulator.simulation.CustomDividerItemDecoration
import com.example.groupstagesimulator.simulation.MatchesCarouselAdapter
import com.example.groupstagesimulator.simulation.StandingsAdapter

class MainActivity : AppCompatActivity() {
    private val viewModel: GroupViewModel by viewModels {
        GroupViewModelFactory()
    }
    private lateinit var resimulateButton: Button
    private lateinit var standingsTable: TableLayout
    private lateinit var standingsRecyclerView: RecyclerView
    private lateinit var matchesCarouselRecyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.hide(WindowInsetsCompat.Type.statusBars())
        windowInsetsController.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initializeViews()
        observeUiState()

        val customDivider = CustomDividerItemDecoration(this, R.drawable.shape_divider_line)
        standingsRecyclerView.addItemDecoration(customDivider)

        resimulateButton.setOnClickListener {
            viewModel.runSimulation()
        }
    }

    private fun initializeViews() {
        resimulateButton = findViewById(R.id.btn_resimulate)
        standingsTable = findViewById(R.id.table_layout_standings)
        matchesCarouselRecyclerView = findViewById(R.id.rv_matches_carousel)
        standingsRecyclerView = findViewById(R.id.rv_standings)
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { uiState ->
                    if (!uiState.isLoading) {
                        matchesCarouselRecyclerView.adapter = MatchesCarouselAdapter(uiState.matches)
                        standingsRecyclerView.adapter = StandingsAdapter(uiState.table)
                    }
                }
            }
        }
    }
}