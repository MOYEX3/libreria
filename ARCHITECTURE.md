# Arquitectura de la Aplicación - Gestión de Recursos Escolar

## 📐 Patrones de Arquitectura

### Patrón MVC (Model-View-Controller)

```
┌─────────────────────────────────────────────────────┐
│                   PRESENTATION                       │
│  (Actividades, Adaptadores, Layouts)                │
└──────────────────┬──────────────────────────────────┘
                   │
        ┌──────────┴──────────┐
        │                     │
┌───────▼──────┐     ┌────────▼──────┐
│ BUSINESS      │     │  DATABASE     │
│ LOGIC         │     │  PERSISTENCE  │
│ (Utilities)   │     │ (DAOs, SQLite)│
└───────┬──────┘     └────────┬──────┘
        │                     │
        └──────────┬──────────┘
                   │
        ┌──────────▼──────────┐
        │   MODELS/ENTITIES   │
        │ (POJO Classes)      │
        └─────────────────────┘
```

---

## 🗂️ Estructura de Paquetes

### `models/`
```
Contiene clases de datos (POJOs)
├── School.java
│   └── Propiedades: id, name
│
├── Teacher.java
│   └── Propiedades: id, name, level, schoolId
│
├── Resource.java
│   └── Propiedades: id, teacherId, type, quantity
│
└── Movement.java
    └── Propiedades: id, teacherId, resourceType, 
                     movementType, quantity, description,
                     timestamp, imagePath
```

### `database/`
```
Gestión de datos con SQLite
├── DatabaseHelper.java
│   ├── onCreate() - Crear tablas
│   ├── onUpgrade() - Migración de esquema
│   ├── onOpen() - Habilitar claves foráneas
│   └── Definiciones de tablas y columnas
│
├── SchoolDAO.java
│   ├── insertSchool()
│   ├── updateSchool()
│   ├── deleteSchool() - Cascada
│   ├── getSchoolById()
│   ├── getAllSchools()
│   └── getSchoolCount()
│
├── TeacherDAO.java
│   ├── insertTeacher()
│   ├── updateTeacher()
│   ├── deleteTeacher() - Cascada
│   ├── getTeacherById()
│   ├── getTeachersBySchool()
│   ├── getTeachersBySchoolAndLevel()
│   ├── getAllTeachers()
│   └── getTeacherCount()
│
├── ResourceDAO.java
│   ├── insertResource()
│   ├── updateResource()
│   ├── deleteResource()
│   ├── getResourceById()
│   ├── getResourcesByTeacher()
│   ├── getResourceByTeacherAndType()
│   ├── getAllResources()
│   ├── increaseQuantity()
│   └── decreaseQuantity()
│
└── MovementDAO.java
    ├── insertMovement()
    ├── updateMovement()
    ├── deleteMovement()
    ├── getMovementById()
    ├── getMovementsByTeacher()
    ├── getMovementsByTeacherAndResource()
    ├── getMovementsByTeacherAndDateRange()
    ├── getAllMovements()
    └── getMovementCount()
```

### `activities/`
```
Pantallas de la aplicación (Controllers)
├── MainActivity.java (≈ SchoolsListActivity)
│   ├── Mostrar lista de escuelas
│   ├── Crear escuela
│   ├── Editar escuela (long click)
│   ├── Eliminar escuela (long click)
│   └── Navegar a TeachersListActivity
│
├── AddSchoolActivity.java
│   ├── Formulario para crear/editar escuela
│   ├── Validar datos
│   └── Guardar en BD
│
├── TeachersListActivity.java
│   ├── Mostrar maestros de una escuela
│   ├── Crear maestro
│   ├── Editar maestro (long click)
│   ├── Eliminar maestro (long click)
│   └── Navegar a TeacherDetailsActivity
│
├── AddTeacherActivity.java
│   ├── Formulario para crear/editar maestro
│   ├── Seleccionar nivel (Párvulos/Primaria)
│   ├── Establecer cantidades iniciales
│   └── Crear recursos automáticamente
│
├── TeacherDetailsActivity.java
│   ├── Mostrar detalles del maestro
│   ├── Mostrar cantidades de recursos
│   ├── Editar cantidades
│   ├── Botón para registrar movimiento
│   └── Botón para ver historial
│
├── AddMovementActivity.java
│   ├── Formulario para registrar movimiento
│   ├── Seleccionar maestro, recurso, tipo
│   ├── Ingresar cantidad y descripción
│   ├── Capturar/seleccionar foto
│   ├── Validar datos
│   └── Actualizar cantidades de recursos
│
└── MovementsHistoryActivity.java
    ├── Mostrar historial de movimientos
    ├── Ver detalles de movimiento
    ├── Eliminar movimiento (long click)
    └── Filtrar por maestro
```

### `adapters/`
```
Adaptadores para RecyclerViews
├── SchoolAdapter.java
│   ├── Bindear lista de escuelas
│   ├── Mostrar nombre en item_school.xml
│   ├── Manejar clicks simples y largos
│   └── OnSchoolClickListener interface
│
├── TeacherAdapter.java
│   ├── Bindear lista de maestros
│   ├── Mostrar nombre y nivel en item_teacher.xml
│   ├── Manejar clicks simples y largos
│   └── OnTeacherClickListener interface
│
└── MovementAdapter.java
    ├── Bindear lista de movimientos
    ├── Mostrar detalles en item_movement.xml
    ├── Mostrar thumbnail de foto si existe
    ├── Manejar clicks simples y largos
    └── OnMovementClickListener interface
```

### `utils/`
```
Utilidades y helpers
├── Constants.java
│   ├── Tipos de recursos (VALIJA, GRATUITY)
│   ├── Tipos de movimiento (ENTRY, EXIT)
│   ├── Niveles educativos (PARVULOS, PRIMARIA)
│   ├── Intent extra keys
│   ├── Request codes
│   ├── Mensajes de error/éxito
│   └── Valores por defecto
│
├── ValidationHelper.java
│   ├── isNotEmpty() - Validar no vacío
│   ├── isValidSchoolName() - 3-100 caracteres
│   ├── isValidTeacherName() - 3-100 caracteres
│   ├── isValidQuantity() - Número positivo
│   ├── isValidInteger() - Parse de integer
│   ├── isValidLevel() - Párvulos o Primaria
│   └── Otras validaciones...
│
├── DateTimeUtil.java
│   ├── formatDate(timestamp) - "dd/MM/yyyy"
│   ├── formatDateTime(timestamp) - "dd/MM/yyyy HH:mm"
│   ├── formatTime(timestamp) - "HH:mm"
│   ├── getTodayStartTimestamp()
│   ├── getWeekStartTimestamp()
│   ├── getMonthStartTimestamp()
│   └── Comparaciones y operaciones de fecha
│
└── ImageUtil.java
    ├── getImageDirectory() - Carpeta para imágenes
    ├── createImageFile() - Crear archivo con nombre único
    ├── saveBitmapToFile() - Guardar bitmap con compresión
    ├── loadBitmapFromFile() - Cargar bitmap
    ├── loadBitmapFromFileScaled() - Cargar redimensionado
    ├── resizeBitmap() - Redimensionar
    ├── deleteImage() - Eliminar archivo
    └── imageExists() - Verificar si existe
```

---

## 🔄 Flujo de Datos

### Creación de Escuela
```
AddSchoolActivity
    ↓
(Valida datos)
    ↓
SchoolDAO.insertSchool(School)
    ↓
DatabaseHelper.getWritableDatabase()
    ↓
SQLite INSERT
    ↓
MainActivity.onResume()
    ↓
SchoolDAO.getAllSchools()
    ↓
SchoolAdapter.updateList()
    ↓
RecyclerView.notifyDataSetChanged()
```

### Registro de Movimiento
```
AddMovementActivity
    ↓
(Valida datos, guarda foto si existe)
    ↓
MovementDAO.insertMovement(Movement)
    ↓
SQLite INSERT con ImagePath
    ↓
ResourceDAO.increaseQuantity() o decreaseQuantity()
    ↓
SQLite UPDATE de cantidad
    ↓
MovementsHistoryActivity.onResume()
    ↓
MovementDAO.getMovementsByTeacher()
    ↓
MovementAdapter.updateList()
    ↓
RecyclerView.notifyDataSetChanged()
```

---

## 📊 Diagrama de Base de Datos

```
┌─────────────────────┐
│     SCHOOLS         │
├─────────────────────┤
│ id (PK)             │ 1
│ name                │ ──┐
└─────────────────────┘   │
                          │ 1:N
                          │
┌─────────────────────┐   │
│     TEACHERS        │ ◄─┘
├─────────────────────┤
│ id (PK)             │ 1
│ name                │ ──┐
│ level               │   │ 1:N
│ school_id (FK) ─────┘   │
└─────────────────────┘    │
        ▲                   │
        │                   │
        │ 1:N               │
        │                   │
┌───────┴────────────┐     │
│   RESOURCES        │     │
├─────────────────┤ │     │
│ id (PK)         │ │     │
│ teacher_id (FK)─┘ │     │
│ type            │ │     │
│ quantity        │ │     │
└─────────────────┘ │     │
                    │
┌───────────────────┴─────┐
│     MOVEMENTS          │
├────────────────────────┤
│ id (PK)                │
│ teacher_id (FK) ◄──────┘
│ resource_type          │
│ movement_type          │
│ quantity               │
│ description            │
│ timestamp              │
│ image_path             │
└────────────────────────┘
```

---

## 🔐 Integridad de Datos

### Claves Foráneas (Foreign Keys)
- `teachers.school_id` → `schools.id`
- `resources.teacher_id` → `teachers.id`
- `movements.teacher_id` → `teachers.id`

### Cascada de Eliminación
```
Eliminar Escuela
    ↓
Eliminar todos los Maestros de esa Escuela
    ↓
Eliminar todos los Recursos de esos Maestros
    ↓
Eliminar todos los Movimientos de esos Maestros
```

---

## 📱 Flujo de Navegación

```
MainActivity
├─ [Crear Escuela] → AddSchoolActivity → vuelve a MainActivity
├─ [Seleccionar Escuela] → TeachersListActivity
│  ├─ [Crear Maestro] → AddTeacherActivity → vuelve a TeachersListActivity
│  ├─ [Seleccionar Maestro] → TeacherDetailsActivity
│  │  ├─ [Registrar Movimiento] → AddMovementActivity → vuelve a TeacherDetailsActivity
│  │  ├─ [Ver Historial] → MovementsHistoryActivity
│  │  │  └─ [Agregar Movimiento] → AddMovementActivity → vuelve a MovementsHistoryActivity
│  │  └─ [Editar Cantidades] → Dialog → vuelve a TeacherDetailsActivity
│  └─ [Long Click] → Menu (Editar/Eliminar)
└─ [Long Click] → Menu (Editar/Eliminar)
```

---

## ⚙️ Flujo de Permisos

```
AddMovementActivity
    ├─ [Tomar Foto]
    │  ├─ Verificar CAMERA permission
    │  ├─ Si no tiene → Solicitar con requestPermissions()
    │  └─ Intent(ACTION_IMAGE_CAPTURE)
    │
    └─ [Seleccionar Foto]
       ├─ Verificar READ_EXTERNAL_STORAGE permission
       ├─ Si no tiene → Solicitar con requestPermissions()
       └─ Intent(ACTION_PICK)

onRequestPermissionsResult()
    └─ Si permisos otorgados → ejecutar acción
```

---

## 💾 Ciclo de Vida de Datos

### En Memoria
```
Activity iniciada
    ↓
Cargar datos de BD (onResume)
    ↓
Mostrar en UI
    ↓
Usuario modifica datos
    ↓
Guardar en BD
    ↓
Actualizar UI
    ↓
Activity pausada
```

### En SQLite
```
App instalada
    ↓
DatabaseHelper.onCreate()
    ↓
Crear tablas
    ↓
Usuario crea datos
    ↓
INSERT/UPDATE/DELETE
    ↓
Datos persisten
    ↓
App desinstalada
    ↓
Base de datos se elimina
```

---

## 🔍 Consideraciones de Performance

### Optimizaciones Actuales
- RecyclerView con LinearLayoutManager
- DAOs reutilizan DatabaseHelper
- Caché de bitmap redimensionadas
- Compresión JPEG de imágenes

### Mejoras Futuras
- Room Database (mejor que SQLiteOpenHelper)
- LiveData para reactive updates
- ViewModel para lifecycle awareness
- Coroutines para operaciones de BD
- Paging para listas muy largas

---

## 🧪 Testabilidad

### Estructura Preparada Para Tests

**Unitarios (JUnit)**
```java
class ValidationHelperTest {
    @Test
    public void testIsValidSchoolName() { ... }
}

class DateTimeUtilTest {
    @Test
    public void testFormatDate() { ... }
}
```

**Instrumentados (Espresso)**
```java
class MainActivityTest {
    @Test
    public void testSchoolCreation() { ... }
}
```

---

Este documento cubre la arquitectura completa de la aplicación y puede ser actualizado a medida que el proyecto evoluciona.

