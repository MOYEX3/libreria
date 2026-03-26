package com.example.libreria0_0.models;

import java.io.Serializable;
import java.util.Date;

/**
 * Modelo para representar un Movimiento
 * Un movimiento registra entrada/salida de recursos con fecha, descripción y evidencia fotográfica
 */
public class Movement implements Serializable {
    public static final String TYPE_MOVEMENT_ENTRY = "Entrada";
    public static final String TYPE_MOVEMENT_EXIT = "Salida";
    public static final String RESOURCE_VALIJA = "Valija";
    public static final String RESOURCE_GRATUITY = "Gratuidad";

    private int id;
    private int teacherId;
    private String resourceType; // "Valija" o "Gratuidad"
    private String movementType; // "Entrada" o "Salida"
    private int quantity;
    private String description;
    private long timestamp; // Fecha/hora del movimiento
    private String imagePath; // Ruta de la imagen asociada
    private String personaQueRetira; // Persona que retira el recurso

    /**
     * Constructor vacío
     */
    public Movement() {
        this.timestamp = System.currentTimeMillis();
    }

    /**
     * Constructor con parámetros
     * @param id ID único del movimiento
     * @param teacherId ID del maestro
     * @param resourceType Tipo de recurso
     * @param movementType Tipo de movimiento (entrada/salida)
     * @param quantity Cantidad
     * @param description Descripción
     * @param timestamp Fecha/hora
     * @param imagePath Ruta de la imagen
     * @param personaQueRetira Persona que retira el recurso
     */
    public Movement(int id, int teacherId, String resourceType, String movementType,
                    int quantity, String description, long timestamp, String imagePath, String personaQueRetira) {
        this.id = id;
        this.teacherId = teacherId;
        this.resourceType = resourceType;
        this.movementType = movementType;
        this.quantity = quantity;
        this.description = description;
        this.timestamp = timestamp;
        this.imagePath = imagePath;
        this.personaQueRetira = personaQueRetira != null ? personaQueRetira : "";
    }

    /**
     * Constructor sin ID (para nuevos movimientos)
     */
    public Movement(int teacherId, String resourceType, String movementType,
                    int quantity, String description, String imagePath, String personaQueRetira) {
        this.teacherId = teacherId;
        this.resourceType = resourceType;
        this.movementType = movementType;
        this.quantity = quantity;
        this.description = description;
        this.timestamp = System.currentTimeMillis();
        this.imagePath = imagePath;
        this.personaQueRetira = personaQueRetira != null ? personaQueRetira : "";
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public String getMovementType() {
        return movementType;
    }

    public void setMovementType(String movementType) {
        this.movementType = movementType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public String getPersonaQueRetira() {
        return personaQueRetira;
    }

    public void setPersonaQueRetira(String personaQueRetira) {
        this.personaQueRetira = personaQueRetira != null ? personaQueRetira : "";
    }

    @Override
    public String toString() {
        return "Movement{" +
                "id=" + id +
                ", teacherId=" + teacherId +
                ", resourceType='" + resourceType + '\'' +
                ", movementType='" + movementType + '\'' +
                ", quantity=" + quantity +
                ", description='" + description + '\'' +
                ", timestamp=" + timestamp +
                ", imagePath='" + imagePath + '\'' +
                ", personaQueRetira='" + personaQueRetira + '\'' +
                '}';
    }
}

