# 🎯 REFERENCIA RÁPIDA - Todo lo que Necesitas

## 🚀 EJECUCIÓN EN 3 PASOS

```
1. Abre Android Studio
   File → Open → Selecciona la carpeta del proyecto

2. Espera sincronización

3. Presiona Shift+F10
```

**¡Listo! La app se abrirá en tu dispositivo. 🎉**

---

## 📚 ¿QUÉ LEER?

| Necesito... | Lee... | Tiempo |
|------------|--------|--------|
| Empezar rápido | INICIO_RAPIDO.md | 5 min |
| Compilar paso a paso | GUIA_COMPILACION.md | 10 min |
| Usar la app | GUIA_USO.md | 15 min |
| Ver comandos útiles | COMANDOS_RAPIDOS.md | 10 min |
| Entender el código | RESUMEN_TECNICO.md | 20 min |
| Ver qué se arregló | PROBLEMAS_RESUELTOS.md | 5 min |
| Revisión completa | VERIFICACION_FINAL.md | 10 min |
| Índice de todo | INDICE.md | 5 min |

---

## 🎮 PRUEBAS RÁPIDAS

### Test 1: Crear Escuela (30 segundos)
```
1. Tap "Agregar Escuela"
2. Escribe "Escuela Test"
3. Tap "Guardar"
✓ La escuela aparece en la lista
```

### Test 2: Agregar Maestro (1 minuto)
```
1. Tap en la escuela
2. Tap "Agregar Maestro"
3. Llena: Nombre, Nivel, Cantidades
4. Tap "Guardar"
✓ El maestro aparece en la lista
```

### Test 3: Registrar Movimiento (1 minuto)
```
1. Tap maestro → "Registrar Movimiento"
2. Selecciona: Valija, Entrada, Cantidad: 5
3. Tap "Guardar"
4. Tap "Ver Historial"
✓ El movimiento aparece registrado
```

---

## ⌨️ ATAJOS DE TECLADO

| Acción | Atajo |
|--------|-------|
| Compilar | Ctrl+F9 |
| Ejecutar | Shift+F10 |
| Parar | Ctrl+F2 |
| Debug | Shift+F9 |
| Rebuild | Ctrl+Shift+F9 |

---

## 🔍 BUSCAR INFORMACIÓN

### Por Tema
- **Compilación**: GUIA_COMPILACION.md
- **Uso**: GUIA_USO.md
- **Código**: RESUMEN_TECNICO.md
- **Comandos**: COMANDOS_RAPIDOS.md
- **Errores**: GUIA_COMPILACION.md → Troubleshooting

### Por Palabra
Usa Ctrl+F en cualquier archivo .md para buscar

---

## 🆘 PROBLEMAS COMUNES

### Build falló
```
Solución: Ctrl+F9 (compilar de nuevo)
Si persiste: Build → Clean Project
```

### No encuentra dispositivo
```
Solución: adb devices (verifica que aparezca)
Si no: Reconecta el dispositivo o inicia emulador
```

### App no inicia
```
Solución: Run → Run 'app' → Clean and rerun
O: .\gradlew.bat installDebug
```

---

## 📱 FUNCIONES PRINCIPALES

| Función | Pantalla | Botón |
|---------|----------|-------|
| Ver escuelas | Principal | (Automática) |
| Crear escuela | Principal | Agregar Escuela |
| Ver maestros | Escuela | (Automática) |
| Crear maestro | Escuela | Agregar Maestro |
| Ver detalles | Maestro | (Automática) |
| Registrar movimiento | Detalles | Registrar Movimiento |
| Ver historial | Detalles | Ver Historial |

---

## 💾 DATOS Y ALMACENAMIENTO

```
Base de Datos:    /data/data/com.example.libreria0_0/databases/libreria.db
Imágenes:        /data/data/com.example.libreria0_0/files/libreria_images/

Extraer BD:       adb pull /data/data/.../libreria.db ./
Extraer imágenes: adb pull /data/data/.../libreria_images/ ./
```

---

## ✅ CHECKLIST PRE-EJECUCIÓN

- [ ] Android Studio abierto
- [ ] Proyecto sincronizado
- [ ] Dispositivo/emulador conectado
- [ ] Sin errores en el código
- [ ] Gradle descargó dependencias

---

## 🎯 SIGUIENTES ACCIONES

**Inmediatas**:
1. Lee INICIO_RAPIDO.md
2. Compila la app
3. Ejecuta (Shift+F10)

**Después de funcionar**:
1. Crea datos de prueba
2. Explora todas las funciones
3. Lee GUIA_USO.md para aprender más

**Para entender el código**:
1. Lee RESUMEN_TECNICO.md
2. Revisa archivos Java
3. Modifica y experimenta

---

## 📞 AYUDA RÁPIDA

```
¿Falla al compilar?
→ Build → Clean Project
→ Build → Rebuild Project

¿No ve dispositivo?
→ adb devices
→ Reconecta USB

¿App se cierra?
→ Adb logcat (ver errores)
→ Run → Run 'app' → Clean and rerun

¿Preguntas sobre uso?
→ Lee GUIA_USO.md

¿Preguntas técnicas?
→ Lee RESUMEN_TECNICO.md
```

---

## 🌟 TIPS

💡 Los datos se guardan automáticamente
💡 No necesita internet
💡 Puedes editar después de guardar
💡 Las fotos se comprimen automáticamente
💡 El historial es completo e inalterado

---

## 📊 ESTADÍSTICAS

- **Tiempo de compilación**: ~30 segundos
- **Tiempo de instalación**: ~10 segundos
- **Tamaño APK**: ~15-20 MB
- **Tamaño BD**: Crece con datos

---

## 🎓 DOCUMENTOS CLAVE

1. **INICIO_RAPIDO.md** ⭐ Empieza aquí
2. **GUIA_COMPILACION.md** - Pasos detallados
3. **GUIA_USO.md** - Cómo usar cada función
4. **COMANDOS_RAPIDOS.md** - Terminal y ADB
5. **RESUMEN_TECNICO.md** - Arquitectura

---

## 🚀 ÚLTIMA COSA ANTES DE EMPEZAR

```
PASO 1: Abre Android Studio
PASO 2: File → Open → Selecciona carpeta
PASO 3: Espera 2-3 minutos
PASO 4: Presiona Shift+F10
PASO 5: ¡Disfruta! 🎉
```

---

**Versión**: 1.0  
**Tiempo de referencia**: 2 minutos  
**Última actualización**: 24 Marzo 2026  

¡Estás listo! 🎉


