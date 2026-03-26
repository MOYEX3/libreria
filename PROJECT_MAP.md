# 🗺️ Mapa Visual del Proyecto - Gestión de Recursos Escolar

## 🎯 Vista General

```
┌────────────────────────────────────────────────────────┐
│   APLICACIÓN: Gestión de Recursos Escolar             │
│   Plataforma: Android 7.0+ (API 24+)                  │
│   Lenguaje: Java                                       │
│   Base de Datos: SQLite                               │
└────────────────────────────────────────────────────────┘
```

---

## 📱 Flujo de Pantallas

```
                     ┌─────────────────┐
                     │   MainActivity  │
                     │ (Escuelas List) │
                     └────────┬────────┘
                              │
                    ┌─────────┴─────────┐
                    │                   │
         ┌──────────▼─────────┐  ┌──────▼───────────┐
         │ Add School Activity│  │ Teachers List    │
         │ (CRUD Escuela)     │  │ (por escuela)    │
         └────────────────────┘  └──────┬───────────┘
                                         │
                            ┌────────────┴──────────┐
                            │                       │
                  ┌─────────▼────────┐  ┌──────────▼──────┐
                  │ Add Teacher      │  │Teacher Details  │
                  │ (CRUD Maestro)   │  │(Ver Recursos)   │
                  └──────────────────┘  └──────┬──────────┘
                                                │
                            ┌───────────────────┴────────────┐
                            │                                 │
                  ┌─────────▼──────────┐      ┌─────────────▼─┐
                  │ Add Movement       │      │ Movements     │
                  │ (Registrar)        │      │ History       │
                  │ + Foto             │      │ (Ver Historial│
                  └────────────────────┘      └───────────────┘
```

---

## 🗄️ Estructura de Base de Datos

```
┌─────────────────┐
│    SCHOOLS      │
├─────────────────┤
│ id (PK)         │
│ name            │
└────────┬────────┘
         │ 1:N
         │
┌────────▼────────────────┐
│      TEACHERS           │
├────────────────────────┤
│ id (PK)                │
│ name                   │
│ level                  │
│ school_id (FK)◄────────┤
└────────┬────────────────┘
         │ 1:N
    ┌────┴─────────────────────────┐
    │                              │
    │ 1:N                          │ 1:N
    │                              │
┌───▼──────────────┐    ┌──────────▼─────────┐
│   RESOURCES      │    │    MOVEMENTS       │
├──────────────────┤    ├────────────────────┤
│ id (PK)          │    │ id (PK)            │
│ teacher_id (FK)  │    │ teacher_id (FK)    │
│ type             │    │ resource_type      │
│ quantity         │    │ movement_type      │
└──────────────────┘    │ quantity           │
                        │ description        │
                        │ timestamp          │
                        │ image_path         │
                        └────────────────────┘
```

---

## 📦 Estructura de Carpetas

```
libreria00/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/libreria0_0/
│   │   │   │   ├── MainActivity.java
│   │   │   │   │
│   │   │   │   ├── models/
│   │   │   │   │   ├── School.java
│   │   │   │   │   ├── Teacher.java
│   │   │   │   │   ├── Resource.java
│   │   │   │   │   └── Movement.java
│   │   │   │   │
│   │   │   │   ├── database/
│   │   │   │   │   ├── DatabaseHelper.java
│   │   │   │   │   ├── SchoolDAO.java
│   │   │   │   │   ├── TeacherDAO.java
│   │   │   │   │   ├── ResourceDAO.java
│   │   │   │   │   └── MovementDAO.java
│   │   │   │   │
│   │   │   │   ├── activities/
│   │   │   │   │   ├── AddSchoolActivity.java
│   │   │   │   │   ├── TeachersListActivity.java
│   │   │   │   │   ├── AddTeacherActivity.java
│   │   │   │   │   ├── TeacherDetailsActivity.java
│   │   │   │   │   ├── AddMovementActivity.java
│   │   │   │   │   └── MovementsHistoryActivity.java
│   │   │   │   │
│   │   │   │   ├── adapters/
│   │   │   │   │   ├── SchoolAdapter.java
│   │   │   │   │   ├── TeacherAdapter.java
│   │   │   │   │   └── MovementAdapter.java
│   │   │   │   │
│   │   │   │   └── utils/
│   │   │   │       ├── Constants.java
│   │   │   │       ├── ValidationHelper.java
│   │   │   │       ├── DateTimeUtil.java
│   │   │   │       └── ImageUtil.java
│   │   │   │
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_schools_list.xml
│   │   │   │   │   ├── item_school.xml
│   │   │   │   │   ├── activity_add_school.xml
│   │   │   │   │   ├── activity_teachers_list.xml
│   │   │   │   │   ├── item_teacher.xml
│   │   │   │   │   ├── activity_add_teacher.xml
│   │   │   │   │   ├── activity_teacher_details.xml
│   │   │   │   │   ├── activity_add_movement.xml
│   │   │   │   │   ├── activity_movements_history.xml
│   │   │   │   │   └── item_movement.xml
│   │   │   │   │
│   │   │   │   ├── values/
│   │   │   │   │   └── strings.xml (60+ strings)
│   │   │   │   │
│   │   │   │   └── xml/
│   │   │   │       └── file_paths.xml
│   │   │   │
│   │   │   └── AndroidManifest.xml
│   │   │
│   │   ├── androidTest/
│   │   │   └── (Tests instrumentales)
│   │   │
│   │   └── test/
│   │       └── (Tests unitarios)
│   │
│   ├── build.gradle.kts
│   └── proguard-rules.pro
│
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
│
├── README.md
├── QUICK_START.md
├── ARCHITECTURE.md
├── BUILD_INSTRUCTIONS.md
├── TESTING_GUIDE.md
├── PROJECT_SUMMARY.md
├── DOCUMENTATION_INDEX.md
├── FINAL_CHECKLIST.md
├── settings.gradle.kts
└── build.gradle.kts
```

---

## 🔄 Flujo de Datos - Crear Escuela

```
Usuario (AddSchoolActivity)
    │
    ├─ Ingresa nombre: "Escuela Central"
    │
    ▼
ValidationHelper.isValidSchoolName()
    │
    ├─ Si válido: continuar
    ├─ Si inválido: mostrar error, retorno
    │
    ▼
SchoolDAO.insertSchool(School)
    │
    ▼
DatabaseHelper.getWritableDatabase()
    │
    ▼
SQLite INSERT
    │
    ├─ Success → Toast "Guardado exitosamente"
    ├─ Fail → Toast "Error al guardar"
    │
    ▼
finish() → Volver a MainActivity
    │
    ▼
MainActivity.onResume()
    │
    ▼
SchoolDAO.getAllSchools()
    │
    ▼
SchoolAdapter.updateList()
    │
    ▼
RecyclerView.notifyDataSetChanged()
    │
    ▼
Escuela aparece en lista
```

---

## 📸 Flujo de Datos - Tomar Foto

```
Usuario (AddMovementActivity)
    │
    ├─ Presiona "Tomar Foto"
    │
    ▼
Verificar CAMERA permission
    │
    ├─ Si tiene: continuar
    ├─ Si no tiene: requestPermissions()
    │
    ▼
ImageUtil.createImageFile()
    │
    ├─ Crear archivo único
    ├─ Retornar File path
    │
    ▼
Intent(ACTION_IMAGE_CAPTURE)
    │
    ├─ Putextra EXTRA_OUTPUT = Uri
    │
    ▼
Cámara se abre
    │
    ├─ Usuario toma foto
    │
    ▼
onActivityResult()
    │
    ├─ Imagen guardada en imagePath
    │
    ▼
ImageUtil.loadBitmapFromFileScaled()
    │
    ├─ Cargar y redimensionar
    │
    ▼
previewImage.setImageBitmap()
    │
    ├─ Mostrar preview
    │
    ▼
Usuario presiona "Guardar"
    │
    ▼
MovementDAO.insertMovement(Movement)
    │
    ├─ Guardar con imagePath
    │
    ▼
Movimiento registrado con foto
```

---

## 🔐 Flujo de Permisos

```
AddMovementActivity (Primera vez)
    │
    ├─ Presiona "Tomar Foto"
    │
    ▼
ContextCompat.checkSelfPermission(CAMERA)
    │
    ├─ PERMISSION_GRANTED → Abrir cámara
    │
    └─ PERMISSION_DENIED
         │
         ▼
    ActivityCompat.requestPermissions()
         │
         ├─ Sistema solicita permiso al usuario
         │
         ▼
    onRequestPermissionsResult()
         │
         ├─ Si aceptó → Abrir cámara
         ├─ Si rechazó → Toast "Permiso requerido"
```

---

## 🎨 Estructura de UI

```
┌─────────────────────────────────────────────┐
│         ACTIONBAR (Título)                  │
├─────────────────────────────────────────────┤
│                                             │
│  ┌──────────────────────────────────────┐  │
│  │ [Agregar Escuela] Button             │  │
│  └──────────────────────────────────────┘  │
│                                             │
│  ┌──────────────────────────────────────┐  │
│  │ RecyclerView (Escuelas)              │  │
│  │ ┌─────────────────────────────────┐  │  │
│  │ │ • Escuela 1        (long click) │  │  │
│  │ │ • Escuela 2        (long click) │  │  │
│  │ │ • Escuela 3        (long click) │  │  │
│  │ └─────────────────────────────────┘  │  │
│  └──────────────────────────────────────┘  │
│                                             │
│  Vacío? → Mostrar "No hay escuelas"       │
│                                             │
└─────────────────────────────────────────────┘
```

---

## 📊 Dependencias del Proyecto

```
AndroidStudio
    │
    ├─ Android SDK (API 24+)
    │   ├─ AppCompat (1.7.1)
    │   ├─ Material Design (1.13.0)
    │   ├─ Activity (1.12.0)
    │   ├─ ConstraintLayout (2.2.1)
    │   ├─ RecyclerView (1.4.0)
    │   └─ Lifecycle (2.8.0)
    │
    └─ Java 11
        ├─ SQLite (Nativo)
        ├─ Reflection (Nativo)
        └─ Serialization (Nativo)
```

---

## 🔗 Relaciones entre Clases

```
MainActivity
    │
    ├─ SchoolDAO (consultas)
    │   └─ DatabaseHelper
    │       └─ SQLite
    │
    ├─ SchoolAdapter
    │   ├─ School (models)
    │   └─ SchoolViewHolder
    │
    └─ Intent → AddSchoolActivity, TeachersListActivity

AddSchoolActivity
    │
    ├─ ValidationHelper (validar)
    ├─ SchoolDAO (guardar)
    └─ Intent → MainActivity

TeachersListActivity
    │
    ├─ TeacherDAO (consultas)
    ├─ TeacherAdapter
    │   └─ Teacher (models)
    │
    └─ Intent → AddTeacherActivity, TeacherDetailsActivity

TeacherDetailsActivity
    │
    ├─ TeacherDAO
    ├─ ResourceDAO
    │
    └─ Intent → AddMovementActivity, MovementsHistoryActivity

AddMovementActivity
    │
    ├─ TeacherDAO
    ├─ ResourceDAO
    ├─ MovementDAO
    ├─ ImageUtil (foto)
    ├─ ValidationHelper
    ├─ Constants
    │
    └─ Intent → Cámara, Galería

MovementsHistoryActivity
    │
    ├─ MovementDAO
    ├─ MovementAdapter
    │   └─ Movement (models)
    │
    └─ Intent → AddMovementActivity
```

---

## 📈 Matriz de Responsabilidades

```
┌────────────────────┬──────────┬────────┬──────────┬─────────┐
│ Componente         │ Modelos  │ BD     │ UI       │ Util    │
├────────────────────┼──────────┼────────┼──────────┼─────────┤
│ MainActivity       │          │   ✓    │    ✓     │         │
│ AddSchoolActivity  │    ✓     │   ✓    │    ✓     │    ✓    │
│ TeachersListAct    │          │   ✓    │    ✓     │         │
│ AddTeacherActivity │    ✓     │   ✓    │    ✓     │    ✓    │
│ TeacherDetailsAct  │    ✓     │   ✓    │    ✓     │         │
│ AddMovementActivity│    ✓     │   ✓    │    ✓     │    ✓    │
│ MovementsHistAct   │    ✓     │   ✓    │    ✓     │         │
├────────────────────┼──────────┼────────┼──────────┼─────────┤
│ SchoolDAO          │          │   ✓    │          │         │
│ TeacherDAO         │          │   ✓    │          │         │
│ ResourceDAO        │          │   ✓    │          │         │
│ MovementDAO        │          │   ✓    │          │         │
│ DatabaseHelper     │          │   ✓    │          │         │
├────────────────────┼──────────┼────────┼──────────┼─────────┤
│ School             │    ✓     │        │          │         │
│ Teacher            │    ✓     │        │          │         │
│ Resource           │    ✓     │        │          │         │
│ Movement           │    ✓     │        │          │         │
├────────────────────┼──────────┼────────┼──────────┼─────────┤
│ ValidationHelper   │          │        │          │    ✓    │
│ DateTimeUtil       │          │        │          │    ✓    │
│ ImageUtil          │          │        │          │    ✓    │
│ Constants          │          │        │          │    ✓    │
└────────────────────┴──────────┴────────┴──────────┴─────────┘
```

---

## 🎯 Matriz de Funcionalidades

```
┌──────────────────┬───────┬────────┬──────────┬──────────┐
│ Funcionalidad    │ Crear │ Leer   │ Actualiz │ Eliminar │
├──────────────────┼───────┼────────┼──────────┼──────────┤
│ Escuelas         │  ✓    │   ✓    │    ✓     │    ✓     │
│ Maestros         │  ✓    │   ✓    │    ✓     │    ✓     │
│ Recursos         │  ✓    │   ✓    │    ✓     │    ✓     │
│ Movimientos      │  ✓    │   ✓    │    ✓     │    ✓     │
│ Fotos            │  ✓    │   ✓    │    ✗     │    ✓     │
│ Validaciones     │  ✓    │   -    │    -     │    -     │
│ Permisos         │  ✓    │   -    │    -     │    -     │
│ Navegación       │  -    │   ✓    │    -     │    -     │
└──────────────────┴───────┴────────┴──────────┴──────────┘
```

---

## 📊 Resumen Visual

```
╔════════════════════════════════════════════════════════════╗
║           ARQUITECTURA DEL PROYECTO                        ║
╠════════════════════════════════════════════════════════════╣
║                                                            ║
║  PRESENTATION LAYER (UI)                                  ║
║  ├─ 7 Activities                                          ║
║  ├─ 3 Adapters                                           ║
║  └─ 11 Layouts                                           ║
║                         ↓                                  ║
║  BUSINESS LOGIC (Controllers)                             ║
║  ├─ Validations                                          ║
║  ├─ Utilities                                            ║
║  └─ Event Handlers                                       ║
║                         ↓                                  ║
║  DATA ACCESS LAYER (DAOs)                                │
║  ├─ SchoolDAO                                            ║
║  ├─ TeacherDAO                                           ║
║  ├─ ResourceDAO                                          ║
║  └─ MovementDAO                                          ║
║                         ↓                                  ║
║  DATABASE LAYER                                           ║
║  ├─ DatabaseHelper (SQLiteOpenHelper)                    ║
║  ├─ 4 Tables                                             ║
║  └─ 3 Foreign Keys                                       ║
║                         ↓                                  ║
║  STORAGE                                                  ║
║  ├─ SQLite Database                                      ║
║  └─ Image Files                                          ║
║                                                            ║
╚════════════════════════════════════════════════════════════╝
```

---

¡Este mapa visual ayuda a entender la estructura completa del proyecto!

