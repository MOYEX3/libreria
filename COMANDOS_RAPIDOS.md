# ⚡ COMANDOS RÁPIDOS - Gestión de Recursos Escolar

## 🚀 Ejecución Rápida

### Opción 1: Android Studio (RECOMENDADO)

**Pasos Rápidos**:
1. Abre Android Studio
2. File → Open → Selecciona la carpeta del proyecto
3. Presiona `Shift+F10` para ejecutar
4. Selecciona un emulador o dispositivo

**Atajo de Teclado**:
```
Ctrl+F9  → Compilar
Shift+F10 → Ejecutar
Ctrl+B  → Build Project
```

---

## 🖥️ Ejecución desde Terminal

### Windows (PowerShell)

```powershell
# Navegar al proyecto
cd C:\Users\Erick\AndroidStudioProjects\libreria00

# Compilar
.\gradlew.bat assembleDebug

# Instalar en dispositivo/emulador
.\gradlew.bat installDebug

# Ejecutar
adb shell am start -n com.example.libreria0_0/.MainActivity

# Todo en uno (compilar + instalar + ejecutar)
.\gradlew.bat installDebug && adb shell am start -n com.example.libreria0_0/.MainActivity
```

### Linux/Mac

```bash
cd ~/AndroidStudioProjects/libreria00

# Compilar
./gradlew assembleDebug

# Instalar
./gradlew installDebug

# Ejecutar
adb shell am start -n com.example.libreria0_0/.MainActivity

# Todo en uno
./gradlew installDebug && adb shell am start -n com.example.libreria0_0/.MainActivity
```

---

## 🔨 Comandos de Compilación

```bash
# Compilar solo (sin instalar)
.\gradlew.bat assembleDebug

# Compilar versión release
.\gradlew.bat assembleRelease

# Limpiar caché de compilación
.\gradlew.bat clean

# Rebuild completo
.\gradlew.bat clean assembleDebug

# Ver todas las tareas disponibles
.\gradlew.bat tasks

# Compilar sin ejecutar tests
.\gradlew.bat assembleDebug -x test
```

---

## 📱 Comandos ADB (Dispositivo/Emulador)

```bash
# Listar dispositivos conectados
adb devices

# Instalar APK
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Desinstalar app
adb uninstall com.example.libreria0_0

# Reiniciar dispositivo
adb reboot

# Abrir logcat (ver logs)
adb logcat

# Borrar datos de la app
adb shell pm clear com.example.libreria0_0

# Acceder a shell del dispositivo
adb shell

# Ver directorio de datos
adb shell ls /data/data/com.example.libreria0_0/

# Extraer archivo de BD
adb pull /data/data/com.example.libreria0_0/databases/libreria.db ./
```

---

## 🐛 Troubleshooting Rápido

### Problema: Build failed

```bash
# Solución 1: Limpiar y reconstruir
.\gradlew.bat clean build

# Solución 2: Actualizar gradle
.\gradlew.bat wrapper --gradle-version latest

# Solución 3: Invalidar caché en Android Studio
File → Invalidate Caches → Invalidate and Restart
```

### Problema: App no inicia

```bash
# Ver logs detallados
adb logcat | findstr "com.example.libreria0_0"

# Reiniciar ADB
adb kill-server
adb start-server

# Reinstalar
.\gradlew.bat installDebug --verbose
```

### Problema: Emulador lento

```bash
# Listar emuladores disponibles
emulator -list-avds

# Iniciar emulador con GPU
emulator -avd <nombre> -gpu on

# Iniciar emulador con snapshot
emulator -avd <nombre> -snapshot-load default
```

---

## 📊 Verificación Rápida

### Compilación
```bash
# Verificar que compila sin errores
.\gradlew.bat build --scan

# Ver resumen de compilación
.\gradlew.bat build -i
```

### Base de Datos
```bash
# Extraer BD para inspeccionar
adb pull /data/data/com.example.libreria0_0/databases/libreria.db

# Usar SQLite Browser o similar para abrirlo
```

### Imágenes
```bash
# Ver imágenes guardadas
adb shell ls /data/data/com.example.libreria0_0/files/libreria_images/

# Extraer imagen
adb pull /data/data/com.example.libreria0_0/files/libreria_images/IMG_20240101_120000.jpg
```

---

## 🔄 Workflow Típico de Desarrollo

```bash
# 1. Hacer cambios en código
# 2. Compilar
.\gradlew.bat assembleDebug

# 3. Si hay errores, ver detalle
.\gradlew.bat assembleDebug --stacktrace

# 4. Instalar en dispositivo
.\gradlew.bat installDebug

# 5. Ejecutar
adb shell am start -n com.example.libreria0_0/.MainActivity

# 6. Ver logs en tiempo real
adb logcat com.example.libreria0_0:V
```

---

## 🎯 Comandos por Tarea

### Crear APK Release (para distribution)

```bash
# 1. Compilar release
.\gradlew.bat assembleRelease

# 2. Firmar APK (necesita keystore)
jarsigner -verbose -sigalg SHA1withRSA -digestalg SHA1 \
  -keystore my-key.jks \
  app/build/outputs/apk/release/app-release-unsigned.apk \
  alias_name

# 3. Alinear APK
zipalign -v 4 app-release-unsigned.apk app-release.apk
```

### Ejecutar Tests

```bash
# Tests unitarios
.\gradlew.bat test

# Tests instrumentados (en dispositivo/emulador)
.\gradlew.bat connectedAndroidTest

# Test con coverage
.\gradlew.bat jacocoTestReport
```

### Análisis de Código

```bash
# Lint (análisis estático)
.\gradlew.bat lint

# Ver reporte de lint
# Ubicación: app/build/reports/lint-results.html

# Dependency check (verificar vulnerabilidades)
.\gradlew.bat dependencyCheck
```

---

## 💾 Backup y Restauración

### Backup de BD local

```bash
# Extraer BD
adb pull /data/data/com.example.libreria0_0/databases/libreria.db

# Extraer todas las imágenes
adb pull /data/data/com.example.libreria0_0/files/libreria_images/ ./backup/

# Crear backup completo de datos de app
adb backup -f app-backup.ab com.example.libreria0_0
```

### Restauración

```bash
# Restaurar backup
adb restore app-backup.ab
```

---

## 🔍 Debug en Tiempo Real

### Ver logs detallados

```bash
# Solo errores
adb logcat *:E

# Solo esta app
adb logcat com.example.libreria0_0:V *:S

# Filtrar por tag
adb logcat -s "TAG"

# Con timestamps
adb logcat -v time

# Guardar en archivo
adb logcat > logfile.txt
```

### Debug de BD

```bash
# Ejecutar comando SQL directo
adb shell sqlite3 /data/data/com.example.libreria0_0/databases/libreria.db ".tables"

# Ver estructura de tabla
adb shell sqlite3 /data/data/com.example.libreria0_0/databases/libreria.db ".schema schools"

# Contar registros
adb shell sqlite3 /data/data/com.example.libreria0_0/databases/libreria.db "SELECT COUNT(*) FROM schools;"
```

---

## ⚡ Alias Útiles (PowerShell)

```powershell
# Agregar a tu perfil de PowerShell ($PROFILE)

# Compilar rápido
function Build { .\gradlew.bat assembleDebug }

# Instalar rápido
function Install { .\gradlew.bat installDebug }

# Ejecutar
function Run { adb shell am start -n com.example.libreria0_0/.MainActivity }

# Todo junto
function BuildRun { .\gradlew.bat installDebug && adb shell am start -n com.example.libreria0_0/.MainActivity }

# Ver logs
function Logs { adb logcat com.example.libreria0_0:V }

# Limpiar
function Clean { .\gradlew.bat clean }
```

---

## 📋 Checklist Pre-Ejecución

- [ ] Emulador o dispositivo conectado
- [ ] USB Debugging habilitado (si es físico)
- [ ] Gradle sincronizado
- [ ] Sin errores en el editor
- [ ] Cambios guardados

---

## 🆘 SOS - Problemas Comunes

| Problema | Comando Solución |
|----------|------------------|
| Build cached | `.\gradlew.bat clean build` |
| APK vieja | `.\gradlew.bat uninstallDebug` |
| Gradle desactualizado | `.\gradlew.bat wrapper --gradle-version latest` |
| ADB no responde | `adb kill-server && adb start-server` |
| Permisos denegados | `adb shell pm grant com.example.libreria0_0 android.permission.CAMERA` |

---

## 📚 Recursos Adicionales

- Android Gradle Plugin Docs: https://developer.android.com/studio/releases/gradle-plugin
- ADB Commands: https://developer.android.com/tools/adb
- Gradle Wrapper: https://docs.gradle.org/current/userguide/gradle_wrapper.html

---

**Versión**: 1.0
**Última Actualización**: 2024
**Tipo**: Guía de Referencia Rápida


