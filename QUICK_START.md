# Guía Rápida de Inicio - Gestión de Recursos Escolar

## ⚡ Configuración Inicial (5 minutos)

### 1. Abrir el Proyecto
```bash
# En Android Studio:
File > Open > Seleccionar carpeta: C:\Users\Erick\AndroidStudioProjects\libreria00
```

### 2. Sincronizar Gradle
- Android Studio debería sincronizar automáticamente
- Si no: `File > Sync Now`

### 3. Compilar
```bash
# Build > Make Project
# O presionar: Ctrl + F9
```

### 4. Ejecutar en Emulador
```bash
# 1. Abrir Device Manager: Tools > Device Manager
# 2. Crear o seleccionar un dispositivo virtual (API 24+)
# 3. Presionar el botón Run (Play)
# O: Shift + F10
```

---

## 🎮 Primeros Pasos en la App

### Flujo Recomendado de Prueba

#### Paso 1: Crear una Escuela (30 segundos)
```
Pantalla Principal
└─ Presionar: "Agregar Escuela"
   └─ Nombre: "Escuela Primaria Central"
   └─ Presionar: "Guardar"
   └─ ✅ Escuela aparece en la lista
```

#### Paso 2: Crear Maestros (1 minuto)
```
Escuela > Presionar en la lista
└─ TeachersListActivity se abre
   └─ Presionar: "Agregar Maestro"
      ├─ Nombre: "María García"
      ├─ Nivel: "Párvulos"
      ├─ Valija: 15
      ├─ Gratuidad: 30
      └─ Presionar: "Guardar"
```

#### Paso 3: Ver Detalles del Maestro (30 segundos)
```
Maestros > Seleccionar "María García"
└─ TeacherDetailsActivity se abre
   ├─ Ver información del maestro
   ├─ Ver cantidades de recursos
   └─ Botones disponibles:
      ├─ Editar Valija
      ├─ Editar Gratuidad
      ├─ Registrar Movimiento
      └─ Ver Historial
```

#### Paso 4: Registrar un Movimiento (1 minuto)
```
TeacherDetailsActivity
└─ Presionar: "Registrar Movimiento"
   ├─ Maestro: María García (preseleccionado)
   ├─ Recurso: Valija
   ├─ Tipo: Entrada
   ├─ Cantidad: 5
   ├─ Descripción: "Reposición de materiales"
   ├─ (Opcional) Tomar/Seleccionar foto
   └─ Presionar: "Guardar"
   └─ ✅ Cantidad de Valija aumenta a 20
```

#### Paso 5: Ver Historial (30 segundos)
```
TeacherDetailsActivity
└─ Presionar: "Historial"
   └─ MovementsHistoryActivity se abre
      └─ Ver lista de movimientos registrados
         └─ Toque largo para eliminar
         └─ Toque simple para ver detalles
```

---

## 📁 Estructura de Carpetas Importante

```
libreria00/
├── app/
│   ├── build.gradle.kts          ← Dependencias
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/libreria0_0/
│   │   │   │   ├── MainActivity.java       ← Punto de entrada
│   │   │   │   ├── models/                 ← Clases de datos
│   │   │   │   ├── database/               ← Operaciones BD
│   │   │   │   ├── activities/             ← Pantallas
│   │   │   │   ├── adapters/               ← Adaptadores
│   │   │   │   └── utils/                  ← Utilidades
│   │   │   ├── res/
│   │   │   │   ├── layout/                 ← Diseños XML
│   │   │   │   ├── values/strings.xml      ← Textos
│   │   │   │   └── xml/file_paths.xml      ← FileProvider
│   │   │   └── AndroidManifest.xml         ← Configuración
│   │   ├── test/                           ← Tests unitarios
│   │   └── androidTest/                    ← Tests instrumentales
│   └── proguard-rules.pro                  ← Ofuscación
├── gradle/libs.versions.toml               ← Versiones
├── README.md                               ← Documentación
└── TESTING_GUIDE.md                        ← Guía de pruebas
```

---

## 🔧 Troubleshooting Rápido

### Problema: "Cannot resolve symbol 'R'"
**Solución:**
```
1. Build > Clean Project
2. Build > Rebuild Project
3. File > Invalidate Caches > Invalidate and Restart
```

### Problema: "Gradle sync failed"
**Solución:**
```
1. Eliminar carpeta: libreria00/.gradle
2. File > Sync Now
```

### Problema: "Activity not registered"
**Solución:**
- Verificar que la actividad está en AndroidManifest.xml
- Ejemplo para TeachersListActivity:
```xml
<activity
    android:name=".activities.TeachersListActivity"
    android:exported="false" />
```

### Problema: "FileProvider error"
**Solución:**
- Verificar que file_paths.xml existe en res/xml/
- Verificar que FileProvider está en AndroidManifest.xml

### Problema: "Permiso de cámara denegado"
**Solución:**
- En Settings del emulador: Permissions > Otorgar permiso a Camera
- O en la app: Settings > Permisos > Otorgar acceso a cámara y almacenamiento

---

## 📊 Casos de Uso Comunes

### Caso 1: Administrador registra compra de materiales
```
1. TeacherDetailsActivity > Registrar Movimiento
2. Tipo: Entrada, Cantidad: 10, Recurso: Valija
3. Tomar foto de recibo
4. Guardar
5. Verificar que cantidad se incrementó
```

### Caso 2: Maestro solicita gratuidad
```
1. TeacherDetailsActivity > Registrar Movimiento
2. Tipo: Salida, Cantidad: 25, Recurso: Gratuidad
3. Descripción: "Entregado a estudiantes"
4. Guardar
5. Ver historial para confirmar
```

### Caso 3: Auditoría de recursos
```
1. TeacherDetailsActivity > Editar Valija/Gratuidad
2. Ver cantidad actual
3. Registrar movimiento de ajuste si es necesario
4. Ver historial completo
```

---

## 🎯 Objetivos Completados

✅ **Modelos de Datos**
- School, Teacher, Resource, Movement

✅ **Base de Datos**
- SQLite con 4 tablas
- DAOs completos con CRUD

✅ **Actividades**
- 7 pantallas diferentes
- Navegación fluida entre ellas

✅ **Funcionalidades**
- Gestión de escuelas y maestros
- Control de recursos
- Registro de movimientos
- Historial con timestamps
- Evidencia fotográfica
- Validaciones completas

✅ **Interfaz**
- RecyclerViews responsive
- Diálogos de confirmación
- Permisos manejados correctamente
- Textos localizados

✅ **Documentación**
- README completo
- Guía de pruebas
- Guía rápida de inicio
- Comentarios en código

---

## 📞 Próximos Pasos Sugeridos

1. **Compilar y Ejecutar**
   - Seguir paso a paso la sección "Configuración Inicial"

2. **Realizar Pruebas Básicas**
   - Crear 2-3 escuelas
   - Agregar 5 maestros
   - Registrar 10 movimientos variados

3. **Probar Características**
   - Tomar fotos con cámara
   - Seleccionar fotos de galería
   - Editar cantidades
   - Eliminar registros

4. **Verificar Base de Datos**
   - Tools > Device File Explorer
   - data/data/com.example.libreria0_0/databases/libreria.db

5. **Expandir Funcionalidades**
   - Ver TESTING_GUIDE.md para más casos
   - Considerar agregar: búsqueda, filtros, reportes PDF

---

## 💡 Tips Útiles

1. **Ver Logs**: Android Studio > Logcat (Ctrl+Alt+6)
2. **Inspeccionar BD**: Android Studio > Device Explorer > databases
3. **Resetear App**: Uninstall > Rebuild > Run
4. **Emulador lento**: Usar "Android Emulator Hypervisor Driver" en Windows
5. **Probar en dispositivo real**: Conectar USB + activar "USB Debugging"

---

¡La aplicación está lista para usar! 🚀

