# ⚡ 3 HAPA - APK GTA NË 15 MINUTA

## 🎯 Objektivi
Marrja e APK-t gati për instalim në telefon **pa bërë pothuajse asgjë**.

---

## HAPI 1️⃣ - Krijoni GitHub Account (2 min)

1. Hyni në **https://github.com**
2. Klikoni **Sign up**
3. Plotësoni email + password + username
4. Verifikoni email-in

---

## HAPI 2️⃣ - Ngarko Kodin (5 min)

### Metoda A: GitHub Web (Më e lehtë)

1. Hyni në https://github.com/new
2. Emri i repo: **`must-inverter-app`**
3. Klikoni **"Create repository"**
4. Klikoni **"uploading an existing file"**
5. Drag & drop TË GJITHË FAJLAT e kodit këtu
6. Klikoni **"Commit changes"**

### Metoda B: GitHub Desktop

1. Shkarkoni: https://desktop.github.com
2. Sign in me GitHub
3. File → Clone → `username/must-inverter-app`
4. Kopjoni fajlat e kodit në folder
5. Commit → Push

---

## HAPI 3️⃣ - Build APK Automatikisht (5 min)

1. Hyni në repository-n tuaj në GitHub
2. Klikoni **"Actions"** (tab në top)
3. Klikoni **"I understand... go ahead and enable them"**
4. Klikoni **"Build"** workflow në list
5. Klikoni **"Run workflow"** → **"Run workflow"**
6. ⏳ Prisni 5-10 minuta për build
7. Kur përfundoi (✅ green check), klikoni workflow
8. Scroll down → Shikoni **"Artifacts"**
9. Klikoni **`app-debug`** → **"Download"**

```
✅ GATA! APK-ja juaj është në Downloads folder!
```

---

## 📱 Instalimi në Telefon (1 min)

### Metoda 1: WiFi (Më e shpejtë)
1. Ngarko APK-n në Google Drive
2. Hap në telefon
3. Klikoni për të instaluar
4. Lejo permisione

### Metoda 2: USB
```bash
# Connect phone + Enable USB Debugging
adb install Downloads/app-debug.apk
```

### Metoda 3: Email
1. Email APK-n vetes
2. Hap në telefon
3. Download → Install

---

## 🎉 Përfunduar!

Aplikacioni MUST Inverter Control është instaluar në telefonin tuaj!

---

## 🔄 Përditësimi Në të Ardhmen

Nëse bëni ndryshime në kod:
1. Ngarko fajlat e ndryshuara në GitHub
2. Actions do të ndërtojë APK automatikisht
3. Shkarkoni APK-n e re
4. Instaloni në telefon

---

## ❓ Probleme?

| Problem | Zgjidhje |
|---------|----------|
| "Actions" tab nuk shfaqet | Sigurohuni se repo është **public** |
| Build failed (🔴) | Kontrolloni se të gjithë fajlat janë uploaded |
| APK nuk shkarkohet | Refresh page (F5) dhe prish cache |
| Instalimi dështoi | Settings → Allow install from unknown sources |

---

**Kohë totale: ~15 minuta** ⏱️

**Gëzuar!** 🎊
