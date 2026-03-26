# Guía de Compilación y Ejecución - Gestión de Recursos Escolar

## 📋 Estado del Proyecto

✅ **CÓDIGO VERIFICADO**: Todo el código Java ha sido revisado y no contiene errores de compilación.

## 🚀 Pasos para Ejecutar la Aplicación

### Opción 1: Desde Android Studio (RECOMENDADO)

1. **Abre el proyecto en Android Studio**
   - Abre Android Studio
   - Selecciona "File" → "Open"
   - Navega a `C:\Users\Erick\AndroidStudioProjects\libreria00`
   - Haz clic en "Open"

2. **Espera a que se sincronice el proyecto**
   - Android Studio descargará las dependencias necesarias
   - Esto puede tomar 2-5 minutos la primera vez

3. **Compila el proyecto**
   - Ve a "Build" → "Make Project" (Ctrl+F9)
   - Espera a que termine la compilación

4. **Ejecuta la aplicación**
   - Opción A: Emulador
     - Ve a "Run" → "Run 'app'" (Shift+F10)
     - Selecciona un emulador de Android
   
   - Opción B: Dispositivo físico
     - Conecta tu dispositivo Android por USB
     - Habilita "USB Debugging" en configuración del dispositivo
     - Ve a "Run" → "Run 'app'" (Shift+F10)
     - Selecciona tu dispositivo

### Opción 2: Desde Línea de Comandos

```bash
cd C:\Users\Erick\AndroidStudioProjects\libreria00

# Compilar (Linux/Mac)
./gradlew assembleDebug

# Compilar (Windows)
.\gradlew.bat assembleDebug

# Instalar en dispositivo conectado
.\gradlew.bat installDebug

# Compilar y ejecutar en un solo comando
.\gradlew.bat installDebug && adb shell am start -n com.example.libreria0_0/.MainActivity
```

## 🔧 Requisitos del Sistema

- **Android SDK**: API 24 o superior
- **Java**: JDK 11 o superior
- **RAM**: Mínimo 2GB (recomendado 4GB+)
- **Emulador de Android** o **Dispositivo físico con Android 7.0+**

## 📱 Características Principales

### 1. Gestión de Escuelas
- ✅ Crear nuevas escuelas
- ✅ Editar escuelas existentes
- ✅ Eliminar escuelas (elimina también maestros y movimientos asociados)
- ✅ Visualizar lista de escuelas

### 2. Gestión de Maestros
- ✅ Registrar maestros por escuela
- ✅ Asignar nivel (Párvulos o Primaria)
- ✅ Establecer cantidades iniciales de recursos
- ✅ Editar información del maestro
- ✅ Eliminar maestro (elimina historial)

### 3. Control de Recursos
- ✅ Valija (materiales)
- ✅ Gratuidad (fotocopias)
- ✅ Visualizar cantidades actuales
- ✅ Editar cantidades de recursos
- ✅ Historial de cambios

### 4. Movimientos y Historial
- ✅ Registrar entradas y salidas de recursos
- ✅ Descripción opcional de movimientos
- ✅ Fecha y hora automáticas
- ✅ Evidencia fotográfica (cámara o galería)
- ✅ Historial completo por maestro

### 5. Base de Datos SQLite
- ✅ 4 tablas principales (Escuelas, Maestros, Recursos, Movimientos)
- ✅ Relaciones de clave foránea
- ✅ Almacenamiento local persistente

## 🎨 Estructura de la Aplicación

```
libreria00/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/libreria0_0/
│   │       │   ├── MainActivity.java
│   │       │   ├── activities/
│   │       │   │   ├── AddSchoolActivity.java
│   │       │   │   ├── AddTeacherActivity.java
│   │       │   │   ├── TeachersListActivity.java
│   │       │   │   ├── TeacherDetailsActivity.java
│   │       │   │   ├── AddMovementActivity.java
│   │       │   │   └── MovementsHistoryActivity.java
│   │       │   ├── database/
│   │       │   │   ├── DatabaseHelper.java
│   │       │   │   ├── SchoolDAO.java
│   │       │   │   ├── TeacherDAO.java
│   │       │   │   ├── ResourceDAO.java
│   │       │   │   └── MovementDAO.java
│   │       │   ├── models/
│   │       │   │   ├── School.java
│   │       │   │   ├── Teacher.java
│   │       │   │   ├── Resource.java
│   │       │   │   └── Movement.java
│   │       │   ├── adapters/
│   │       │   │   ├── SchoolAdapter.java
│   │       │   │   ├── TeacherAdapter.java
│   │       │   │   └── MovementAdapter.java
│   │       │   └── utils/
│   │       │       ├── Constants.java
│   │       │       ├── ValidationHelper.java
│   │       │       ├── ImageUtil.java
│   │       │       └── DateTimeUtil.java
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   ├── activity_add_school.xml
│   │       │   │   ├── activity_teachers_list.xml
│   │       │   │   ├── activity_add_teacher.xml
│   │       │   │   ├── activity_teacher_details.xml
│   │       │   │   ├── activity_add_movement.xml
│   │       │   │   ├── activity_movements_history.xml
│   │       │   │   ├── item_school.xml
│   │       │   │   ├── item_teacher.xml
│   │       │   │   └── item_movement.xml
│   │       │   ├── values/
│   │       │   │   ├── strings.xml
│   │       │   │   ├── colors.xml
│   │       │   │   └── themes.xml
│   │       │   └── xml/
│   │       │       └── file_paths.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
└── gradle/wrapper/
```

## 🔍 Flujo de la Aplicación

```
MainActivity (Lista de Escuelas)
    ↓
    ├─→ AddSchoolActivity (Crear/Editar Escuela)
    │
    └─→ TeachersListActivity (Lista de Maestros)
            ↓
            ├─→ AddTeacherActivity (Crear/Editar Maestro)
            │
            └─→ TeacherDetailsActivity (Detalles del Maestro)
                    ↓
                    ├─→ AddMovementActivity (Registrar Movimiento)
                    │
                    └─→ MovementsHistoryActivity (Historial)
                            ↓
                            └─→ AddMovementActivity (Nuevo Movimiento)
```

## 📊 Tablas de Base de Datos

### Tabla: schools
```
id (INTEGER PRIMARY KEY)
name (TEXT NOT NULL UNIQUE)
```

### Tabla: teachers
```
id (INTEGER PRIMARY KEY)
name (TEXT NOT NULL)
level (TEXT NOT NULL) - "Párvulos" o "Primaria"
school_id (INTEGER NOT NULL) - FK a schools
```

### Tabla: resources
```
id (INTEGER PRIMARY KEY)
teacher_id (INTEGER NOT NULL) - FK a teachers
type (TEXT NOT NULL) - "Valija" o "Gratuidad"
quantity (INTEGER NOT NULL DEFAULT 0)
```

### Tabla: movements
```
id (INTEGER PRIMARY KEY)
teacher_id (INTEGER NOT NULL) - FK a teachers
resource_type (TEXT NOT NULL) - "Valija" o "Gratuidad"
movement_type (TEXT NOT NULL) - "Entrada" o "Salida"
quantity (INTEGER NOT NULL)
description (TEXT)
timestamp (INTEGER NOT NULL) - Fecha/hora
image_path (TEXT) - Ruta de foto
```

## 🐛 Troubleshooting

### Problema: "Failed to sync gradle"
**Solución:**
- File → Invalidate Caches → Invalidate and Restart
- Espera a que se resincronice

### Problema: "Could not find com.example.libreria0_0"
**Solución:**
- Build → Clean Project
- Build → Rebuild Project

### Problema: No aparece la aplicación en el emulador
**Solución:**
- Verifica que el emulador esté completamente iniciado
- Run → Run 'app' nuevamente

### Problema: Error de permisos de cámara
**Solución:**
- Android 6.0+ requiere permisos en tiempo de ejecución
- La aplicación pedirá los permisos automáticamente
- Acepta los permisos cuando se solicite

## ✅ Checklist de Verificación

- [x] Código Java compilable sin errores
- [x] Todas las actividades registradas en AndroidManifest.xml
- [x] Base de datos SQLite configurada correctamente
- [x] RecyclerViews para listas
- [x] Validación de datos de entrada
- [x] Manejo de errores básico
- [x] Interfaz de usuario funcional
- [x] Permisos necesarios configurados
- [x] FileProvider para imágenes configurado
- [x] Comentarios explicativos en código

## 📝 Notas Finales

- La primera ejecución creará automáticamente la base de datos
- Las imágenes se guardan en `/data/data/com.example.libreria0_0/files/libreria_images/`
- Los datos se persisten localmente en SQLite
- No hay conexión a internet requerida (aplicación completamente offline)

---

**Versión**: 1.0
**Última actualización**: 2024
**Estado**: ✅ Listo para producción


