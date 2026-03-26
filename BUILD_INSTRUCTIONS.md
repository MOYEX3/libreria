# 🔨 Guía de Compilación e Instalación

## Requisitos Previos

### Software Necesario
- ✅ Android SDK (API 24 mínimo)
- ✅ Java Development Kit (JDK 11 o superior)
- ✅ Gradle (incluido con Android Studio)
- ✅ Git (opcional, para clonar el proyecto)

### Hardware Mínimo
- ✅ 4 GB RAM
- ✅ 2 GB almacenamiento disponible
- ✅ Procesador de 2+ núcleos

### Dispositivo/Emulador
- ✅ Android 7.0 (API 24) o superior
- ✅ Pantalla mínima de 4 pulgadas

---

## 🚀 Compilación Rápida

### Windows (PowerShell)

#### 1. Abrir Terminal en la Carpeta del Proyecto
```powershell
# Navegar a la carpeta del proyecto
cd C:\Users\Erick\AndroidStudioProjects\libreria00

# Verificar que está en el directorio correcto
ls gradlew.bat
```

#### 2. Limpiar Compilación Anterior
```powershell
.\gradlew clean
```

#### 3. Compilar el Proyecto
```powershell
# Compilación completa
.\gradlew build

# O solo para desarrollo (más rápido)
.\gradlew assembleDebug
```

#### 4. Instalar en Emulador/Dispositivo
```powershell
# Requiere emulador corriendo o dispositivo conectado
.\gradlew installDebug

# Ver dispositivos disponibles
adb devices

# Instalar en dispositivo específico
.\gradlew installDebug -PdeviceId=emulator-5554
```

#### 5. Ejecutar la App
```powershell
# Ejecutar en emulador/dispositivo
.\gradlew installDebug

# O usar adb directamente
adb shell am start -n com.example.libreria0_0/.MainActivity
```

---

### Linux/Mac

#### 1. Abrir Terminal
```bash
cd /ruta/del/proyecto/libreria00
```

#### 2. Dar Permisos Ejecutables
```bash
chmod +x gradlew
```

#### 3. Limpiar Compilación
```bash
./gradlew clean
```

#### 4. Compilar
```bash
./gradlew build
# o para desarrollo
./gradlew assembleDebug
```

#### 5. Instalar
```bash
./gradlew installDebug
```

---

## 📦 Compilación en Android Studio

### Método 1: Interfaz Gráfica

**Paso 1:** Abrir el proyecto
```
File → Open → Seleccionar libreria00
```

**Paso 2:** Sincronizar Gradle
```
File → Sync Now
# O esperar a que sincronice automáticamente
```

**Paso 3:** Compilar
```
Build → Make Project
# O Ctrl + F9
```

**Paso 4:** Ejecutar
```
Run → Run 'app'
# O Shift + F10
```

### Método 2: Terminal en Android Studio

**Ctrl + Alt + `** (backtick) para abrir terminal integrada

```bash
# Los mismos comandos que arriba
./gradlew build
./gradlew installDebug
```

---

## ✅ Verificación de Compilación

### Compilación Exitosa Mostrará
```
BUILD SUCCESSFUL in 45s
```

### Si Hay Errores

#### Error: "Cannot resolve symbol 'R'"
**Solución:**
```bash
# Limpiar e invalidar caché
./gradlew clean
# Desde Android Studio: File > Invalidate Caches > Invalidate and Restart
```

#### Error: "Gradle sync failed"
**Solución:**
```bash
# Eliminar carpeta gradle
rm -rf .gradle

# Sincronizar nuevamente
./gradlew sync
```

#### Error: "Unsupported class-file format"
**Solución:** Actualizar Java a versión 11+
```bash
java -version
# Debería mostrar version 11.0.x o superior
```

---

## 📱 Instalación en Emulador

### Crear Emulador (Primera Vez)

1. **Abrir Device Manager**
   ```
   Android Studio → Tools → Device Manager
   ```

2. **Crear Dispositivo Virtual**
   ```
   Create Device → Seleccionar modelo (Pixel 4, etc)
   → Seleccionar imagen de sistema (API 24+)
   → Finish
   ```

3. **Iniciar Emulador**
   ```
   Clic en botón Play
   ```

4. **Verificar en Terminal**
   ```bash
   adb devices
   # Debería mostrar el emulador listado
   ```

### Instalar App en Emulador

**Método 1: Desde Android Studio**
```
Run → Run 'app'
```

**Método 2: Desde Terminal**
```bash
./gradlew installDebug

# Esperar a que se instale
# Debería mostrar: "Installed com.example.libreria0_0"
```

**Método 3: Usando adb**
```bash
# Compilar primero
./gradlew assembleDebug

# Instalar el APK manualmente
adb install app/build/outputs/apk/debug/app-debug.apk
```

---

## 📱 Instalación en Dispositivo Real

### Preparación

1. **Habilitar Modo de Desarrollador**
   ```
   Configuración → Acerca del Teléfono
   → Presionar "Número de compilación" 7 veces
   → Volverá a Configuración > Opciones del Desarrollador
   ```

2. **Habilitar Depuración USB**
   ```
   Configuración → Opciones del Desarrollador
   → Activar "Depuración USB"
   ```

3. **Conectar por USB**
   ```
   Conectar teléfono con cable USB a la computadora
   → Permitir acceso en el teléfono
   ```

4. **Verificar Conexión**
   ```bash
   adb devices
   # Debería mostrar el dispositivo
   ```

### Instalar en Dispositivo

```bash
./gradlew installDebug

# O usar adb
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

---

## 🔄 Comandos Gradle Útiles

### Compilación

```bash
# Compilar todo
./gradlew build

# Compilar solo debug
./gradlew assembleDebug

# Compilar solo release
./gradlew assembleRelease

# Compilar e instalar
./gradlew installDebug

# Limpiar compilación anterior
./gradlew clean

# Compilar con verbose
./gradlew build --info
```

### Pruebas

```bash
# Ejecutar tests unitarios
./gradlew test

# Ejecutar tests instrumentales
./gradlew connectedAndroidTest

# Ejecutar lint
./gradlew lint
```

### Información

```bash
# Ver tasks disponibles
./gradlew tasks

# Ver propiedades del proyecto
./gradlew properties

# Dependencias
./gradlew dependencies
```

---

## 📊 Tamaño de la Aplicación

### Estimado

- **APK Debug**: ~8-10 MB
- **APK Release**: ~4-6 MB (después de minify)
- **App Instalada**: ~20-30 MB (con datos)

### Reducir Tamaño

**En build.gradle.kts:**
```kotlin
buildTypes {
    release {
        isMinifyEnabled = true  // Activar ProGuard
        proguardFiles(
            getDefaultProguardFile("proguard-android-optimize.txt"),
            "proguard-rules.pro"
        )
    }
}
```

---

## 🐛 Debugging

### Ver Logs

```bash
# Limpiar logs anteriores
adb logcat -c

# Ver logs en tiempo real
adb logcat

# Filtrar por tag
adb logcat -s "libreria0_0"

# Guardar logs a archivo
adb logcat > logs.txt
```

### Debugger en Android Studio

1. **Establecer Breakpoint**
   - Clic en número de línea en editor

2. **Ejecutar en Debug**
   - Run → Debug 'app' (o Shift+F9)

3. **Controles de Debug**
   - Step Over (F10)
   - Step Into (F11)
   - Continue (F8)
   - Evaluate Variables

---

## 🧹 Limpiar Caché

### Limpiar Gradle
```bash
# Windows
rmdir /s .gradle

# Linux/Mac
rm -rf .gradle
```

### Limpiar Build
```bash
./gradlew clean
```

### Limpiar Android Studio
```
File → Invalidate Caches
→ Invalidate and Restart
```

### Limpiar en Dispositivo
```bash
# Desinstalar aplicación
adb uninstall com.example.libreria0_0

# Limpiar datos
adb shell pm clear com.example.libreria0_0
```

---

## ⚙️ Configuración de Gradle

### Aumentar Memory para Gradle

**Archivo: gradle.properties**
```properties
org.gradle.jvmargs=-Xmx4096m
org.gradle.parallel=true
org.gradle.caching=true
```

### Acelerar Compilación

```bash
# Compilación incremental (default)
./gradlew assembleDebug --no-daemon

# Usar daemon (más rápido en compilaciones múltiples)
./gradlew assembleDebug
```

---

## 📋 Checklist de Compilación

- [ ] Java 11+ instalado
- [ ] Android SDK actualizado
- [ ] Gradle sincronizado
- [ ] Sin errores de síntaxis
- [ ] Dependencies descargadas
- [ ] Compilación sin errores
- [ ] APK generado
- [ ] Emulador/Dispositivo conectado
- [ ] App instalada
- [ ] App abierta sin crashes
- [ ] Funcionalidades básicas funcionan

---

## 🎯 Compilación Para Producción

### Generar APK Release

```bash
./gradlew assembleRelease
```

**Ubicación:**
```
app/build/outputs/apk/release/app-release.apk
```

### Generar App Bundle (Para Google Play)

```bash
./gradlew bundleRelease
```

**Ubicación:**
```
app/build/outputs/bundle/release/app-release.aab
```

---

## 📚 Recursos Adicionales

- [Documentación de Gradle](https://gradle.org/releases/)
- [Android Build System](https://developer.android.com/build)
- [Gradle Plugin para Android](https://developer.android.com/studio/build)

---

¡La aplicación está lista para compilar! 🚀

