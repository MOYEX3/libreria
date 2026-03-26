# Guía de Pruebas - Gestión de Recursos Escolar

## Pruebas Funcionales

### 1. Creación de Escuelas ✓

**Caso de Prueba 1.1**: Crear una escuela válida
1. Abrir la app (MainActivity)
2. Presionar "Agregar Escuela"
3. Ingresar nombre: "Escuela Primaria López"
4. Presionar "Guardar"
5. **Esperado**: Escuela aparece en la lista principal
6. **Validación**: Verificar en base de datos que se creó la escuela

**Caso de Prueba 1.2**: Validación de nombre corto
1. Presionar "Agregar Escuela"
2. Ingresar nombre: "Es" (menos de 3 caracteres)
3. Presionar "Guardar"
4. **Esperado**: Mostrar mensaje de error

**Caso de Prueba 1.3**: Editar escuela
1. Presión larga en una escuela existente
2. Seleccionar "Editar"
3. Cambiar nombre: "Escuela Primaria López - Sede 2"
4. Presionar "Guardar"
5. **Esperado**: Nombre actualizado en la lista

**Caso de Prueba 1.4**: Eliminar escuela
1. Presión larga en una escuela existente
2. Seleccionar "Eliminar"
3. Confirmar eliminación
4. **Esperado**: Escuela desaparece de la lista
5. **Validación**: Todos los maestros asociados también se eliminan

### 2. Gestión de Maestros ✓

**Caso de Prueba 2.1**: Crear maestro en una escuela
1. Seleccionar una escuela (toque simple)
2. Presionar "Agregar Maestro"
3. Ingresar:
   - Nombre: "Juan Pérez"
   - Nivel: "Párvulos"
   - Valija: 10
   - Gratuidad: 20
4. Presionar "Guardar"
5. **Esperado**: Maestro aparece en la lista con su nivel

**Caso de Prueba 2.2**: Crear maestro con cantidad cero
1. Agregar maestro con Valija: 0 y Gratuidad: 0
2. Presionar "Guardar"
3. Seleccionar el maestro creado
4. **Esperado**: Cantidades aparecen como 0

**Caso de Prueba 2.3**: Editar maestro
1. Presión larga en un maestro
2. Seleccionar "Editar"
3. Cambiar nombre: "Juan Carlos Pérez"
4. Presionar "Guardar"
5. **Esperado**: Cambio reflejado en la lista

**Caso de Prueba 2.4**: Validación de nombre de maestro
1. Intentar crear maestro con nombre vacío
2. **Esperado**: Mostrar error de validación

### 3. Control de Recursos ✓

**Caso de Prueba 3.1**: Ver cantidades de recursos
1. Seleccionar un maestro
2. **Esperado**: Ver cantidades actuales de Valija y Gratuidad

**Caso de Prueba 3.2**: Editar cantidad de Valija
1. Desde detalles del maestro, presionar botón editar Valija
2. Cambiar cantidad a 15
3. Presionar "Guardar"
4. **Esperado**: Cantidad actualizada inmediatamente

**Caso de Prueba 3.3**: Editar cantidad de Gratuidad
1. Desde detalles del maestro, presionar botón editar Gratuidad
2. Cambiar cantidad a 25
3. Presionar "Guardar"
4. **Esperado**: Cantidad actualizada inmediatamente

### 4. Movimientos y Historial ✓

**Caso de Prueba 4.1**: Registrar entrada de Valija
1. Desde detalles del maestro, presionar "Registrar Movimiento"
2. Seleccionar:
   - Maestro: (ya seleccionado)
   - Recurso: Valija
   - Tipo: Entrada
   - Cantidad: 5
   - Descripción: "Compra de materiales"
3. Presionar "Guardar"
4. **Esperado**: 
   - Movimiento se registra
   - Cantidad de Valija se incrementa en 5

**Caso de Prueba 4.2**: Registrar salida de Gratuidad
1. Desde detalles del maestro, presionar "Registrar Movimiento"
2. Seleccionar:
   - Maestro: (ya seleccionado)
   - Recurso: Gratuidad
   - Tipo: Salida
   - Cantidad: 10
   - Descripción: "Entrega a estudiantes"
3. Presionar "Guardar"
4. **Esperado**: 
   - Movimiento se registra
   - Cantidad de Gratuidad se decrementa en 10

**Caso de Prueba 4.3**: Capturar foto con cámara
1. Presionar "Registrar Movimiento"
2. Completar formulario
3. Presionar "Tomar Foto"
4. Aceptar permiso de cámara si se solicita
5. Tomar una foto
6. **Esperado**: Foto se muestra como preview
7. Presionar "Guardar"
8. **Esperado**: Movimiento guardado con evidencia fotográfica

**Caso de Prueba 4.4**: Seleccionar foto de galería
1. Presionar "Registrar Movimiento"
2. Completar formulario
3. Presionar "Seleccionar Foto"
4. Seleccionar una imagen de la galería
5. **Esperado**: Foto se muestra como preview
6. Presionar "Guardar"
7. **Esperado**: Movimiento guardado con foto de galería

**Caso de Prueba 4.5**: Eliminar foto
1. Agregar movimiento con foto
2. Presionar "Eliminar Foto"
3. **Esperado**: Preview desaparece
4. Guardar sin foto
5. **Esperado**: Movimiento se guarda sin imagen

**Caso de Prueba 4.6**: Ver historial
1. Desde detalles del maestro, presionar "Historial"
2. **Esperado**: Se muestran todos los movimientos en orden descendente (más recientes primero)

**Caso de Prueba 4.7**: Ver detalles de movimiento
1. En el historial, seleccionar un movimiento
2. **Esperado**: Se muestra diálogo con detalles completos

**Caso de Prueba 4.8**: Eliminar movimiento
1. En el historial, presión larga en un movimiento
2. Confirmar eliminación
3. **Esperado**: Movimiento desaparece de la lista

### 5. Validaciones ✓

**Caso de Prueba 5.1**: Campo obligatorio vacío
1. Intentar crear escuela sin nombre
2. **Esperado**: Mostrar error

**Caso de Prueba 5.2**: Cantidad inválida
1. Intentar crear movimiento con cantidad "abc"
2. **Esperado**: Mostrar error de validación

**Caso de Prueba 5.3**: Cantidad negativa
1. Intentar crear movimiento con cantidad "-5"
2. **Esperado**: Mostrar error

**Caso de Prueba 5.4**: Cantidad cero
1. Intentar crear movimiento con cantidad "0"
2. **Esperado**: Mostrar error (debe ser positivo)

### 6. Navegación y Flujo ✓

**Caso de Prueba 6.1**: Flujo completo
1. Crear Escuela
2. Crear Maestro
3. Ver detalles del maestro
4. Registrar movimiento
5. Ver historial
6. Volver a pantalla principal
7. **Esperado**: Navegación sin errores

**Caso de Prueba 6.2**: Botón Atrás
1. En cualquier pantalla, presionar "Atrás"
2. **Esperado**: Volver a pantalla anterior

**Caso de Prueba 6.3**: Recargar datos
1. Crear un recurso
2. Cambiar a otra pantalla
3. Volver
4. **Esperado**: Datos actualizados

## Pruebas de Base de Datos

### 7. Persistencia de Datos ✓

**Caso de Prueba 7.1**: Datos persisten después de cerrar
1. Crear escuela, maestro y movimiento
2. Cerrar la app completamente
3. Reabrirla
4. **Esperado**: Todos los datos están presentes

**Caso de Prueba 7.2**: Integridad referencial
1. Crear escuela con maestros
2. Eliminar la escuela
3. **Esperado**: Todos los maestros y sus movimientos se eliminan

**Caso de Prueba 7.3**: Actualización de cantidades
1. Registrar movimiento que incrementa Valija
2. Ver detalles del maestro
3. **Esperado**: Cantidad se actualiza inmediatamente

## Pruebas de Permisos

### 8. Manejo de Permisos ✓

**Caso de Prueba 8.1**: Permiso de cámara
1. Primero negar permiso de cámara
2. Intentar tomar foto
3. **Esperado**: Se solicita permiso de nuevo
4. Aceptar permiso
5. **Esperado**: Cámara funciona

**Caso de Prueba 8.2**: Permiso de galería
1. Primero negar permiso de almacenamiento
2. Intentar seleccionar foto de galería
3. **Esperado**: Se solicita permiso
4. Aceptar permiso
5. **Esperado**: Galería se abre

## Pruebas de Interfaz

### 9. Responsividad y Diseño ✓

**Caso de Prueba 9.1**: RecyclerView scroll
1. Crear múltiples escuelas (10+)
2. Desplazarse en la lista
3. **Esperado**: Desplazamiento suave sin lag

**Caso de Prueba 9.2**: Textos se muestran correctamente
1. Verificar que todos los textos se muestran en la pantalla
2. **Esperado**: Ningún texto truncado

**Caso de Prueba 9.3**: Botones son accesibles
1. Todos los botones deben tener tamaño mínimo de 48dp
2. **Esperado**: Fácil de tocar

## Notas de Prueba

- Todas las pruebas deben realizarse en Android 5.0 (API 21) o superior
- Pruebas recomendadas en emulador y dispositivo real
- Verificar con diferentes tamaños de pantalla si es posible
- Revisar logs en Android Studio para errores

## Checklist Final

- [ ] Todas las funciones principales funcionan
- [ ] No hay crashes ni ANRs
- [ ] Datos persisten correctamente
- [ ] Permisos se solicitan apropiadamente
- [ ] Interfaz es intuitiva y responsiva
- [ ] Validaciones funcionan como se esperaba
- [ ] Navegación es fluida
- [ ] Imágenes se guardan y cargan correctamente

