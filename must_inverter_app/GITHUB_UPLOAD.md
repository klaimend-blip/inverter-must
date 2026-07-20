# 🚀 GitHub Upload & APK Build Guide

Udhëzim i plotë për t'u ngarkuar kodin në GitHub dhe të ndërtuar APK automatikisht.

---

## 📋 Hapat e Shpejtë (5 minuta)

### 1️⃣ Krijoni GitHub Account (nëse nuk keni)
- Hyni në https://github.com
- Klikoni "Sign up"
- Plotësoni të dhënat
- Verifikoni email-in

### 2️⃣ Krijoni Repository
- Hyni në https://github.com/new
- **Repository name**: `must-inverter-app`
- **Description**: `MUST PV1900 10kW Inverter Control App`
- Klikoni **"Create repository"**

### 3️⃣ Ngarko Kodin (Ka 2 mënyra)

#### Mënyra A: GitHub Desktop (Më e lehtë - Rekomanduar)

1. **Shkarkoni GitHub Desktop**: https://desktop.github.com
2. **Hapet aplikacioni → Sign in** me GitHub account
3. **File → Clone Repository**
4. Zgjedhni `your-username/must-inverter-app`
5. Klikoni **Clone**
6. Kopjoni të gjithë fajlat e kodit në folder-in e klonuar
7. GitHub Desktop do të shikojë ndryshimet automatikisht
8. Klikoni **Commit to main**
9. Shkruani message: `Initial commit - MUST Inverter App`
10. Klikoni **Push origin**

#### Mënyra B: Git Command Line

```bash
# 1. Klononi repository-n
git clone https://github.com/YOUR-USERNAME/must-inverter-app.git
cd must-inverter-app

# 2. Kopjoni të gjithë fajlat e kodit këtu

# 3. Shtoni fajlat
git add .

# 4. Commitoni
git commit -m "Initial commit - MUST Inverter App"

# 5. Ngarko (Push)
git push origin main
```

### 4️⃣ Aktivizoni GitHub Actions
- Hyni në repository-n tuaj në GitHub
- Klikoni **"Actions"** tab
- Klikoni **"I understand my workflows, go ahead and enable them"**
- Klikoni **"Build"** workflow
- Klikoni **"Enable workflow"**

### 5️⃣ Ndërtoni APK
- Hyni në **Actions** tab
- Klikoni **"Build APK"** workflow
- Klikoni **"Run workflow"** → **"Run workflow"** 
- Prisni ~ 5-10 minuta për build
- Kur të përfundojë (✅ green), klikoni på workflow
- Shikoni **"Artifacts"** section
- Shkarkoni `app-debug.apk`

---

## 📥 Shkarkimi i APK-t

1. Hyni në GitHub repository tuaj
2. Klikoni **Actions** tab
3. Klikoni workflow-in më të fundit (top i listës)
4. Scroll down → Klikoni **"Artifacts"**
5. Klikoni `app-debug` → Download

```
app-debug/
└── app-debug.apk  ← Ky është APK-ja juaj!
```

---

## 📱 Instalimi i APK-t në Telefon

### Metoda 1: WiFi Transfer
1. Ngarko APK-n në cloud (Google Drive, OneDrive)
2. Hap në telefon
3. Klikoni për të instaluar
4. Lejo permisione

### Metoda 2: USB Cable
1. Lidhni telefonin me USB
2. Aktivizoni USB Debugging:
   - Settings → Developer Options → USB Debugging ✓
3. Hapni terminal/cmd në kompjuter
4. Ekzekutoni:
   ```bash
   adb install app-debug.apk
   ```

### Metoda 3: File Transfer
1. Kopjoni APK-n në telefon (via Bluetooth/WiFi)
2. Hapni File Manager në telefon
3. Zgjedhni `app-debug.apk`
4. Klikoni **Install**

---

## 🔄 Për ta Përditësuar Aplikacionin

Nëse bëni ndryshime në kod:

1. Kopjoni fajlat e ndryshuara në folder lokal
2. GitHub Desktop/Git → Commit → Push
3. Actions do të ndërtojë APK automatikisht
4. Shkarkoni APK-n e re
5. Instaloni në telefon (do të zëvendësoj versionin e vjetër)

---

## ⚙️ Nëse keni probleme

### "Actions" tab nuk shfaqet
- Sigurohuni se repository është **public** (jo private)
- Settings → Change visibility → Public

### Build failed (🔴 red)
- Hyni në workflow log
- Shikoni error message
- Kontrolloni nëse të gjithë fajlat janë ngarku saktë

### APK nuk shkarkohet
- Sigurohuni se build përfundoi me sukses (✅ green)
- Refresh page (F5)
- Sprovoni me browser tjetër

---

## 🎯 Struktura GitHub

Repository-ja duhet të jetë kështu:

```
must-inverter-app/
├── .github/
│   └── workflows/
│       └── build.yml          ← GitHub Actions config
├── app/
│   ├── build.gradle.kts
│   ├── src/
│   │   └── main/
│   │       ├── java/com/mustinverter/app/
│   │       │   ├── MainActivity.kt
│   │       │   └── ModbusClient.kt
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml
│   │       │   └── values/
│   │       │       ├── strings.xml
│   │       │       ├── colors.xml
│   │       │       └── themes.xml
│   │       └── AndroidManifest.xml
│   └── proguard-rules.pro
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── gradlew
├── gradlew.bat
├── build.gradle.kts (root level)
├── settings.gradle.kts
├── README.md
└── SETUP_INSTRUCTIONS_SQ.md
```

---

## 💡 Tips

1. **Make it Public**: Repository duhet të jetë public para se GitHub Actions të funksionojë
2. **Branch**: Sigurohuni se ngarko në `main` ose `master` branch
3. **Workflow Status**: Klikoni në workflow badge (🟢/🔴) për të parë log detalle
4. **API Limits**: GitHub Actions ka limit free ~2000 minuta/muaj (gati e pamundur të arrish)

---

## 🎉 Done!

Pasi të ngarko dhe aktivizo:
- Çdo push në GitHub do ndërtojë APK automatikisht
- Mund ta presin për build pa bërë asgjë
- Mund ta shkarko APK direkt në 5 minuta

**Urime! Aplikacioni juaj MUST Inverter Control është gati për publikim!** 🚀

---

**Nëse keni pyetje, kontaktoni support!**
