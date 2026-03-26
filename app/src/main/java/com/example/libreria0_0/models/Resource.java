package com.example.libreria0_0.models;

/**
 * Modelo para representar un Recurso
 * Representa la cantidad de un tipo de recurso (Valija o Gratuidad) asignado a un maestro
 */
public class Resource {
    public static final String TYPE_VALIJA = "Valija";
    public static final String TYPE_GRATUITY = "Gratuidad";

    private int id;
    private int teacherId;
    private String type; // "Valija" o "Gratuidad"
    private int quantity;
    private double valijaQuetzales; // Valija en Quetzales

    /**
     * Constructor vacío
     */
    public Resource() {
    }

    /**
     * Constructor con parámetros
     * @param id ID único del recurso
     * @param teacherId ID del maestro asociado
     * @param type Tipo de recurso (Valija o Gratuidad)
     * @param quantity Cantidad disponible
     */
    public Resource(int id, int teacherId, String type, int quantity) {
        this.id = id;
        this.teacherId = teacherId;
        this.type = type;
        this.quantity = quantity;
        this.valijaQuetzales = 0;
    }

    /**
     * Constructor completo
     */
    public Resource(int id, int teacherId, String type, int quantity, double valijaQuetzales) {
        this.id = id;
        this.teacherId = teacherId;
        this.type = type;
        this.quantity = quantity;
        this.valijaQuetzales = valijaQuetzales;
    }

    /**
     * Constructor sin ID (para nuevos recursos)
     * @param teacherId ID del maestro
     * @param type Tipo de recurso
     * @param quantity Cantidad
     */
    public Resource(int teacherId, String type, int quantity) {
        this.teacherId = teacherId;
        this.type = type;
        this.quantity = quantity;
        this.valijaQuetzales = 0;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getValijaQuetzales() {
        return valijaQuetzales;
    }

    public void setValijaQuetzales(double valijaQuetzales) {
        this.valijaQuetzales = valijaQuetzales;
    }

    @Override
    public String toString() {
        return "Resource{" +
                "id=" + id +
                ", teacherId=" + teacherId +
                ", type='" + type + '\'' +
                ", quantity=" + quantity +
                ", valijaQuetzales=" + valijaQuetzales +
                '}';
    }
}

