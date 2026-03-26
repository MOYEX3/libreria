# 📱 Guía de Uso - Gestión de Recursos Escolar

## 🎯 Pantalla Principal - Lista de Escuelas

**Acceso**: Se abre automáticamente al iniciar la aplicación

**Elementos**:
- 📝 Título: "Escuelas"
- ➕ Botón: "Agregar Escuela"
- 📋 RecyclerView: Lista de escuelas registradas
- ℹ️ Mensaje: "No hay escuelas registradas" (cuando está vacía)

**Acciones Disponibles**:

### Agregar Escuela
1. Toca el botón "Agregar Escuela"
2. Ingresa el nombre de la escuela (3-100 caracteres)
3. Toca "Guardar"
4. La escuela aparecerá en la lista

### Editar Escuela
1. Mantén presionada la escuela en la lista (long press)
2. Selecciona "Editar"
3. Modifica el nombre
4. Toca "Guardar"

### Eliminar Escuela
1. Mantén presionada la escuela en la lista
2. Selecciona "Eliminar"
3. Confirma la eliminación
4. ⚠️ Se eliminará la escuela y todos sus maestros y movimientos

### Ver Maestros de una Escuela
1. Toca la escuela en la lista (simple tap)
2. Se abrirá la pantalla de "Lista de Maestros"

---

## 👥 Pantalla - Lista de Maestros

**Acceso**: Desde la pantalla principal (toca una escuela)

**Información Mostrada**:
- Nombre de la escuela actual (en el título)
- ➕ Botón: "Agregar Maestro"
- 📋 RecyclerView: Lista de maestros de esa escuela
- 🔙 Botón: "Atrás"

**Acciones Disponibles**:

### Agregar Maestro
1. Toca "Agregar Maestro"
2. Completa los datos:
   - **Nombre**: 3-100 caracteres
   - **Nivel**: Selecciona "Párvulos" o "Primaria"
   - **Valija (opcional)**: Cantidad inicial
   - **Gratuidad (opcional)**: Cantidad inicial
3. Toca "Guardar"

### Editar Maestro
1. Mantén presionado el maestro
2. Selecciona "Editar"
3. Modifica el nombre o nivel
4. Toca "Guardar"

### Eliminar Maestro
1. Mantén presionado el maestro
2. Selecciona "Eliminar"
3. Confirma la eliminación
4. ⚠️ Se eliminará el maestro y todo su historial

### Ver Detalles del Maestro
1. Toca el maestro en la lista (simple tap)
2. Se abrirá la pantalla de "Detalles del Maestro"

---

## 📊 Pantalla - Detalles del Maestro

**Acceso**: Desde la lista de maestros (toca un maestro)

**Información Mostrada**:
- 👤 Nombre del maestro
- 📚 Nivel educativo
- **Valija**: 
  - Cantidad actual
  - ✏️ Botón para editar
- **Gratuidad**: 
  - Cantidad actual
  - ✏️ Botón para editar
- 📝 Botón: "Registrar Movimiento"
- 📜 Botón: "Ver Historial"

**Acciones Disponibles**:

### Editar Cantidad de Recurso
1. Toca el botón "Editar" bajo Valija o Gratuidad
2. Ingresa la nueva cantidad
3. Toca "Guardar"

### Registrar Movimiento
1. Toca "Registrar Movimiento"
2. Se abre la pantalla "Agregar Movimiento"

### Ver Historial de Movimientos
1. Toca "Ver Historial"
2. Se abre la pantalla "Historial de Movimientos"

---

## ➕ Pantalla - Agregar Movimiento

**Acceso**: Desde detalles del maestro

**Campos a Completar**:

1. **Maestro**: 
   - Spinner con lista de maestros
   - Se preselecciona si vienes de detalles

2. **Tipo de Recurso**:
   - Spinner: "Valija" o "Gratuidad"

3. **Tipo de Movimiento**:
   - Spinner: "Entrada" o "Salida"
   - Entrada: Suma a la cantidad actual
   - Salida: Resta de la cantidad actual

4. **Cantidad**:
   - Campo numérico
   - Debe ser mayor a 0

5. **Descripción** (opcional):
   - Campo de texto
   - Máximo 500 caracteres
   - Ejemplo: "Reposición de materiales"

6. **Foto** (opcional):
   - 📷 Botón: "Tomar Foto"
   - 🖼️ Botón: "Seleccionar de Galería"
   - ❌ Botón: "Eliminar Foto" (aparece después de seleccionar)

**Flujo de Foto**:

### Tomar Foto con Cámara
1. Toca "Tomar Foto"
2. Se abre la cámara
3. Toma la foto
4. La foto se muestra en vista previa
5. Aparecerá un botón para eliminarla si lo deseas

### Seleccionar de Galería
1. Toca "Seleccionar de Galería"
2. Se abre la galería
3. Selecciona una foto
4. La foto se muestra en vista previa

### Eliminar Foto
1. Toca "Eliminar Foto"
2. La foto se eliminará de la vista previa

**Guardar Movimiento**:
1. Completa los campos obligatorios
2. Toca "Guardar"
3. El movimiento se registra en la base de datos
4. Se actualiza automáticamente la cantidad del recurso

---

## 📜 Pantalla - Historial de Movimientos

**Acceso**: Desde detalles del maestro

**Información Mostrada**:
- Lista de todos los movimientos del maestro
- Ordenados por fecha más reciente primero

**Cada Movimiento Muestra**:
- 📦 Tipo de recurso (Valija/Gratuidad)
- ↕️ Tipo de movimiento (Entrada/Salida)
- 🔢 Cantidad
- 📅 Fecha y hora
- 📝 Descripción (si existe)
- 📷 Miniatura de foto (si existe)

**Acciones Disponibles**:

### Ver Detalles de Movimiento
1. Toca un movimiento
2. Se abre un diálogo con los detalles completos:
   - Recurso
   - Tipo de movimiento
   - Cantidad
   - Descripción
   - Si tiene evidencia fotográfica

### Eliminar Movimiento
1. Mantén presionado un movimiento
2. Se abre un diálogo de confirmación
3. Confirma la eliminación
4. ⚠️ Se eliminará el movimiento del historial

### Agregar Nuevo Movimiento
1. Toca el botón "Registrar Movimiento"
2. Se abre la pantalla "Agregar Movimiento"

---

## 🔒 Validaciones de Datos

La aplicación valida los datos antes de guardarlos:

| Campo | Validación |
|-------|-----------|
| **Nombre de Escuela** | 3-100 caracteres, obligatorio |
| **Nombre de Maestro** | 3-100 caracteres, obligatorio |
| **Nivel Educativo** | Debe seleccionar Párvulos o Primaria |
| **Cantidad de Recurso** | Número positivo, obligatorio |
| **Descripción** | Máximo 500 caracteres (opcional) |
| **Cantidad en Movimiento** | Número positivo, obligatorio |

**Ejemplo de Validación**:
- Si intentas crear una escuela con nombre vacío, verás: "Este campo no puede estar vacío"
- Si intentas registrar cantidad negativa, verás: "La cantidad debe ser un número positivo"

---

## 💾 Almacenamiento de Datos

La aplicación utiliza **SQLite** para almacenar los datos localmente.

**Ubicación de Base de Datos**:
```
/data/data/com.example.libreria0_0/databases/libreria.db
```

**Ubicación de Imágenes**:
```
/data/data/com.example.libreria0_0/files/libreria_images/
```

**Características**:
- ✅ Los datos se guardan automáticamente
- ✅ Los datos persisten incluso si cierras la aplicación
- ✅ No requiere conexión a internet
- ✅ Las imágenes se guardan con timestamp único

---

## ⚡ Consejos de Uso

1. **Backup de Datos**:
   - Extrae el archivo `libreria.db` periódicamente para backup
   - En Android Studio: Device File Explorer → `/data/data/com.example.libreria0_0/databases/`

2. **Fotografías**:
   - Las fotos son opcionales pero recomendadas para evidencia
   - Se comprimen automáticamente para ahorrar espacio

3. **Búsqueda**:
   - Para encontrar una escuela/maestro, desplázate en la lista
   - La lista está ordenada alfabéticamente

4. **Eliminación**:
   - Siempre se pide confirmación antes de eliminar
   - Las eliminaciones no son reversibles (verifica antes)

5. **Rendimiento**:
   - Si la aplicación se vuelve lenta, intenta:
     - Cerrar otras aplicaciones
     - Reiniciar la aplicación
     - Limpiar caché desde Ajustes → Aplicaciones

---

## 🚨 Mensaje de Error: Qué Significa

| Mensaje | Significado | Solución |
|---------|------------|----------|
| "Este campo no puede estar vacío" | Campo obligatorio sin completar | Completa el campo |
| "El nombre debe tener entre 3 y 100 caracteres" | Nombre muy corto o muy largo | Escribe 3-100 caracteres |
| "La cantidad debe ser un número positivo" | Cantidad inválida | Ingresa un número > 0 |
| "Debe seleccionar un maestro" | No hay maestro seleccionado | Selecciona un maestro del spinner |
| "Error al guardar" | Problema de base de datos | Intenta de nuevo o reinicia |

---

## ✅ Checklist de Uso Básico

- [ ] Crear una escuela
- [ ] Crear un maestro en esa escuela
- [ ] Asignar cantidades iniciales de valija y gratuidad
- [ ] Registrar un movimiento de entrada
- [ ] Registrar un movimiento de salida
- [ ] Tomar o seleccionar foto para un movimiento
- [ ] Ver historial de movimientos
- [ ] Editar cantidad de recurso
- [ ] Editar información de maestro
- [ ] Eliminar un movimiento

---

**Versión**: 1.0
**Última actualización**: 2024


