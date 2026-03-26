package com.example.libreria0_0.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.libreria0_0.models.Movement;

import java.util.ArrayList;
import java.util.List;

/**
 * MovementDAO - Gestiona las operaciones CRUD para la tabla de movimientos
 */
public class MovementDAO {

    private DatabaseHelper dbHelper;

    /**
     * Constructor
     * @param dbHelper Instancia del DatabaseHelper
     */
    public MovementDAO(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    /**
     * Inserta un nuevo movimiento
     * @param movement Objeto Movement a insertar
     * @return ID del movimiento insertado, -1 si falló
     */
    public long insertMovement(Movement movement) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.MOVEMENT_TEACHER_ID, movement.getTeacherId());
        values.put(DatabaseHelper.MOVEMENT_RESOURCE_TYPE, movement.getResourceType());
        values.put(DatabaseHelper.MOVEMENT_TYPE, movement.getMovementType());
        values.put(DatabaseHelper.MOVEMENT_QUANTITY, movement.getQuantity());
        values.put(DatabaseHelper.MOVEMENT_DESCRIPTION, movement.getDescription());
        values.put(DatabaseHelper.MOVEMENT_TIMESTAMP, movement.getTimestamp());
        values.put(DatabaseHelper.MOVEMENT_IMAGE_PATH, movement.getImagePath());
        values.put(DatabaseHelper.MOVEMENT_PERSONA_RETIRA, movement.getPersonaQueRetira());

        long result = db.insert(DatabaseHelper.TABLE_MOVEMENTS, null, values);
        db.close();
        return result;
    }

    /**
     * Actualiza un movimiento existente
     * @param movement Objeto Movement con ID y datos actualizados
     * @return Número de filas afectadas
     */
    public int updateMovement(Movement movement) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.MOVEMENT_TEACHER_ID, movement.getTeacherId());
        values.put(DatabaseHelper.MOVEMENT_RESOURCE_TYPE, movement.getResourceType());
        values.put(DatabaseHelper.MOVEMENT_TYPE, movement.getMovementType());
        values.put(DatabaseHelper.MOVEMENT_QUANTITY, movement.getQuantity());
        values.put(DatabaseHelper.MOVEMENT_DESCRIPTION, movement.getDescription());
        values.put(DatabaseHelper.MOVEMENT_TIMESTAMP, movement.getTimestamp());
        values.put(DatabaseHelper.MOVEMENT_IMAGE_PATH, movement.getImagePath());
        values.put(DatabaseHelper.MOVEMENT_PERSONA_RETIRA, movement.getPersonaQueRetira());

        int result = db.update(
                DatabaseHelper.TABLE_MOVEMENTS,
                values,
                DatabaseHelper.MOVEMENT_ID + " = ?",
                new String[]{String.valueOf(movement.getId())}
        );
        db.close();
        return result;
    }

    /**
     * Elimina un movimiento
     * @param movementId ID del movimiento a eliminar
     * @return Número de filas afectadas
     */
    public int deleteMovement(int movementId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(
                DatabaseHelper.TABLE_MOVEMENTS,
                DatabaseHelper.MOVEMENT_ID + " = ?",
                new String[]{String.valueOf(movementId)}
        );
        db.close();
        return result;
    }

    /**
     * Obtiene un movimiento por su ID
     * @param movementId ID del movimiento
     * @return Objeto Movement, o null si no existe
     */
    public Movement getMovementById(int movementId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_MOVEMENTS,
                null,
                DatabaseHelper.MOVEMENT_ID + " = ?",
                new String[]{String.valueOf(movementId)},
                null,
                null,
                null
        );

        Movement movement = null;
        if (cursor.moveToFirst()) {
            movement = new Movement(
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TEACHER_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_RESOURCE_TYPE)),
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TYPE)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_QUANTITY)),
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_DESCRIPTION)),
                    cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TIMESTAMP)),
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_IMAGE_PATH)),
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_PERSONA_RETIRA))
            );
        }
        cursor.close();
        db.close();
        return movement;
    }

    /**
     * Obtiene todos los movimientos de un maestro
     * @param teacherId ID del maestro
     * @return Lista de movimientos ordenada por fecha descendente
     */
    public List<Movement> getMovementsByTeacher(int teacherId) {
        List<Movement> movements = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_MOVEMENTS,
                null,
                DatabaseHelper.MOVEMENT_TEACHER_ID + " = ?",
                new String[]{String.valueOf(teacherId)},
                null,
                null,
                DatabaseHelper.MOVEMENT_TIMESTAMP + " DESC"
        );

        if (cursor.moveToFirst()) {
            do {
                Movement movement = new Movement(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_RESOURCE_TYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TYPE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_QUANTITY)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_DESCRIPTION)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TIMESTAMP)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_IMAGE_PATH)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_PERSONA_RETIRA))
                );
                movements.add(movement);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return movements;
    }

    /**
     * Obtiene movimientos de un maestro para un recurso específico
     * @param teacherId ID del maestro
     * @param resourceType Tipo de recurso
     * @return Lista de movimientos
     */
    public List<Movement> getMovementsByTeacherAndResource(int teacherId, String resourceType) {
        List<Movement> movements = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_MOVEMENTS,
                null,
                DatabaseHelper.MOVEMENT_TEACHER_ID + " = ? AND " + DatabaseHelper.MOVEMENT_RESOURCE_TYPE + " = ?",
                new String[]{String.valueOf(teacherId), resourceType},
                null,
                null,
                DatabaseHelper.MOVEMENT_TIMESTAMP + " DESC"
        );

        if (cursor.moveToFirst()) {
            do {
                Movement movement = new Movement(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_RESOURCE_TYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TYPE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_QUANTITY)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_DESCRIPTION)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TIMESTAMP)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_IMAGE_PATH)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_PERSONA_RETIRA))
                );
                movements.add(movement);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return movements;
    }

    /**
     * Obtiene movimientos en un rango de fechas
     * @param teacherId ID del maestro
     * @param startTimestamp Marca de tiempo inicial (inclusive)
     * @param endTimestamp Marca de tiempo final (inclusive)
     * @return Lista de movimientos en el rango
     */
    public List<Movement> getMovementsByTeacherAndDateRange(int teacherId, long startTimestamp, long endTimestamp) {
        List<Movement> movements = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_MOVEMENTS,
                null,
                DatabaseHelper.MOVEMENT_TEACHER_ID + " = ? AND " + DatabaseHelper.MOVEMENT_TIMESTAMP + " >= ? AND " + DatabaseHelper.MOVEMENT_TIMESTAMP + " <= ?",
                new String[]{String.valueOf(teacherId), String.valueOf(startTimestamp), String.valueOf(endTimestamp)},
                null,
                null,
                DatabaseHelper.MOVEMENT_TIMESTAMP + " DESC"
        );

        if (cursor.moveToFirst()) {
            do {
                Movement movement = new Movement(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_RESOURCE_TYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TYPE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_QUANTITY)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_DESCRIPTION)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TIMESTAMP)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_IMAGE_PATH)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_PERSONA_RETIRA))
                );
                movements.add(movement);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return movements;
    }

    /**
     * Obtiene todos los movimientos
     * @return Lista de todos los movimientos
     */
    public List<Movement> getAllMovements() {
        List<Movement> movements = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_MOVEMENTS,
                null,
                null,
                null,
                null,
                null,
                DatabaseHelper.MOVEMENT_TIMESTAMP + " DESC"
        );

        if (cursor.moveToFirst()) {
            do {
                Movement movement = new Movement(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_RESOURCE_TYPE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TYPE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_QUANTITY)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_DESCRIPTION)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_TIMESTAMP)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_IMAGE_PATH)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MOVEMENT_PERSONA_RETIRA))
                );
                movements.add(movement);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return movements;
    }

    /**
     * Obtiene el número total de movimientos de un maestro
     * @param teacherId ID del maestro
     * @return Cantidad de movimientos
     */
    public int getMovementCount(int teacherId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_MOVEMENTS + " WHERE " + DatabaseHelper.MOVEMENT_TEACHER_ID + " = ?",
                new String[]{String.valueOf(teacherId)}
        );
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        db.close();
        return count;
    }
}

