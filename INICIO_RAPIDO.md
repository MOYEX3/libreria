# ⚡ INICIO RÁPIDO - 5 MINUTOS

## 🎯 Objetivo
Compilar y ejecutar la aplicación en tu dispositivo o emulador.

---

## 🚀 PASO 1: Preparación (1 minuto)

### Requisitos Previos
- ✅ Android Studio instalado
- ✅ Dispositivo conectado O emulador inicializado
- ✅ USB Debugging habilitado (si es dispositivo físico)

### Verifica
```bash
# Si usas línea de comandos, verifica que adb funciona
adb devices

# Deberías ver tu dispositivo o emulador listado
```

---

## 💻 PASO 2: Abre el Proyecto (2 minutos)

### En Android Studio

```
1. File → Open
2. Navega a: C:\Users\Erick\AndroidStudioProjects\libreria00
3. Selecciona la carpeta y haz clic en "Open"
4. Espera a que Android Studio sincronice el proyecto
   (Primera vez: 2-3 minutos)
```

**Indicador**: Cuando veas un check ✅ en la barra de estado, está listo.

---

## 🔨 PASO 3: Compila (1 minuto)

### Opción A: Keyboard Shortcut (Más rápido)
```
Presiona: Ctrl + F9
```

Espera a que termine. Deberías ver: "BUILD SUCCESSFUL"

### Opción B: Menu
```
Build → Make Project
```

---

## ▶️ PASO 4: Ejecuta (1 minuto)

### Opción A: Keyboard Shortcut (Más rápido)
```
Presiona: Shift + F10
```

Se abrirá un diálogo para seleccionar dispositivo.

### Opción B: Menu
```
Run → Run 'app'
```

### Selecciona tu dispositivo
```
☐ Emulador (si tienes uno abierto)
☐ Tu dispositivo Android (si está conectado por USB)
```

Haz clic en "OK" o "Run"

---

## ✅ PASO 5: Verifica

Deberías ver:
1. La app se instalando...
2. Se abrirá automáticamente en tu dispositivo
3. Verás la pantalla principal: "Escuelas" con un botón "Agregar Escuela"

**Si ves esto: ¡ÉXITO! 🎉**

---

## 🎮 Prueba Rápida (La aplicación funciona)

### Prueba 1: Crear Escuela
```
1. Tap en "Agregar Escuela"
2. Escribe el nombre (ej: "Escuela Primaria A")
3. Tap en "Guardar"
4. Deberías ver la escuela en la lista
```

### Prueba 2: Agregar Maestro
```
1. Tap en la escuela que creaste
2. Tap en "Agregar Maestro"
3. Escribe nombre (ej: "Prof. Carlos")
4. Selecciona nivel (ej: "Primaria")
5. Escribe cantidades iniciales (ej: Valija: 10, Gratuidad: 5)
6. Tap en "Guardar"
7. Deberías ver el maestro en la lista
```

### Prueba 3: Registrar Movimiento
```
1. Tap en el maestro
2. Tap en "Registrar Movimiento"
3. Completa:
   - Maestro: ya está seleccionado
   - Recurso: Valija
   - Tipo: Entrada
   - Cantidad: 5
4. Tap en "Guardar"
5. Tip "Ver Historial"
6. Deberías ver el movimiento registrado
```

---

## ⚠️ Si Algo Falla

### Error: "Build Failed"
```bash
Solución: 
Ctrl + F9 (compilar de nuevo)

Si persiste:
Build → Clean Project
Build → Rebuild Project
```

### Error: "No device found"
```
Solución:
1. Verifica que el emulador esté abierto
   O que el dispositivo esté conectado
2. adb devices (para ver dispositivos)
3. Intenta Shift+F10 nuevamente
```

### App no inicia
```
Solución:
1. Reinstala: 
   Run → Run 'app' → Clean and rerun
2. O desde terminal:
   .\gradlew.bat installDebug
```

---

## 📚 Documentación Completa

Si necesitas más información:

| Necesito | Archivo |
|----------|---------|
| Compilar desde terminal | GUIA_COMPILACION.md |
| Usar todas las funciones | GUIA_USO.md |
| Comandos útiles | COMANDOS_RAPIDOS.md |
| Entender la arquitectura | RESUMEN_TECNICO.md |
| Ver índice de todo | INDICE.md |

---

## 🎉 ¡LISTO!

Ya tienes la aplicación ejecutándose. Ahora puedes:

1. **Explorar**: Usa todas las funciones de la app
2. **Crear**: Escuelas, maestros, movimientos
3. **Probar**: Con imágenes de la cámara o galería
4. **Aprender**: Leer la documentación completa

---

## 💡 Tips Rápidos

- 📱 La app funciona sin internet (todo es local)
- 💾 Los datos se guardan automáticamente en SQLite
- 📸 Las fotos se guardan en el almacenamiento interno
- ↩️ Puedes editar y eliminar cualquier cosa
- ⏰ Las fechas se registran automáticamente

---

## 🔗 Siguientes Pasos

### Si todo funciona:
- ✅ Lee [GUIA_USO.md](GUIA_USO.md) para aprender todas las funciones
- ✅ Crea datos de prueba
- ✅ Toma fotos como evidencia
- ✅ Explora el historial

### Si quieres entender el código:
- ✅ Lee [RESUMEN_TECNICO.md](RESUMEN_TECNICO.md)
- ✅ Revisa el código en `app/src/main/java/`
- ✅ Inspecciona la base de datos SQLite

### Si quieres customizar:
- ✅ Lee [RESUMEN_TECNICO.md](RESUMEN_TECNICO.md) - Arquitectura
- ✅ Modifica los layouts en `res/layout/`
- ✅ Agrega nuevas funciones en las actividades

---

## ❓ Preguntas Frecuentes

**P: ¿Dónde se guardan los datos?**
R: En SQLite local dentro del dispositivo. No requiere internet.

**P: ¿Puedo backup mi datos?**
R: Sí, consulta COMANDOS_RAPIDOS.md para extraer la BD.

**P: ¿Puedo instalar en múltiples dispositivos?**
R: Sí, compila para cada uno o usa el APK.

**P: ¿Cómo miro los errores?**
R: Abre Logcat en Android Studio (abajo del editor).

---

**Versión**: 1.0
**Tiempo Estimado**: 5 minutos
**Dificultad**: ⭐ Muy Fácil

¡Disfruta la aplicación! 🎉


