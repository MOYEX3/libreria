package com.example.libreria0_0.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.libreria0_0.models.Resource;

import java.util.ArrayList;
import java.util.List;

/**
 * ResourceDAO - Gestiona las operaciones CRUD para la tabla de recursos
 */
public class ResourceDAO {

    private DatabaseHelper dbHelper;

    /**
     * Constructor
     * @param dbHelper Instancia del DatabaseHelper
     */
    public ResourceDAO(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    /**
     * Inserta un nuevo recurso
     * @param resource Objeto Resource a insertar
     * @return ID del recurso insertado, -1 si falló
     */
    public long insertResource(Resource resource) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.RESOURCE_TEACHER_ID, resource.getTeacherId());
        values.put(DatabaseHelper.RESOURCE_TYPE, resource.getType());
        values.put(DatabaseHelper.RESOURCE_QUANTITY, resource.getQuantity());
        values.put(DatabaseHelper.RESOURCE_VALIJA_QUETZALES, resource.getValijaQuetzales());

        long result = db.insert(DatabaseHelper.TABLE_RESOURCES, null, values);
        db.close();
        return result;
    }

    /**
     * Actualiza un recurso existente
     * @param resource Objeto Resource con ID y datos actualizados
     * @return Número de filas afectadas
     */
    public int updateResource(Resource resource) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.RESOURCE_QUANTITY, resource.getQuantity());
        values.put(DatabaseHelper.RESOURCE_VALIJA_QUETZALES, resource.getValijaQuetzales());

        int result = db.update(
                DatabaseHelper.TABLE_RESOURCES,
                values,
                DatabaseHelper.RESOURCE_ID + " = ?",
                new String[]{String.valueOf(resource.getId())}
        );
        db.close();
        return result;
    }

    /**
     * Elimina un recurso
     * @param resourceId ID del recurso a eliminar
     * @return Número de filas afectadas
     */
    public int deleteResource(int resourceId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(
                DatabaseHelper.TABLE_RESOURCES,
                DatabaseHelper.RESOURCE_ID + " = ?",
                new String[]{String.valueOf(resourceId)}
        );
        db.close();
        return result;
    }

    /**
     * Obtiene un recurso por su ID
     * @param resourceId ID del recurso
     * @return Objeto Resource, o null si no existe
     */
    public Resource getResourceById(int resourceId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_RESOURCES,
                null,
                DatabaseHelper.RESOURCE_ID + " = ?",
                new String[]{String.valueOf(resourceId)},
                null,
                null,
                null
        );

        Resource resource = null;
        if (cursor.moveToFirst()) {
            resource = new Resource(
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_TEACHER_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_TYPE)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_QUANTITY)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_VALIJA_QUETZALES))
            );
        }
        cursor.close();
        db.close();
        return resource;
    }

    /**
     * Obtiene todos los recursos de un maestro
     * @param teacherId ID del maestro
     * @return Lista de recursos
     */
    public List<Resource> getResourcesByTeacher(int teacherId) {
        List<Resource> resources = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_RESOURCES,
                null,
                DatabaseHelper.RESOURCE_TEACHER_ID + " = ?",
                new String[]{String.valueOf(teacherId)},
                null,
                null,
                DatabaseHelper.RESOURCE_TYPE + " ASC"
        );

        if (cursor.moveToFirst()) {
            do {
                Resource resource = new Resource(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_TYPE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_QUANTITY)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_VALIJA_QUETZALES))
                );
                resources.add(resource);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return resources;
    }

    /**
     * Obtiene un recurso específico de un maestro
     * @param teacherId ID del maestro
     * @param resourceType Tipo de recurso (Valija o Gratuidad)
     * @return Objeto Resource, o null si no existe
     */
    public Resource getResourceByTeacherAndType(int teacherId, String resourceType) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_RESOURCES,
                null,
                DatabaseHelper.RESOURCE_TEACHER_ID + " = ? AND " + DatabaseHelper.RESOURCE_TYPE + " = ?",
                new String[]{String.valueOf(teacherId), resourceType},
                null,
                null,
                null
        );

        Resource resource = null;
        if (cursor.moveToFirst()) {
            resource = new Resource(
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_TEACHER_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_TYPE)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_QUANTITY)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_VALIJA_QUETZALES))
            );
        }
        cursor.close();
        db.close();
        return resource;
    }

    /**
     * Obtiene todos los recursos
     * @return Lista de todos los recursos
     */
    public List<Resource> getAllResources() {
        List<Resource> resources = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_RESOURCES,
                null,
                null,
                null,
                null,
                null,
                null
        );

        if (cursor.moveToFirst()) {
            do {
                Resource resource = new Resource(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_TEACHER_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_TYPE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_QUANTITY)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.RESOURCE_VALIJA_QUETZALES))
                );
                resources.add(resource);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return resources;
    }

    /**
     * Incrementa la cantidad de un recurso
     * @param resourceId ID del recurso
     * @param amount Cantidad a incrementar
     * @return Número de filas afectadas
     */
    public int increaseQuantity(int resourceId, int amount) {
        Resource resource = getResourceById(resourceId);
        if (resource != null) {
            resource.setQuantity(resource.getQuantity() + amount);
            return updateResource(resource);
        }
        return 0;
    }

    /**
     * Decrementa la cantidad de un recurso
     * @param resourceId ID del recurso
     * @param amount Cantidad a decrementar
     * @return Número de filas afectadas
     */
    public int decreaseQuantity(int resourceId, int amount) {
        Resource resource = getResourceById(resourceId);
        if (resource != null) {
            int newQuantity = Math.max(0, resource.getQuantity() - amount);
            resource.setQuantity(newQuantity);
            return updateResource(resource);
        }
        return 0;
    }
}

