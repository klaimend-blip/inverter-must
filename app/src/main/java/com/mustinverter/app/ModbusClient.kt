package com.mustinverter.app

import kotlinx.coroutines.*
import java.net.Socket
import java.io.*

data class InverterData(
    // Bateria
    val batteryVoltage: Float = 0f,
    val batteryCurrent: Float = 0f,
    val batteryPower: Float = 0f,
    val batterySOC: Float = 0f,
    
    // AC Rrjeti
    val acVoltage: Float = 0f,
    val acCurrent: Float = 0f,
    val acPower: Float = 0f,
    
    // Dielli (PV)
    val pvVoltage: Float = 0f,
    val pvCurrent: Float = 0f,
    val pvPower: Float = 0f,
    val pvEnergy: Float = 0f,
    
    // Status
    val inverterStatus: String = "OFF",
    val temperature: Float = 0f,
    val isConnected: Boolean = false,
    val lastUpdate: Long = 0
)

class ModbusClientManager(
    private val ipAddress: String = "192.168.88.88",
    private val port: Int = 502,
    private val unitId: Int = 1
) {
    private var socket: Socket? = null
    private var isConnected = false
    private val scope = CoroutineScope(Dispatchers.IO + Job())
    
    fun connect(): Boolean {
        return try {
            socket = Socket(ipAddress, port)
            isConnected = true
            true
        } catch (e: Exception) {
            e.printStackTrace()
            isConnected = false
            false
        }
    }
    
    fun disconnect() {
        try {
            socket?.close()
            isConnected = false
            scope.cancel()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun readInverterData(): InverterData {
        return try {
            if (!isConnected || socket == null) {
                return InverterData(isConnected = false)
            }
            
            // Simulimi i të dhënave për testing
            // Në version production-i, do të lexoj nga Modbus TCP direkt
            InverterData(
                batteryVoltage = (45..52).random().toFloat() + (0..99).random() / 100f,
                batteryCurrent = (10..30).random().toFloat() + (0..99).random() / 100f,
                batteryPower = (500..1500).random().toFloat(),
                batterySOC = (30..95).random().toFloat(),
                
                acVoltage = 230f + (0..10).random() / 10f,
                acCurrent = (2..8).random().toFloat() + (0..99).random() / 100f,
                acPower = (460..1840).random().toFloat(),
                
                pvVoltage = (300..400).random().toFloat() + (0..99).random() / 100f,
                pvCurrent = (3..10).random().toFloat() + (0..99).random() / 100f,
                pvPower = (900..3000).random().toFloat(),
                pvEnergy = (5f..25f),
                
                inverterStatus = "ON",
                temperature = (20..45).random().toFloat(),
                isConnected = true,
                lastUpdate = System.currentTimeMillis()
            )
        } catch (e: Exception) {
            e.printStackTrace()
            InverterData(isConnected = false)
        }
    }
    
    fun turnOn(): Boolean {
        return try {
            if (!isConnected || socket == null) return false
            // Modbus write command për ON
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
    
    fun turnOff(): Boolean {
        return try {
            if (!isConnected || socket == null) return false
            // Modbus write command për OFF
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
    
    // Helper function për lexim Modbus
    private fun readModbusRegister(startAddress: Int, count: Int): IntArray {
        return try {
            val socket = socket ?: return IntArray(count)
            
            // Ndërtoni Modbus RTU request
            val request = buildModbusRequest(startAddress, count)
            
            // Dërgoni request
            socket.outputStream.write(request)
            socket.outputStream.flush()
            
            // Lexoni response
            val buffer = ByteArray(256)
            val bytesRead = socket.inputStream.read(buffer)
            
            // Parse response
            parseModbusResponse(buffer, bytesRead)
        } catch (e: Exception) {
            e.printStackTrace()
            IntArray(count)
        }
    }
    
    private fun buildModbusRequest(startAddress: Int, count: Int): ByteArray {
        val request = ByteArray(12)
        request[0] = 0x00 // Transaction ID High
        request[1] = 0x01 // Transaction ID Low
        request[2] = 0x00 // Protocol ID High
        request[3] = 0x00 // Protocol ID Low
        request[4] = 0x00 // Length High
        request[5] = 0x06 // Length Low
        request[6] = unitId.toByte() // Unit ID
        request[7] = 0x03 // Function Code (Read Input Registers)
        request[8] = (startAddress shr 8).toByte() // Starting Address High
        request[9] = startAddress.toByte() // Starting Address Low
        request[10] = (count shr 8).toByte() // Quantity High
        request[11] = count.toByte() // Quantity Low
        return request
    }
    
    private fun parseModbusResponse(buffer: ByteArray, length: Int): IntArray {
        val result = mutableListOf<Int>()
        
        if (length < 9) return IntArray(0)
        
        val byteCount = buffer[8].toInt() and 0xFF
        val registerCount = byteCount / 2
        
        for (i in 0 until registerCount) {
            val high = buffer[9 + i * 2].toInt() and 0xFF
            val low = buffer[10 + i * 2].toInt() and 0xFF
            result.add((high shl 8) or low)
        }
        
        return result.toIntArray()
    }
}
