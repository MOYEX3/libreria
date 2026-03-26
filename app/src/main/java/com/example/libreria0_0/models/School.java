package com.example.libreria0_0.models;

/**
 * Modelo para representar una Escuela
 * Contiene la información básica de una escuela
 */
public class School {
    private int id;
    private String name;
    private double donacionActual;
    private double saldoDonacionAnterior;

    /**
     * Constructor vacío
     */
    public School() {
    }

    /**
     * Constructor con parámetros
     * @param id ID único de la escuela
     * @param name Nombre de la escuela
     */
    public School(int id, String name) {
        this.id = id;
        this.name = name;
        this.donacionActual = 0;
        this.saldoDonacionAnterior = 0;
    }

    /**
     * Constructor completo
     */
    public School(int id, String name, double donacionActual, double saldoDonacionAnterior) {
        this.id = id;
        this.name = name;
        this.donacionActual = donacionActual;
        this.saldoDonacionAnterior = saldoDonacionAnterior;
    }

    /**
     * Constructor sin ID (para nuevas escuelas)
     * @param name Nombre de la escuela
     */
    public School(String name) {
        this.name = name;
        this.donacionActual = 0;
        this.saldoDonacionAnterior = 0;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDonacionActual() {
        return donacionActual;
    }

    public void setDonacionActual(double donacionActual) {
        this.donacionActual = donacionActual;
    }

    public double getSaldoDonacionAnterior() {
        return saldoDonacionAnterior;
    }

    public void setSaldoDonacionAnterior(double saldoDonacionAnterior) {
        this.saldoDonacionAnterior = saldoDonacionAnterior;
    }

    public double getTotalDonacion() {
        return donacionActual + saldoDonacionAnterior;
    }

    @Override
    public String toString() {
        return "School{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

