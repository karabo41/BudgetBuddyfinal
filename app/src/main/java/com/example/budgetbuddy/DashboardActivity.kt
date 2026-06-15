package com.example.budgetbuddy

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val chart = findViewById<PieChart>(R.id.pieChart)
        val entries = listOf(
            PieEntry(500f, "Food"),
            PieEntry(300f, "Transport")
        )
        val dataSet = PieDataSet(entries, "Expenses")
        chart.data = PieData(dataSet)
        chart.invalidate()
    }
}
