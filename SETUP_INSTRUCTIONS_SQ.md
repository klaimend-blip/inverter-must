# 📱 Udhëzim i Plotë për Setup të Aplikacionit MUST Inverter

## ✅ Stapi 1: Përgatitje

### Shkarkoni e instaloni:
1. **Android Studio** - https://developer.android.com/studio
2. **Java Development Kit (JDK 11)** - Përfsirët në Android Studio
3. **Git** (Opsionale) - Për klonimin e projektit

### Sistemi Operativ:
- Windows, Mac, ose Linux

---

## 📂 Stapi 2: Marrja e Kodit

### Opsioni A: GitHub Download (më i lehtë)
1. Shkarkoni ZIP nga GitHub
2. Extract në folder (p.sh. `C:\Users\YourName\Documents\must-inverter-app`)

### Opsioni B: Clone me Git
```bash
git clone https://github.com/yourusername/must-inverter-app.git
cd must-inverter-app
```

---

## 🏗️ Stapi 3: Hapat në Android Studio

### 1. Hapja e Projektit
- Hapni Android Studio
- Klikoni: `File` → `Open`
- Zgjedhni folder-in `must-inverter-app`
- Prisni për "Gradle sync" të përfundojë (1-3 minuta)

### 2. Konfigurimi
Nëse IP-ja e DTU-të nuk është `192.168.88.88`:
- Hapni: `must-inverter-app/app/src/main/java/com/mustinverter/app/MainActivity.kt`
- Gjeni rreshtin:
  ```kotlin
  modbusManager = ModbusClientManager(
      ipAddress = "192.168.88.88",  // ← NDRYSHO KËTU
      port = 502,
      unitId = 1
  )
  ```
- Ndryshoni IP-në në atë të juaj

### 3. Ndërtimi (Build)
#### Metoda A: Debug APK (më i shpejtë)
```
Build → Build Bundle(s) / APK(s) → Build APK(s)
```

#### Metoda B: Release APK (më optimizuar)
```
Build → Build Bundle(s) / APK(s) → Build Bundle(s)
```

### 4. Gjetja e APK-t
APK-ja gjendet në:
```
must-inverter-app/app/build/outputs/apk/debug/app-debug.apk
```

---

## 📲 Stapi 4: Instalimi në Telefon

### Metoda A: Përmes USB (Direktë)

1. **Lidhni telefonin me USB kabel:**
   - Hapni USB Debugging në telefon:
     - Settings → Developer Options → USB Debugging ✓

2. **Në Android Studio:**
   - Click butonin: `Run` ▶️
   - Zgjedhni telefonin tuaj
   - Aplikacioni do të instalohej automatikisht

### Metoda B: Përmes APK File

1. **Kopjoni APK-në në telefon:**
   - Desktop → Drag & Drop në folder të telefonit
   - Ose: `adb push app-debug.apk /sdcard/`

2. **Instaloni në telefon:**
   - Hapni File Manager
   - Zgjedhni `app-debug.apk`
   - Instaloni → Lejo permisione

### Metoda C: Email/Cloud
1. Dërgoni APK-në përmes email ose Google Drive
2. Shkarkoni në telefon
3. Hapni dhe instaloni

---

## 🔌 Stapi 5: Konfigurimi i WiFi

### Para instalimit të aplikacionit:

1. **Lidhni MUST DTU-në me WiFi:**
   - Hapni panelin e MUST-it
   - Hyni në: System Info → Wireless Access Point
   - SSID: `MUST-XXXX` (ose ai juaj)
   - Password: `12345678` (default)

2. **Në telefonin tuaj:**
   - Settings → WiFi
   - Zgjedhni `MUST-XXXX` ose rrjetin tuaj
   - Lidhuni (password: `12345678`)

3. **Kontrolloni IP-në:**
   - Hapni aplikacionin e MUST-it (official)
   - Shikoni IP address (zakonisht 192.168.88.88)

---

## ▶️ Stapi 6: Nisja e Aplikacionit

### Hapat:
1. Hapni aplikacionin "MUST Inverter Control"
2. Prisni për lidhjen (zakonisht 1-2 sekonda)
3. Nëse mund të shihni 🟢 *I lidhur* - Bravo! ✅

### Nëse shikoni 🔴 *Nuk lidhur*:
- Kontrolloni WiFi lidhjen
- Kontrolloni IP-në
- Ristartuoni MUST DTU-në
- Ristartuoni aplikacionin

---

## 🎮 Përdorimi i Aplikacionit

### Dashboard:
```
┌─────────────────────────┐
│  MUST Inverter 10kW     │
│  🟢 I lidhur            │
├─────────────────────────┤
│      STATUS: ON         │
├─────────────────────────┤
│  🔋 BATERIA             │
│  Tension: 48.50 V       │
│  Rrymë: 25.30 A         │
│  Fuqi: 1,225 W          │
│  SOC: 85%  ▓▓▓▓░░       │
├─────────────────────────┤
│  ⚡ RRJETI AC           │
│  Tension: 230 V         │
│  Rrymë: 5.20 A          │
│  Fuqi: 1,196 W          │
├─────────────────────────┤
│  ☀️ PANELET DIELLORE    │
│  Tension: 350 V         │
│  Rrymë: 6.50 A          │
│  Fuqi: 2,275 W          │
│  Energji: 12.45 kWh     │
├─────────────────────────┤
│  🎛️ KONTROL             │
│  [NDIZ]  [FIK]          │
│  [RIFRESKO]             │
└─────────────────────────┘
```

### Butonit:
- **NDIZ**: Ndezni inverteren
- **FIK**: Fikni inverteren
- **RIFRESKO**: Përditësoni të dhënat menjëherë

---

## 🐛 Zgjidhja e Problemeve

| Problem | Zgjidhje |
|---------|----------|
| 🔴 Nuk lidhur | Kontrolloni WiFi, IP, ristartuoni DTU-në |
| Të dhënat nuk përditësohen | Kontrolloni internetin, shtyp RIFRESKO |
| APK nuk instalohet | Lejoni Unknown Sources në telefon |
| Aplikacioni shpejt mbyllet | Kontrolloni Android version (minimum 7.0) |
| WiFi nuk lidhet | Kontrolloni password (default: 12345678) |

---

## 📞 Kontakt & Support

- 📧 Email: your-email@example.com
- 📱 Telegram: @yourgroup
- 💬 WhatsApp: Link

---

## ✨ Tips & Tricks

1. **Auto-Refresh**: Aplikacioni përditësohet automatikisht çdo 2 sekonda
2. **Përdorimi Minimal i Baterisë**: Mbyllni WiFi kur nuk keni nevojë
3. **Siguria**: Ndryshoni password të DTU-të në: `System Info → Wireless`
4. **Backup**: Ruani APK-në në safe place

---

**Gata! Aplikacioni juaj duhet të funksionojë tani. Shënjim nëse keni probleme!** ✅

**Version**: 1.0
**Krijesa**: 2024
**Zhuvilluar për**: MUST PV1900 + WFBLE PlugProA-25
