package com.example.libreria0_0.utils;

/**
 * Constants - Constantes globales de la aplicación
 */
public class Constants {

    // Tipos de recursos
    public static final String RESOURCE_TYPE_VALIJA = "Valija";
    public static final String RESOURCE_TYPE_GRATUITY = "Gratuidad";

    // Tipos de movimiento
    public static final String MOVEMENT_TYPE_ENTRY = "Entrada";
    public static final String MOVEMENT_TYPE_EXIT = "Salida";

    // Niveles educativos
    public static final String LEVEL_PARVULOS = "Párvulos";
    public static final String LEVEL_PRIMARIA = "Primaria";

    // Keys para Intent extras
    public static final String EXTRA_SCHOOL_ID = "school_id";
    public static final String EXTRA_SCHOOL_NAME = "school_name";
    public static final String EXTRA_TEACHER_ID = "teacher_id";
    public static final String EXTRA_TEACHER = "teacher";
    public static final String EXTRA_MOVEMENT_ID = "movement_id";
    public static final String EXTRA_RESOURCE_TYPE = "resource_type";

    // Request codes
    public static final int REQUEST_CODE_CAMERA = 100;
    public static final int REQUEST_CODE_GALLERY = 101;

    // Permission request codes
    public static final int PERMISSION_REQUEST_CAMERA = 200;
    public static final int PERMISSION_REQUEST_STORAGE = 201;

    // Valores por defecto
    public static final int DEFAULT_QUANTITY = 0;
    public static final String EMPTY_STRING = "";

    // Mensajes y etiquetas
    public static final String ERROR_EMPTY_FIELD = "Este campo no puede estar vacío";
    public static final String ERROR_INVALID_NAME = "El nombre debe tener entre 3 y 100 caracteres";
    public static final String ERROR_INVALID_QUANTITY = "La cantidad debe ser un número positivo";
    public static final String ERROR_SELECT_SCHOOL = "Debe seleccionar una escuela";
    public static final String ERROR_SELECT_LEVEL = "Debe seleccionar un nivel";
    public static final String SUCCESS_SAVED = "Datos guardados exitosamente";
    public static final String SUCCESS_DELETED = "Datos eliminados exitosamente";
    public static final String SUCCESS_UPDATED = "Datos actualizados exitosamente";
}

