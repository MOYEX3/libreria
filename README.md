# Gestión de Recursos Escolar

Una aplicación móvil Android completa para gestionar recursos (valijas y gratuidad) en múltiples escuelas.

## 🎯 Características

- **Gestión de Escuelas**: Crear, editar y eliminar escuelas
- **Gestión de Maestros**: Registrar maestros por escuela y nivel educativo
- **Control de Recursos**: Mantener cantidades actualizadas de valija y gratuidad
- **Historial de Movimientos**: Registro completo de entradas y salidas
- **Evidencia Fotográfica**: Captura o selección de fotos para cada movimiento
- **Base de Datos Local**: SQLite para almacenamiento offline
- **Interfaz Intuitiva**: RecyclerViews y navegación clara

## 📦 Estructura del Proyecto

```
app/src/main/
├── java/com/example/libreria0_0/
│   ├── MainActivity.java                    # Pantalla principal (Lista de escuelas)
│   ├── models/
│   │   ├── School.java                     # Modelo de Escuela
│   │   ├── Teacher.java                    # Modelo de Maestro
│   │   ├── Resource.java                   # Modelo de Recurso
│   │   └── Movement.java                   # Modelo de Movimiento
│   ├── database/
│   │   ├── DatabaseHelper.java             # SQLiteOpenHelper
│   │   ├── SchoolDAO.java                  # Operaciones CRUD para Escuelas
│   │   ├── TeacherDAO.java                 # Operaciones CRUD para Maestros
│   │   ├── ResourceDAO.java                # Operaciones CRUD para Recursos
│   │   └── MovementDAO.java                # Operaciones CRUD para Movimientos
│   ├── activities/
│   │   ├── AddSchoolActivity.java          # Agregar/Editar Escuela
│   │   ├── TeachersListActivity.java       # Lista de Maestros
│   │   ├── AddTeacherActivity.java         # Agregar/Editar Maestro
│   │   ├── TeacherDetailsActivity.java     # Detalles del Maestro
│   │   ├── AddMovementActivity.java        # Registrar Movimiento
│   │   └── MovementsHistoryActivity.java   # Historial de Movimientos
│   ├── adapters/
│   │   ├── SchoolAdapter.java              # Adapter para lista de escuelas
│   │   ├── TeacherAdapter.java             # Adapter para lista de maestros
│   │   └── MovementAdapter.java            # Adapter para historial de movimientos
│   └── utils/
│       ├── Constants.java                  # Constantes globales
│       ├── ValidationHelper.java           # Utilidades de validación
│       ├── DateTimeUtil.java               # Utilidades de fecha/hora
│       └── ImageUtil.java                  # Utilidades de manejo de imágenes
├── res/
│   ├── layout/
│   │   ├── activity_schools_list.xml       # Layout principal
│   │   ├── item_school.xml                 # Item de escuela en lista
│   │   ├── activity_add_school.xml         # Formulario de escuela
│   │   ├── activity_teachers_list.xml      # Lista de maestros
│   │   ├── item_teacher.xml                # Item de maestro en lista
│   │   ├── activity_add_teacher.xml        # Formulario de maestro
│   │   ├── activity_teacher_details.xml    # Detalles de maestro
│   │   ├── activity_add_movement.xml       # Formulario de movimiento
│   │   ├── activity_movements_history.xml  # Historial de movimientos
│   │   └── item_movement.xml               # Item de movimiento en lista
│   ├── values/
│   │   └── strings.xml                     # Strings localizados
│   └── xml/
│       └── file_paths.xml                  # Configuración de FileProvider
└── AndroidManifest.xml                     # Configuración de la aplicación
```

## 📊 Base de Datos

### Esquema de SQLite

#### Tabla: `schools`
```
- id (INTEGER, PK)
- name (TEXT, NOT NULL, UNIQUE)
```

#### Tabla: `teachers`
```
- id (INTEGER, PK)
- name (TEXT, NOT NULL)
- level (TEXT, NOT NULL) // "Párvulos" o "Primaria"
- school_id (INTEGER, FK -> schools.id)
```

#### Tabla: `resources`
```
- id (INTEGER, PK)
- teacher_id (INTEGER, FK -> teachers.id)
- type (TEXT, NOT NULL) // "Valija" o "Gratuidad"
- quantity (INTEGER, DEFAULT 0)
```

#### Tabla: `movements`
```
- id (INTEGER, PK)
- teacher_id (INTEGER, FK -> teachers.id)
- resource_type (TEXT, NOT NULL) // "Valija" o "Gratuidad"
- movement_type (TEXT, NOT NULL) // "Entrada" o "Salida"
- quantity (INTEGER, NOT NULL)
- description (TEXT)
- timestamp (INTEGER, NOT NULL)
- image_path (TEXT) // Ruta de la imagen
```

## 🚀 Instalación y Compilación

### Requisitos
- Android Studio 2023.1 o superior
- SDK Android 24 o superior
- Java 11 o superior

### Pasos de instalación

1. **Abrir el proyecto en Android Studio**
   ```bash
   # Desde Android Studio: File > Open > Seleccionar la carpeta del proyecto
   ```

2. **Sincronizar Gradle**
   - Android Studio debería sincronizar automáticamente
   - Si no, ejecutar: `File > Sync Now`

3. **Compilar el proyecto**
   ```bash
   # Desde Android Studio: Build > Make Project
   # O desde terminal:
   ./gradlew build
   ```

4. **Ejecutar en emulador**
   - Seleccionar un dispositivo virtual: `Tools > Device Manager`
   - O conectar un dispositivo Android físico
   - Presionar `Run` o ejecutar: `./gradlew installDebug`

## 📱 Uso de la Aplicación

### 1. Crear una Escuela
1. En pantalla principal, presionar "Agregar Escuela"
2. Ingresar nombre de la escuela (mínimo 3 caracteres)
3. Presionar "Guardar"

### 2. Crear un Maestro
1. Seleccionar una escuela (toque simple)
2. Presionar "Agregar Maestro"
3. Ingresar:
   - Nombre del maestro
   - Nivel (Párvulos o Primaria)
   - Cantidad inicial de Valija
   - Cantidad inicial de Gratuidad
4. Presionar "Guardar"

### 3. Ver Detalles del Maestro
1. En lista de maestros, seleccionar un maestro
2. Se abre pantalla con:
   - Información del maestro
   - Cantidades actuales de recursos
   - Botones para editar cantidades
   - Botón para registrar movimiento
   - Botón para ver historial

### 4. Registrar un Movimiento
1. Desde detalles del maestro, presionar "Registrar Movimiento"
2. O desde historial, presionar "Agregar Movimiento"
3. Seleccionar:
   - Maestro
   - Tipo de recurso (Valija o Gratuidad)
   - Tipo de movimiento (Entrada o Salida)
   - Cantidad
   - Descripción (opcional)
4. Opcionalmente, agregar foto:
   - "Tomar Foto": Abre la cámara
   - "Seleccionar Foto": Abre la galería
5. Presionar "Guardar"

### 5. Ver Historial de Movimientos
1. Desde detalles del maestro, presionar "Historial"
2. Se muestran todos los movimientos del maestro
3. Presión larga en un movimiento para eliminar
4. Toque simple para ver detalles

### 6. Editar o Eliminar
- **Editar Escuela/Maestro**: Presión larga en el ítem > Editar
- **Eliminar**: Presión larga en el ítem > Eliminar > Confirmar

## 🔒 Permisos Requeridos

La aplicación solicita los siguientes permisos:
- **CAMERA**: Tomar fotos de evidencia
- **READ_EXTERNAL_STORAGE**: Seleccionar fotos de galería
- **WRITE_EXTERNAL_STORAGE**: Guardar fotos de la cámara
- **ACCESS_MEDIA_LOCATION**: Acceso a información de ubicación de medios

## 🎨 Interfaz de Usuario

### Colores y Estilos
- Tema claro (Light) con Material Design
- Colores primarios definidos en `colors.xml`
- RecyclerViews con LinearLayout
- Botones grandes y accesibles
- Textos claros y legibles

### Pantallas Principales
1. **MainActivity**: Lista de escuelas
2. **TeachersListActivity**: Lista de maestros por escuela
3. **TeacherDetailsActivity**: Información detallada del maestro
4. **AddMovementActivity**: Formulario para registrar movimientos
5. **MovementsHistoryActivity**: Historial de movimientos

## 🛠️ Funciones de Utilidad

### ValidationHelper
- `isNotEmpty()`: Valida campos no vacíos
- `isValidSchoolName()`: Valida nombre de escuela
- `isValidTeacherName()`: Valida nombre de maestro
- `isValidQuantity()`: Valida cantidades
- `isValidInteger()`: Valida números enteros

### DateTimeUtil
- `formatDate()`: Formatea timestamp a fecha
- `formatDateTime()`: Formatea timestamp a fecha y hora
- `getTodayStartTimestamp()`: Inicio del día actual
- `getWeekStartTimestamp()`: Inicio de la semana
- `getMonthStartTimestamp()`: Inicio del mes

### ImageUtil
- `createImageFile()`: Crea archivo para imagen
- `saveBitmapToFile()`: Guarda bitmap en archivo
- `loadBitmapFromFile()`: Carga bitmap desde archivo
- `deleteImage()`: Elimina archivo de imagen
- `resizeBitmap()`: Redimensiona imágenes grandes

## 🔧 Configuración de Gradle

El proyecto usa:
- **RecyclerView**: Para listas eficientes
- **AppCompat**: Para compatibilidad con versiones antiguas
- **Material Design**: Para componentes modernos

## 📝 Notas Importantes

1. **Almacenamiento de Imágenes**
   - Las imágenes se guardan en el directorio `libreria_images` dentro de archivos externos de la app
   - Se eliminan automáticamente si desinstalamos la aplicación

2. **Transacciones de Base de Datos**
   - Todas las operaciones CRUD son seguras y manejadas correctamente
   - Se mantiene integridad referencial con claves foráneas

3. **Performance**
   - Las operaciones de BD se ejecutan en el hilo principal (para desarrollo)
   - En producción, considere usar AsyncTask o LiveData

4. **Escalabilidad**
   - Arquitectura preparada para agregar API REST
   - DAOs pueden ser reemplazados por Room en el futuro
   - Estructura modular facilita mantenimiento

## 🚀 Próximas Mejoras

- [ ] Agregar sincronización con servidor
- [ ] Exportar historial a PDF/CSV
- [ ] Gráficas de movimientos
- [ ] Búsqueda y filtros avanzados
- [ ] Notificaciones de bajo stock
- [ ] Modo offline mejorado
- [ ] Respaldo automático en la nube

## 📄 Licencia

Este proyecto es de uso libre para propósitos educativos.

## 👤 Autor

Generado por GitHub Copilot
Año: 2024

---

## 🤝 Soporte

Para reportar problemas o sugerencias, contacte al equipo de desarrollo.

