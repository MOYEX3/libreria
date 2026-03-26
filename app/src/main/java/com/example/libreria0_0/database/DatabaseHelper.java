package com.example.libreria0_0.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * DatabaseHelper - Gestiona la creación y actualización de la base de datos SQLite
 * Define el esquema de todas las tablas necesarias para la aplicación
 */
public class DatabaseHelper extends SQLiteOpenHelper {

    // Información de la base de datos
    private static final String DATABASE_NAME = "libreria.db";
    private static final int DATABASE_VERSION = 2;

    // Nombre de tablas
    public static final String TABLE_SCHOOLS = "schools";
    public static final String TABLE_TEACHERS = "teachers";
    public static final String TABLE_RESOURCES = "resources";
    public static final String TABLE_MOVEMENTS = "movements";
    public static final String TABLE_COMPLEMENTO = "complemento";

    // Columnas de la tabla SCHOOLS
    public static final String SCHOOL_ID = "id";
    public static final String SCHOOL_NAME = "name";
    public static final String SCHOOL_DONACION_ACTUAL = "donacion_actual";
    public static final String SCHOOL_SALDO_DONACION_ANTERIOR = "saldo_donacion_anterior";

    // Columnas de la tabla TEACHERS
    public static final String TEACHER_ID = "id";
    public static final String TEACHER_NAME = "name";
    public static final String TEACHER_LEVEL = "level";
    public static final String TEACHER_SCHOOL_ID = "school_id";
    public static final String TEACHER_SALDO_VALIJA_ANTERIOR = "saldo_valija_anterior";
    public static final String TEACHER_SALDO_GRATUIDAD_ANTERIOR = "saldo_gratuidad_anterior";
    public static final String TEACHER_SALDO_UTILES_RESTANTE = "saldo_utiles_restante";

    // Columnas de la tabla RESOURCES
    public static final String RESOURCE_ID = "id";
    public static final String RESOURCE_TEACHER_ID = "teacher_id";
    public static final String RESOURCE_TYPE = "type";
    public static final String RESOURCE_QUANTITY = "quantity";
    public static final String RESOURCE_VALIJA_QUETZALES = "valija_quetzales";

    // Columnas de la tabla MOVEMENTS
    public static final String MOVEMENT_ID = "id";
    public static final String MOVEMENT_TEACHER_ID = "teacher_id";
    public static final String MOVEMENT_RESOURCE_TYPE = "resource_type";
    public static final String MOVEMENT_TYPE = "movement_type";
    public static final String MOVEMENT_QUANTITY = "quantity";
    public static final String MOVEMENT_DESCRIPTION = "description";
    public static final String MOVEMENT_TIMESTAMP = "timestamp";
    public static final String MOVEMENT_IMAGE_PATH = "image_path";
    public static final String MOVEMENT_PERSONA_RETIRA = "persona_que_retira";

    // Columnas de la tabla COMPLEMENTO
    public static final String COMPLEMENTO_ID = "id";
    public static final String COMPLEMENTO_ESCUELA_ID = "escuela_id";
    public static final String COMPLEMENTO_CANTIDAD_NIÑOS = "cantidad_niños";
    public static final String COMPLEMENTO_MONTO_POR_NIÑO = "monto_por_niño";
    public static final String COMPLEMENTO_TOTAL = "total";

    // SQL para crear tabla SCHOOLS
    private static final String CREATE_TABLE_SCHOOLS =
            "CREATE TABLE " + TABLE_SCHOOLS + " (" +
            SCHOOL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            SCHOOL_NAME + " TEXT NOT NULL UNIQUE, " +
            SCHOOL_DONACION_ACTUAL + " REAL NOT NULL DEFAULT 0, " +
            SCHOOL_SALDO_DONACION_ANTERIOR + " REAL NOT NULL DEFAULT 0);";

    // SQL para crear tabla TEACHERS
    private static final String CREATE_TABLE_TEACHERS =
            "CREATE TABLE " + TABLE_TEACHERS + " (" +
            TEACHER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            TEACHER_NAME + " TEXT NOT NULL, " +
            TEACHER_LEVEL + " TEXT NOT NULL, " +
            TEACHER_SCHOOL_ID + " INTEGER NOT NULL, " +
            TEACHER_SALDO_VALIJA_ANTERIOR + " REAL NOT NULL DEFAULT 0, " +
            TEACHER_SALDO_GRATUIDAD_ANTERIOR + " INTEGER NOT NULL DEFAULT 0, " +
            TEACHER_SALDO_UTILES_RESTANTE + " REAL NOT NULL DEFAULT 0, " +
            "FOREIGN KEY(" + TEACHER_SCHOOL_ID + ") REFERENCES " + TABLE_SCHOOLS + "(" + SCHOOL_ID + "));";

    // SQL para crear tabla RESOURCES
    private static final String CREATE_TABLE_RESOURCES =
            "CREATE TABLE " + TABLE_RESOURCES + " (" +
            RESOURCE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            RESOURCE_TEACHER_ID + " INTEGER NOT NULL, " +
            RESOURCE_TYPE + " TEXT NOT NULL, " +
            RESOURCE_QUANTITY + " INTEGER NOT NULL DEFAULT 0, " +
            RESOURCE_VALIJA_QUETZALES + " REAL NOT NULL DEFAULT 0, " +
            "FOREIGN KEY(" + RESOURCE_TEACHER_ID + ") REFERENCES " + TABLE_TEACHERS + "(" + TEACHER_ID + "));";

    // SQL para crear tabla MOVEMENTS
    private static final String CREATE_TABLE_MOVEMENTS =
            "CREATE TABLE " + TABLE_MOVEMENTS + " (" +
            MOVEMENT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            MOVEMENT_TEACHER_ID + " INTEGER NOT NULL, " +
            MOVEMENT_RESOURCE_TYPE + " TEXT NOT NULL, " +
            MOVEMENT_TYPE + " TEXT NOT NULL, " +
            MOVEMENT_QUANTITY + " INTEGER NOT NULL, " +
            MOVEMENT_DESCRIPTION + " TEXT, " +
            MOVEMENT_TIMESTAMP + " INTEGER NOT NULL, " +
            MOVEMENT_IMAGE_PATH + " TEXT, " +
            MOVEMENT_PERSONA_RETIRA + " TEXT NOT NULL DEFAULT '', " +
            "FOREIGN KEY(" + MOVEMENT_TEACHER_ID + ") REFERENCES " + TABLE_TEACHERS + "(" + TEACHER_ID + "));";

    // SQL para crear tabla COMPLEMENTO
    private static final String CREATE_TABLE_COMPLEMENTO =
            "CREATE TABLE " + TABLE_COMPLEMENTO + " (" +
            COMPLEMENTO_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COMPLEMENTO_ESCUELA_ID + " INTEGER NOT NULL UNIQUE, " +
            COMPLEMENTO_CANTIDAD_NIÑOS + " INTEGER NOT NULL DEFAULT 0, " +
            COMPLEMENTO_MONTO_POR_NIÑO + " REAL NOT NULL DEFAULT 0, " +
            COMPLEMENTO_TOTAL + " REAL NOT NULL DEFAULT 0, " +
            "FOREIGN KEY(" + COMPLEMENTO_ESCUELA_ID + ") REFERENCES " + TABLE_SCHOOLS + "(" + SCHOOL_ID + "));";

    /**
     * Constructor
     * @param context Contexto de la aplicación
     */
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    /**
     * Se llama cuando la base de datos se crea por primera vez
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Crear todas las tablas
        db.execSQL(CREATE_TABLE_SCHOOLS);
        db.execSQL(CREATE_TABLE_TEACHERS);
        db.execSQL(CREATE_TABLE_RESOURCES);
        db.execSQL(CREATE_TABLE_MOVEMENTS);
        db.execSQL(CREATE_TABLE_COMPLEMENTO);
    }

    /**
     * Se llama cuando la versión de la base de datos cambia
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Migración de versión 1 a 2: Agregar nuevas columnas
            try {
                // Agregar columnas a SCHOOLS
                db.execSQL("ALTER TABLE " + TABLE_SCHOOLS + " ADD COLUMN " + SCHOOL_DONACION_ACTUAL + " REAL NOT NULL DEFAULT 0;");
                db.execSQL("ALTER TABLE " + TABLE_SCHOOLS + " ADD COLUMN " + SCHOOL_SALDO_DONACION_ANTERIOR + " REAL NOT NULL DEFAULT 0;");
                
                // Agregar columnas a TEACHERS
                db.execSQL("ALTER TABLE " + TABLE_TEACHERS + " ADD COLUMN " + TEACHER_SALDO_VALIJA_ANTERIOR + " REAL NOT NULL DEFAULT 0;");
                db.execSQL("ALTER TABLE " + TABLE_TEACHERS + " ADD COLUMN " + TEACHER_SALDO_GRATUIDAD_ANTERIOR + " INTEGER NOT NULL DEFAULT 0;");
                db.execSQL("ALTER TABLE " + TABLE_TEACHERS + " ADD COLUMN " + TEACHER_SALDO_UTILES_RESTANTE + " REAL NOT NULL DEFAULT 0;");
                
                // Agregar columnas a RESOURCES
                db.execSQL("ALTER TABLE " + TABLE_RESOURCES + " ADD COLUMN " + RESOURCE_VALIJA_QUETZALES + " REAL NOT NULL DEFAULT 0;");
                
                // Agregar columna a MOVEMENTS
                db.execSQL("ALTER TABLE " + TABLE_MOVEMENTS + " ADD COLUMN " + MOVEMENT_PERSONA_RETIRA + " TEXT NOT NULL DEFAULT '';");
                
                // Crear tabla COMPLEMENTO
                db.execSQL(CREATE_TABLE_COMPLEMENTO);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Se llama cuando se abre la base de datos
     */
    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        // Habilitar soporte para claves foráneas
        if (!db.isReadOnly()) {
            db.execSQL("PRAGMA foreign_keys=ON;");
        }
    }
}

