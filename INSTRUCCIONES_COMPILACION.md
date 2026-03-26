# 🚀 INSTRUCCIONES DE COMPILACIÓN

## ✅ Estado Actual
Todos los cambios de código han sido implementados y están listos para compilar.

---

## 📋 REQUISITOS PREVIOS

- ✅ Android Studio (versión reciente)
- ✅ JDK 11 o superior
- ✅ Gradle 8.x
- ✅ Min SDK 24
- ✅ Target SDK 36

---

## 🔧 PASOS PARA COMPILAR

### Opción 1: Android Studio (Recomendado)

1. **Abrir proyecto**:
   - File → Open
   - Navegar a: `C:\Users\Erick\AndroidStudioProjects\libreria00`
   - Click en Open

2. **Limpiar proyecto**:
   - Build → Clean Project
   - Esperar a que termine

3. **Compilar**:
   - Build → Build Project
   - Esperar a que termine

4. **Ejecutar**:
   - Click en ▶ (Run)
   - Seleccionar emulador o dispositivo

---

### Opción 2: Terminal (PowerShell)

```powershell
# Cambiar a directorio del proyecto
cd C:\Users\Erick\AndroidStudioProjects\libreria00

# Limpiar
.\gradlew.bat clean

# Compilar
.\gradlew.bat build

# Ejecutar pruebas
.\gradlew.bat test
```

---

### Opción 3: Gradle desde Bash

```bash
cd /c/Users/Erick/AndroidStudioProjects/libreria00
./gradlew clean build
```

---

## 🧪 VERIFICAR COMPILACIÓN

Después de compilar, verificar:

### ✅ Sin Errores
```
BUILD SUCCESSFUL in X.XXs
```

### ⚠️ Si hay errores
Buscar sección `FAILURE` en la salida. Errores comunes:

**Error: Campo no encontrado**
```
error: cannot find symbol
```
→ Verificar que los DAOs incluyan todos los campos nuevos

**Error: Tabla no existe**
```
SQLiteException: no such table
```
→ Asegurarse que la BD se migra correctamente (v1 → v2)

---

## 📱 EJECUTAR EN EMULADOR

### Crear emulador (si no existe)
1. Tools → Device Manager
2. Create Device
3. Seleccionar dispositivo (ej: Pixel 4)
4. Seleccionar Android 12+ (API 31+)
5. Finish

### Ejecutar
1. Click en ▶ Run
2. Seleccionar emulador de la lista
3. OK

### Esperar a que se inicie
- Primera vez: 1-2 minutos
- Siguientes veces: 10-30 segundos

---

## 🔍 VERIFICAR QUE LA APP FUNCIONA

Después de ejecutar:

1. **La app abre sin crashes** ✅
2. **Se ve lista de escuelas** ✅
3. **Puedo agregar una escuela** ✅
4. **Accedo a maestros** ✅
5. **Puedo agregar maestro** ✅

---

## 📊 VERIFICAR BASE DE DATOS

### Con Android Studio Device Manager

1. View → Tool Windows → Device File Explorer
2. Navegar a: `/data/data/com.example.libreria0_0/databases/`
3. Descargar `libreria.db`
4. Abrir con SQLite Browser

### Verificar tablas:
```sql
SELECT name FROM sqlite_master WHERE type='table';
```

Debe retornar:
- ✅ schools
- ✅ teachers
- ✅ resources
- ✅ movements
- ✅ complemento

### Verificar columnas nuevas:
```sql
PRAGMA table_info(schools);
PRAGMA table_info(teachers);
PRAGMA table_info(resources);
PRAGMA table_info(movements);
```

---

## 🐛 SOLUCIÓN DE PROBLEMAS

### Problema: Gradle no encuentra
**Solución**:
```bash
# Descargar gradle wrapper
cd proyecto
.\gradlew.bat wrapper --gradle-version=8.4
```

### Problema: Java version mismatch
**Solución**:
- File → Project Structure → Project
- SDK Location: JDK 11
- Language Level: 11

### Problema: Permisos de ejecución
**Solución**:
```bash
# En PowerShell (como admin)
Set-ExecutionPolicy -ExecutionPolicy RemoteSigned -Scope CurrentUser
```

### Problema: No encuentra símbolos
**Solución**:
1. Build → Clean Project
2. File → Invalidate Caches
3. Restart IDE
4. Build → Build Project

### Problema: APK no se genera
**Solución**:
```bash
# Compilar APK debug
.\gradlew.bat assembleDebug

# Compilar APK release
.\gradlew.bat assembleRelease
```

---

## 📦 GENERAR APK

### Debug APK:
```bash
.\gradlew.bat assembleDebug
# Output: app/build/outputs/apk/debug/app-debug.apk
```

### Release APK:
```bash
.\gradlew.bat assembleRelease
# Output: app/build/outputs/apk/release/app-release.apk
```

---

## 📋 CHECKLIST FINAL

Antes de considerar completada la compilación:

- [ ] Build SUCCESSFUL
- [ ] No hay advertencias críticas
- [ ] App abre sin crashes
- [ ] Se ve lista de escuelas
- [ ] BD se crea correctamente
- [ ] Tabla complemento existe
- [ ] Nuevas columnas se crean
- [ ] FileProvider funciona (no hay errores de permisos)

---

## 📝 NOTAS IMPORTANTES

1. **Primera compilación**: Puede tardar 2-5 minutos (descarga dependencias)
2. **Compilaciones siguientes**: 30 segundos a 1 minuto
3. **Base de datos**: Se crea automáticamente en primer inicio
4. **Migración**: Ocurre automáticamente si existe BD v1

---

## 🎉 ¡LISTO!

Si todo compila correctamente y la app se ejecuta:

**✅ Todas las mejoras están implementadas**
**✅ Base de datos está configurada**
**✅ Código está listo para producción**

---

## 📞 PRÓXIMAS ACCIONES

1. **Actualizar UI** (ver `GUIA_ACTUALIZACION_UI.md`)
2. **Probar funcionamiento** de nuevos campos
3. **Validar datos** en BD
4. **Crear builds** para distribución

---

**Última actualización**: 26 de Marzo, 2025
**Estado**: ✅ LISTO PARA COMPILAR

