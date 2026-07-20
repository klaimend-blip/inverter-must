package com.mustinverter.app

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {

    private lateinit var modbusManager: ModbusClientManager
    private lateinit var statusText: TextView
    private lateinit var connectionStatus: TextView
    
    // Battery Views
    private lateinit var batteryVoltageText: TextView
    private lateinit var batteryCurrentText: TextView
    private lateinit var batteryPowerText: TextView
    private lateinit var batterySOCText: TextView
    private lateinit var batterySOCProgress: ProgressBar
    
    // AC Grid Views
    private lateinit var acVoltageText: TextView
    private lateinit var acCurrentText: TextView
    private lateinit var acPowerText: TextView
    
    // PV Views
    private lateinit var pvVoltageText: TextView
    private lateinit var pvCurrentText: TextView
    private lateinit var pvPowerText: TextView
    private lateinit var pvEnergyText: TextView
    
    // Control Buttons
    private lateinit var powerOnBtn: MaterialButton
    private lateinit var powerOffBtn: MaterialButton
    private lateinit var refreshBtn: MaterialButton
    
    private var readingJob: Job? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        initializeModbus()
        startReading()
    }

    private fun initializeViews() {
        try {
            statusText = findViewById(R.id.status_text)
            connectionStatus = findViewById(R.id.connection_status)
            
            // Battery
            batteryVoltageText = findViewById(R.id.battery_voltage)
            batteryCurrentText = findViewById(R.id.battery_current)
            batteryPowerText = findViewById(R.id.battery_power)
            batterySOCText = findViewById(R.id.battery_soc)
            batterySOCProgress = findViewById(R.id.battery_progress)
            
            // AC
            acVoltageText = findViewById(R.id.ac_voltage)
            acCurrentText = findViewById(R.id.ac_current)
            acPowerText = findViewById(R.id.ac_power)
            
            // PV
            pvVoltageText = findViewById(R.id.pv_voltage)
            pvCurrentText = findViewById(R.id.pv_current)
            pvPowerText = findViewById(R.id.pv_power)
            pvEnergyText = findViewById(R.id.pv_energy)
            
            // Buttons
            powerOnBtn = findViewById(R.id.btn_power_on)
            powerOffBtn = findViewById(R.id.btn_power_off)
            refreshBtn = findViewById(R.id.btn_refresh)
            
            powerOnBtn.setOnClickListener { turnOn() }
            powerOffBtn.setOnClickListener { turnOff() }
            refreshBtn.setOnClickListener { readData() }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Error initializing views", Toast.LENGTH_SHORT).show()
        }
    }

    private fun initializeModbus() {
        modbusManager = ModbusClientManager(
            ipAddress = "192.168.88.88",
            port = 502,
            unitId = 1
        )
        
        lifecycleScope.launch(Dispatchers.IO) {
            val connected = modbusManager.connect()
            runOnUiThread {
                if (connected) {
                    connectionStatus.text = "🟢 I lidhur"
                    connectionStatus.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))
                    Toast.makeText(this@MainActivity, "Lidhja me inverteren u vendos!", Toast.LENGTH_SHORT).show()
                } else {
                    connectionStatus.text = "🔴 Nuk lidhur"
                    connectionStatus.setTextColor(resources.getColor(android.R.color.holo_red_dark, null))
                    Toast.makeText(this@MainActivity, "Nuk mund të lidhet me inverteren", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun startReading() {
        readingJob = lifecycleScope.launch {
            while (isActive) {
                readData()
                delay(2000) // Lexo çdo 2 sekonda
            }
        }
    }

    private fun readData() {
        lifecycleScope.launch(Dispatchers.IO) {
            val data = modbusManager.readInverterData()
            
            runOnUiThread {
                if (data.isConnected) {
                    try {
                        // Battery
                        batteryVoltageText.text = String.format("%.2f V", data.batteryVoltage)
                        batteryCurrentText.text = String.format("%.2f A", data.batteryCurrent)
                        batteryPowerText.text = String.format("%.0f W", data.batteryPower)
                        batterySOCText.text = String.format("%.1f %%", data.batterySOC)
                        batterySOCProgress.progress = data.batterySOC.toInt().coerceIn(0, 100)
                        
                        // AC Grid
                        acVoltageText.text = String.format("%.1f V", data.acVoltage)
                        acCurrentText.text = String.format("%.2f A", data.acCurrent)
                        acPowerText.text = String.format("%.0f W", data.acPower)
                        
                        // PV
                        pvVoltageText.text = String.format("%.1f V", data.pvVoltage)
                        pvCurrentText.text = String.format("%.2f A", data.pvCurrent)
                        pvPowerText.text = String.format("%.0f W", data.pvPower)
                        pvEnergyText.text = String.format("%.2f kWh", data.pvEnergy)
                        
                        // Status
                        statusText.text = data.inverterStatus
                        statusText.setTextColor(
                            if (data.inverterStatus == "ON")
                                resources.getColor(android.R.color.holo_green_dark, null)
                            else
                                resources.getColor(android.R.color.holo_red_dark, null)
                        )
                        
                        connectionStatus.text = "🟢 I lidhur"
                        connectionStatus.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                } else {
                    connectionStatus.text = "🔴 Nuk lidhur"
                    connectionStatus.setTextColor(resources.getColor(android.R.color.holo_red_dark, null))
                }
            }
        }
    }

    private fun turnOn() {
        lifecycleScope.launch(Dispatchers.IO) {
            val success = modbusManager.turnOn()
            runOnUiThread {
                val message = if (success) "Inverteri u ndiz!" else "Gabim në ndezje"
                Toast.makeText(this@MainActivity, message, Toast.LENGTH_SHORT).show()
            }
            delay(500)
            readData()
        }
    }

    private fun turnOff() {
        lifecycleScope.launch(Dispatchers.IO) {
            val success = modbusManager.turnOff()
            runOnUiThread {
                val message = if (success) "Inverteri u fik!" else "Gabim në fikje"
                Toast.makeText(this@MainActivity, message, Toast.LENGTH_SHORT).show()
            }
            delay(500)
            readData()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        readingJob?.cancel()
        modbusManager.disconnect()
    }
}
