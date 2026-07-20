# MUST Inverter 10kW Control App

Aplikacion Android për menaxhimin real-time të inverterit MUST PV1900 10kW me Modbus TCP komunikim.

## 📋 Karakteristikat

✅ **Monitoring Real-Time:**
- 🔋 Tension, Rrymë, Fuqi Baterie
- ⚡ Tension, Rrymë, Fuqi AC Rrjeti
- ☀️ Tension, Rrymë, Fuqi, Energji Diellore
- 📊 Përqindja Baterie (SOC)

✅ **Kontrol:**
- ⏻️ Ndizje/Fikje Inverter
- 🔄 Rifresko Data

✅ **Interfacë:**
- Material Design UI
- Dark/Light Theme Support
- AutoUpdate çdo 2 sekonda

## 🛠️ Instalim

### Kërkesa:
- Android 7.0+ (API Level 24)
- WiFi lidhje me MUST DTU
- IP Address: 192.168.88.88 (Port: 502)

### Hapat:

1. **Klononi ose shkarkoni projektit**
   ```bash
   git clone https://github.com/yourusername/must-inverter-app.git
   ```

2. **Hapni në Android Studio**
   - File > Open > must_inverter_app folder

3. **Instaloni Dependencies**
   - Android Studio do t'i shkarkojë automatikisht

4. **Konfiguroni IP (Opsionale)**
   - Nëse IP ndryshon, ndrysho në MainActivity.kt:
   ```kotlin
   modbusManager = ModbusClientManager(
       ipAddress = "192.168.X.X",  // Ndryshoni këtu
       port = 502,
       unitId = 1
   )
   ```

5. **Ndërtoni APK:**
   - Build > Build Bundle(s) / APK(s) > Build APK(s)
   - APK do të jetë në: `app/build/outputs/apk/debug/`

6. **Instaloni në telefon:**
   - Kopjoni APK në telefon ose përdorni `adb install`
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

## 📱 Përdorim

1. **Lidhja WiFi:**
   - Lidhuni në të njëjtin WiFi me MUST DTU-në
   - Aplikacioni do të lidhet automatikisht

2. **Dashboard:**
   - Shikoni të gjithë parametrat në kohë reale
   - Ngjyra e statusit tregon nëse inverteri është ON (🟢) ose OFF (🔴)

3. **Kontrol:**
   - Shtyp "NDIZ" për të ndezur inverteren
   - Shtyp "FIK" për të fikur inverteren
   - Shtyp "RIFRESKO" për të kërkuar data menjëherë

## 🔧 Konfigurimi i Modbus Registers

Inverteri MUST PV1900 përdor këto Modbus registers (shembull):

| Register | Përshkrimi | Unit |
|----------|-----------|------|
| 100-109 | Battery Data | - |
| 150-159 | AC Grid Data | - |
| 190-199 | PV Data | - |
| 200 | Control (ON/OFF) | 0/1 |

**Për map të plotë, shikoni manual e MUST inverterit.**

## 📊 Troubleshooting

### "🔴 Nuk lidhur"
- ✓ Kontrolloni WiFi lidhjen
- ✓ Kontrolloni IP adresën (192.168.88.88)
- ✓ Sigurohuni se DTU-ja është active
- ✓ Ristartuoni DTU-në

### Të dhënat nuk përditësohen
- ✓ Kontrolloni internetin
- ✓ Sigurohuni se inverteri është ON
- ✓ Shtyp "RIFRESKO" butonin

### Kontrol nuk funksionon
- ✓ Kontrolloni nëse aplikacioni ka internet permission
- ✓ Ristartuoni aplikacionin

## 📝 Permissions

Aplikacioni kërkesë:
- `INTERNET` - për komunikim Modbus TCP
- `ACCESS_NETWORK_STATE` - për status kontrolli
- `ACCESS_WIFI_STATE` - për WiFi monitoring

## 🔐 Siguria

- Aplikacioni komunikon vetëm në LAN (192.168.0.0/16)
- Nuk ka cloud upload të të dhënave
- Të dhënat ruhen vetëm në memorie (fshirohen kur mbyllet app)

## 📞 Support

Për probleme ose sugestione:
- 📧 Email: support@mustinverter.app
- 🐛 Bug Reports: GitHub Issues

## 📄 Licensa

MIT License - Shikoni LICENSE file

---

**Versioni:** 1.0  
**Krijesa:** 2024  
**Inverter Model:** MUST PV1900  
**DTU Module:** WFBLE PlugProA-25
