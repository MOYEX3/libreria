package com.example.libreria0_0.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.libreria0_0.models.School;

import java.util.ArrayList;
import java.util.List;

/**
 * SchoolDAO - Gestiona las operaciones CRUD para la tabla de escuelas
 */
public class SchoolDAO {

    private DatabaseHelper dbHelper;

    /**
     * Constructor
     * @param dbHelper Instancia del DatabaseHelper
     */
    public SchoolDAO(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    /**
     * Inserta una nueva escuela
     * @param school Objeto School a insertar
     * @return ID de la escuela insertada, -1 si falló
     */
    public long insertSchool(School school) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.SCHOOL_NAME, school.getName());
        values.put(DatabaseHelper.SCHOOL_DONACION_ACTUAL, school.getDonacionActual());
        values.put(DatabaseHelper.SCHOOL_SALDO_DONACION_ANTERIOR, school.getSaldoDonacionAnterior());

        long result = db.insert(DatabaseHelper.TABLE_SCHOOLS, null, values);
        db.close();
        return result;
    }

    /**
     * Actualiza una escuela existente
     * @param school Objeto School con ID y datos actualizados
     * @return Número de filas afectadas
     */
    public int updateSchool(School school) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.SCHOOL_NAME, school.getName());
        values.put(DatabaseHelper.SCHOOL_DONACION_ACTUAL, school.getDonacionActual());
        values.put(DatabaseHelper.SCHOOL_SALDO_DONACION_ANTERIOR, school.getSaldoDonacionAnterior());

        int result = db.update(
                DatabaseHelper.TABLE_SCHOOLS,
                values,
                DatabaseHelper.SCHOOL_ID + " = ?",
                new String[]{String.valueOf(school.getId())}
        );
        db.close();
        return result;
    }

    /**
     * Elimina una escuela y todos sus datos asociados
     * @param schoolId ID de la escuela a eliminar
     * @return Número de filas afectadas
     */
    public int deleteSchool(int schoolId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Primero, eliminar todos los movimientos de los maestros de esta escuela
        db.delete(DatabaseHelper.TABLE_MOVEMENTS,
                "teacher_id IN (SELECT id FROM teachers WHERE school_id = ?)",
                new String[]{String.valueOf(schoolId)});

        // Eliminar recursos de maestros de esta escuela
        db.delete(DatabaseHelper.TABLE_RESOURCES,
                "teacher_id IN (SELECT id FROM teachers WHERE school_id = ?)",
                new String[]{String.valueOf(schoolId)});

        // Eliminar maestros de esta escuela
        db.delete(DatabaseHelper.TABLE_TEACHERS,
                DatabaseHelper.TEACHER_SCHOOL_ID + " = ?",
                new String[]{String.valueOf(schoolId)});

        // Finalmente, eliminar la escuela
        int result = db.delete(
                DatabaseHelper.TABLE_SCHOOLS,
                DatabaseHelper.SCHOOL_ID + " = ?",
                new String[]{String.valueOf(schoolId)}
        );
        db.close();
        return result;
    }

    /**
     * Obtiene una escuela por su ID
     * @param schoolId ID de la escuela
     * @return Objeto School, o null si no existe
     */
    public School getSchoolById(int schoolId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_SCHOOLS,
                null,
                DatabaseHelper.SCHOOL_ID + " = ?",
                new String[]{String.valueOf(schoolId)},
                null,
                null,
                null
        );

        School school = null;
        if (cursor.moveToFirst()) {
            school = new School(
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.SCHOOL_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.SCHOOL_NAME)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.SCHOOL_DONACION_ACTUAL)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.SCHOOL_SALDO_DONACION_ANTERIOR))
            );
        }
        cursor.close();
        db.close();
        return school;
    }

    /**
     * Obtiene todas las escuelas
     * @return Lista de escuelas
     */
    public List<School> getAllSchools() {
        List<School> schools = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_SCHOOLS,
                null,
                null,
                null,
                null,
                null,
                DatabaseHelper.SCHOOL_NAME + " ASC"
        );

        if (cursor.moveToFirst()) {
            do {
                School school = new School(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.SCHOOL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.SCHOOL_NAME)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.SCHOOL_DONACION_ACTUAL)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.SCHOOL_SALDO_DONACION_ANTERIOR))
                );
                schools.add(school);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return schools;
    }

    /**
     * Obtiene el número total de escuelas
     * @return Cantidad de escuelas
     */
    public int getSchoolCount() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_SCHOOLS, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        db.close();
        return count;
    }
}

