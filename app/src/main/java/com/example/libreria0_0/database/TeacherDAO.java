package com.example.libreria0_0.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.libreria0_0.models.Teacher;

import java.util.ArrayList;
import java.util.List;

/**
 * TeacherDAO - Gestiona las operaciones CRUD para la tabla de maestros
 */
public class TeacherDAO {

    private DatabaseHelper dbHelper;

    /**
     * Constructor
     * @param dbHelper Instancia del DatabaseHelper
     */
    public TeacherDAO(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    /**
     * Inserta un nuevo maestro
     * @param teacher Objeto Teacher a insertar
     * @return ID del maestro insertado, -1 si falló
     */
    public long insertTeacher(Teacher teacher) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.TEACHER_NAME, teacher.getName());
        values.put(DatabaseHelper.TEACHER_LEVEL, teacher.getLevel());
        values.put(DatabaseHelper.TEACHER_SCHOOL_ID, teacher.getSchoolId());
        values.put(DatabaseHelper.TEACHER_SALDO_VALIJA_ANTERIOR, teacher.getSaldoValijaAnterior());
        values.put(DatabaseHelper.TEACHER_SALDO_GRATUIDAD_ANTERIOR, teacher.getSaldoGratuidadAnterior());
        values.put(DatabaseHelper.TEACHER_SALDO_UTILES_RESTANTE, teacher.getSaldoUtilesRestante());

        long result = db.insert(DatabaseHelper.TABLE_TEACHERS, null, values);
        db.close();
        return result;
    }

    /**
     * Actualiza un maestro existente
     * @param teacher Objeto Teacher con ID y datos actualizados
     * @return Número de filas afectadas
     */
    public int updateTeacher(Teacher teacher) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.TEACHER_NAME, teacher.getName());
        values.put(DatabaseHelper.TEACHER_LEVEL, teacher.getLevel());
        values.put(DatabaseHelper.TEACHER_SCHOOL_ID, teacher.getSchoolId());
        values.put(DatabaseHelper.TEACHER_SALDO_VALIJA_ANTERIOR, teacher.getSaldoValijaAnterior());
        values.put(DatabaseHelper.TEACHER_SALDO_GRATUIDAD_ANTERIOR, teacher.getSaldoGratuidadAnterior());
        values.put(DatabaseHelper.TEACHER_SALDO_UTILES_RESTANTE, teacher.getSaldoUtilesRestante());

        int result = db.update(
                DatabaseHelper.TABLE_TEACHERS,
                values,
                DatabaseHelper.TEACHER_ID + " = ?",
                new String[]{String.valueOf(teacher.getId())}
        );
        db.close();
        return result;
    }

    /**
     * Elimina un maestro y todos sus datos asociados
     * @param teacherId ID del maestro a eliminar
     * @return Número de filas afectadas
     */
    public int deleteTeacher(int teacherId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Eliminar movimientos del maestro
        db.delete(DatabaseHelper.TABLE_MOVEMENTS,
                DatabaseHelper.MOVEMENT_TEACHER_ID + " = ?",
                new String[]{String.valueOf(teacherId)});

        // Eliminar recursos del maestro
        db.delete(DatabaseHelper.TABLE_RESOURCES,
                DatabaseHelper.RESOURCE_TEACHER_ID + " = ?",
                new String[]{String.valueOf(teacherId)});

        // Eliminar al maestro
        int result = db.delete(
                DatabaseHelper.TABLE_TEACHERS,
                DatabaseHelper.TEACHER_ID + " = ?",
                new String[]{String.valueOf(teacherId)}
        );
        db.close();
        return result;
    }

    /**
     * Obtiene un maestro por su ID
     * @param teacherId ID del maestro
     * @return Objeto Teacher, o null si no existe
     */
    public Teacher getTeacherById(int teacherId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_TEACHERS,
                null,
                DatabaseHelper.TEACHER_ID + " = ?",
                new String[]{String.valueOf(teacherId)},
                null,
                null,
                null
        );

        Teacher teacher = null;
        if (cursor.moveToFirst()) {
            teacher = new Teacher(
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_NAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_LEVEL)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SCHOOL_ID)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_VALIJA_ANTERIOR)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_GRATUIDAD_ANTERIOR)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_UTILES_RESTANTE))
            );
        }
        cursor.close();
        db.close();
        return teacher;
    }

    /**
     * Obtiene todos los maestros de una escuela
     * @param schoolId ID de la escuela
     * @return Lista de maestros
     */
    public List<Teacher> getTeachersBySchool(int schoolId) {
        List<Teacher> teachers = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_TEACHERS,
                null,
                DatabaseHelper.TEACHER_SCHOOL_ID + " = ?",
                new String[]{String.valueOf(schoolId)},
                null,
                null,
                DatabaseHelper.TEACHER_NAME + " ASC"
        );

        if (cursor.moveToFirst()) {
            do {
                Teacher teacher = new Teacher(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_LEVEL)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SCHOOL_ID)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_VALIJA_ANTERIOR)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_GRATUIDAD_ANTERIOR)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_UTILES_RESTANTE))
                );
                teachers.add(teacher);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return teachers;
    }

    /**
     * Obtiene todos los maestros
     * @return Lista de todos los maestros
     */
    public List<Teacher> getAllTeachers() {
        List<Teacher> teachers = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_TEACHERS,
                null,
                null,
                null,
                null,
                null,
                DatabaseHelper.TEACHER_NAME + " ASC"
        );

        if (cursor.moveToFirst()) {
            do {
                Teacher teacher = new Teacher(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_LEVEL)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SCHOOL_ID)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_VALIJA_ANTERIOR)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_GRATUIDAD_ANTERIOR)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_UTILES_RESTANTE))
                );
                teachers.add(teacher);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return teachers;
    }

    /**
     * Obtiene maestros de una escuela filtrados por nivel
     * @param schoolId ID de la escuela
     * @param level Nivel educativo
     * @return Lista de maestros
     */
    public List<Teacher> getTeachersBySchoolAndLevel(int schoolId, String level) {
        List<Teacher> teachers = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_TEACHERS,
                null,
                DatabaseHelper.TEACHER_SCHOOL_ID + " = ? AND " + DatabaseHelper.TEACHER_LEVEL + " = ?",
                new String[]{String.valueOf(schoolId), level},
                null,
                null,
                DatabaseHelper.TEACHER_NAME + " ASC"
        );

        if (cursor.moveToFirst()) {
            do {
                Teacher teacher = new Teacher(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_LEVEL)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SCHOOL_ID)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_VALIJA_ANTERIOR)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_GRATUIDAD_ANTERIOR)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.TEACHER_SALDO_UTILES_RESTANTE))
                );
                teachers.add(teacher);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return teachers;
    }

    /**
     * Obtiene el número total de maestros
     * @return Cantidad de maestros
     */
    public int getTeacherCount() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_TEACHERS, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        db.close();
        return count;
    }
}

