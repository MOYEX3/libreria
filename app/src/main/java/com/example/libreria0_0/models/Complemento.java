package com.example.libreria0_0.models;

/**
 * Modelo para representar Complemento
 * Gestiona cantidad de niños y monto por niño para calcular total de complemento por escuela
 */
public class Complemento {
    private int id;
    private int escuelaId;
    private int cantidadNiños;
    private double montoPorNiño;

    /**
     * Constructor vacío
     */
    public Complemento() {
    }

    /**
     * Constructor con parámetros
     * @param id ID único del complemento
     * @param escuelaId ID de la escuela
     * @param cantidadNiños Cantidad de niños
     * @param montoPorNiño Monto por cada niño
     */
    public Complemento(int id, int escuelaId, int cantidadNiños, double montoPorNiño) {
        this.id = id;
        this.escuelaId = escuelaId;
        this.cantidadNiños = cantidadNiños;
        this.montoPorNiño = montoPorNiño;
    }

    /**
     * Constructor sin ID (para nuevos complementos)
     */
    public Complemento(int escuelaId, int cantidadNiños, double montoPorNiño) {
        this.escuelaId = escuelaId;
        this.cantidadNiños = cantidadNiños;
        this.montoPorNiño = montoPorNiño;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEscuelaId() {
        return escuelaId;
    }

    public void setEscuelaId(int escuelaId) {
        this.escuelaId = escuelaId;
    }

    public int getCantidadNiños() {
        return cantidadNiños;
    }

    public void setCantidadNiños(int cantidadNiños) {
        this.cantidadNiños = cantidadNiños;
    }

    public double getMontoPorNiño() {
        return montoPorNiño;
    }

    public void setMontoPorNiño(double montoPorNiño) {
        this.montoPorNiño = montoPorNiño;
    }

    /**
     * Calcula el total del complemento
     * @return total = cantidadNiños * montoPorNiño
     */
    public double getTotal() {
        return cantidadNiños * montoPorNiño;
    }

    @Override
    public String toString() {
        return "Complemento{" +
                "id=" + id +
                ", escuelaId=" + escuelaId +
                ", cantidadNiños=" + cantidadNiños +
                ", montoPorNiño=" + montoPorNiño +
                ", total=" + getTotal() +
                '}';
    }
}

