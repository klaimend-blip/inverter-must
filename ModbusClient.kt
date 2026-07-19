package com.mustinverter.app

import com.serotonin.modbus4j.ModbusFactory
import com.serotonin.modbus4j.ip.IpParameters
import kotlinx.coroutines.*
import kotlin.math.roundToInt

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
    private var modbusClient: com.serotonin.modbus4j.ModbusClient? = null
    private val scope = CoroutineScope(Dispatchers.IO + Job())
    
    fun connect(): Boolean {
        return try {
            val params = IpParameters().apply {
                setHost(ipAddress)
                setPort(port)
            }
            modbusClient = ModbusFactory.createTcpClient(params, true)
            modbusClient?.connect()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
    
    fun disconnect() {
        try {
            modbusClient?.disconnect()
            scope.cancel()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun readInverterData(): InverterData {
        return try {
            val client = modbusClient ?: return InverterData()
            
            // Lexo të dhënat nga Modbus registers
            // MUST PV1900 Modbus Map (address referenca)
            
            // Battery Info (Starting at register 100)
            val batteryRegs = client.sendMessage(
                com.serotonin.modbus4j.msg.ReadInputRegistersRequest(
                    unitId, 100, 10
                )
            ) as com.serotonin.modbus4j.msg.ReadInputRegistersResponse
            
            // AC Grid Info (Starting at register 150)
            val acRegs = client.sendMessage(
                com.serotonin.modbus4j.msg.ReadInputRegistersRequest(
                    unitId, 150, 10
                )
            ) as com.serotonin.modbus4j.msg.ReadInputRegistersResponse
            
            // PV Info (Starting at register 190)
            val pvRegs = client.sendMessage(
                com.serotonin.modbus4j.msg.ReadInputRegistersRequest(
                    unitId, 190, 10
                )
            ) as com.serotonin.modbus4j.msg.ReadInputRegistersResponse
            
            // Status (Starting at register 0)
            val statusRegs = client.sendMessage(
                com.serotonin.modbus4j.msg.ReadInputRegistersRequest(
                    unitId, 0, 20
                )
            ) as com.serotonin.modbus4j.msg.ReadInputRegistersResponse
            
            InverterData(
                // Battery Data
                batteryVoltage = getFloat16(batteryRegs, 0) / 100f,
                batteryCurrent = getFloat16(batteryRegs, 2) / 10f,
                batteryPower = getFloat16(batteryRegs, 4).toFloat(),
                batterySOC = getUInt16(batteryRegs, 6).toFloat(),
                
                // AC Data
                acVoltage = getFloat16(acRegs, 0) / 10f,
                acCurrent = getFloat16(acRegs, 2) / 10f,
                acPower = getFloat16(acRegs, 4).toFloat(),
                
                // PV Data
                pvVoltage = getFloat16(pvRegs, 0) / 10f,
                pvCurrent = getFloat16(pvRegs, 2) / 10f,
                pvPower = getFloat16(pvRegs, 4).toFloat(),
                pvEnergy = getFloat16(pvRegs, 6).toFloat(),
                
                // Status
                inverterStatus = if (getUInt16(statusRegs, 0) == 1) "ON" else "OFF",
                temperature = getFloat16(statusRegs, 1).toFloat() / 10f,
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
            val request = com.serotonin.modbus4j.msg.WriteRegistersRequest(
                unitId, 200, 1, intArrayOf(1)
            )
            modbusClient?.sendMessage(request)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
    
    fun turnOff(): Boolean {
        return try {
            val request = com.serotonin.modbus4j.msg.WriteRegistersRequest(
                unitId, 200, 1, intArrayOf(0)
            )
            modbusClient?.sendMessage(request)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
    
    // Helper functions
    private fun getUInt16(response: com.serotonin.modbus4j.msg.ReadInputRegistersResponse, index: Int): Int {
        return response.getRegisterValue(index)
    }
    
    private fun getFloat16(response: com.serotonin.modbus4j.msg.ReadInputRegistersResponse, index: Int): Int {
        val high = response.getRegisterValue(index)
        val low = response.getRegisterValue(index + 1)
        return (high shl 16) or low
    }
}
