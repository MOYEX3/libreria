package com.example.libreria0_0.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.libreria0_0.models.Complemento;

import java.util.ArrayList;
import java.util.List;

/**
 * ComplementoDAO - Gestiona las operaciones CRUD para la tabla de complemento
 */
public class ComplementoDAO {

    private DatabaseHelper dbHelper;

    /**
     * Constructor
     * @param dbHelper Instancia del DatabaseHelper
     */
    public ComplementoDAO(DatabaseHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    /**
     * Inserta un nuevo complemento
     * @param complemento Objeto Complemento a insertar
     * @return ID del complemento insertado, -1 si falló
     */
    public long insertComplemento(Complemento complemento) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COMPLEMENTO_ESCUELA_ID, complemento.getEscuelaId());
        values.put(DatabaseHelper.COMPLEMENTO_CANTIDAD_NIÑOS, complemento.getCantidadNiños());
        values.put(DatabaseHelper.COMPLEMENTO_MONTO_POR_NIÑO, complemento.getMontoPorNiño());
        values.put(DatabaseHelper.COMPLEMENTO_TOTAL, complemento.getTotal());

        long result = db.insert(DatabaseHelper.TABLE_COMPLEMENTO, null, values);
        db.close();
        return result;
    }

    /**
     * Actualiza un complemento existente
     * @param complemento Objeto Complemento con ID y datos actualizados
     * @return Número de filas afectadas
     */
    public int updateComplemento(Complemento complemento) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COMPLEMENTO_ESCUELA_ID, complemento.getEscuelaId());
        values.put(DatabaseHelper.COMPLEMENTO_CANTIDAD_NIÑOS, complemento.getCantidadNiños());
        values.put(DatabaseHelper.COMPLEMENTO_MONTO_POR_NIÑO, complemento.getMontoPorNiño());
        values.put(DatabaseHelper.COMPLEMENTO_TOTAL, complemento.getTotal());

        int result = db.update(
                DatabaseHelper.TABLE_COMPLEMENTO,
                values,
                DatabaseHelper.COMPLEMENTO_ID + " = ?",
                new String[]{String.valueOf(complemento.getId())}
        );
        db.close();
        return result;
    }

    /**
     * Elimina un complemento
     * @param complementoId ID del complemento a eliminar
     * @return Número de filas afectadas
     */
    public int deleteComplemento(int complementoId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(
                DatabaseHelper.TABLE_COMPLEMENTO,
                DatabaseHelper.COMPLEMENTO_ID + " = ?",
                new String[]{String.valueOf(complementoId)}
        );
        db.close();
        return result;
    }

    /**
     * Obtiene un complemento por su ID
     * @param complementoId ID del complemento
     * @return Objeto Complemento, o null si no existe
     */
    public Complemento getComplementoById(int complementoId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_COMPLEMENTO,
                null,
                DatabaseHelper.COMPLEMENTO_ID + " = ?",
                new String[]{String.valueOf(complementoId)},
                null,
                null,
                null
        );

        Complemento complemento = null;
        if (cursor.moveToFirst()) {
            complemento = new Complemento(
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_ESCUELA_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_CANTIDAD_NIÑOS)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_MONTO_POR_NIÑO))
            );
        }
        cursor.close();
        db.close();
        return complemento;
    }

    /**
     * Obtiene complemento por escuela
     * @param escuelaId ID de la escuela
     * @return Objeto Complemento, o null si no existe
     */
    public Complemento getComplementoByEscuela(int escuelaId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                DatabaseHelper.TABLE_COMPLEMENTO,
                null,
                DatabaseHelper.COMPLEMENTO_ESCUELA_ID + " = ?",
                new String[]{String.valueOf(escuelaId)},
                null,
                null,
                null
        );

        Complemento complemento = null;
        if (cursor.moveToFirst()) {
            complemento = new Complemento(
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_ESCUELA_ID)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_CANTIDAD_NIÑOS)),
                    cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_MONTO_POR_NIÑO))
            );
        }
        cursor.close();
        db.close();
        return complemento;
    }

    /**
     * Obtiene todos los complementos
     * @return Lista de todos los complementos
     */
    public List<Complemento> getAllComplementos() {
        List<Complemento> complementos = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(
                DatabaseHelper.TABLE_COMPLEMENTO,
                null,
                null,
                null,
                null,
                null,
                null
        );

        if (cursor.moveToFirst()) {
            do {
                Complemento complemento = new Complemento(
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_ESCUELA_ID)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_CANTIDAD_NIÑOS)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(DatabaseHelper.COMPLEMENTO_MONTO_POR_NIÑO))
                );
                complementos.add(complemento);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return complementos;
    }
}

