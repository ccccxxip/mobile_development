package com.example.cryptowatch

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()
    private lateinit var historyAdapter: HistoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spinnerCrypto = findViewById<Spinner>(R.id.spinnerCrypto)
        val spinnerFiat = findViewById<Spinner>(R.id.spinnerFiat)
        val cbTimer = findViewById<CheckBox>(R.id.cbTimer)
        val etInterval = findViewById<EditText>(R.id.etInterval)
        val btnFetch = findViewById<Button>(R.id.btnFetch)
        val tvCurrentQuote = findViewById<TextView>(R.id.tvCurrentQuote)
        val rvHistory = findViewById<RecyclerView>(R.id.rvHistory)

        val cryptoAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.crypto_list,
            android.R.layout.simple_spinner_item
        )
        cryptoAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCrypto.adapter = cryptoAdapter

        val fiatAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.fiat_list,
            android.R.layout.simple_spinner_item
        )
        fiatAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFiat.adapter = fiatAdapter

        historyAdapter = HistoryAdapter()
        rvHistory.layoutManager = LinearLayoutManager(this)
        rvHistory.adapter = historyAdapter

        viewModel.currentQuote.observe(this) { quote ->
            if (quote != null) {
                tvCurrentQuote.text = "1 " + quote.crypto + " = " + quote.price + " " + quote.fiat
            }
        }

        viewModel.historyList.observe(this) { list ->
            historyAdapter.submitList(list)
        }

        fun getSelectedCrypto(): String = spinnerCrypto.selectedItem?.toString() ?: "BTC"
        fun getSelectedFiat(): String = spinnerFiat.selectedItem?.toString() ?: "USD"

        btnFetch.setOnClickListener {
            viewModel.updateQuote(getSelectedCrypto(), getSelectedFiat())
        }

        cbTimer.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                val interval = etInterval.text.toString().toLongOrNull() ?: 5L
                viewModel.startTimer(getSelectedCrypto(), getSelectedFiat(), interval)
            } else {
                viewModel.stopTimer()
            }
        }

        val itemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (cbTimer.isChecked) {
                    val interval = etInterval.text.toString().toLongOrNull() ?: 5L
                    viewModel.startTimer(getSelectedCrypto(), getSelectedFiat(), interval)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerCrypto.onItemSelectedListener = itemSelectedListener
        spinnerFiat.onItemSelectedListener = itemSelectedListener

        viewModel.updateQuote(getSelectedCrypto(), getSelectedFiat())
    }
}
