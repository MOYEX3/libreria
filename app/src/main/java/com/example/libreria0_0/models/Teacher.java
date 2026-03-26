package com.example.libreria0_0.models;

/**
 * Modelo para representar un Maestro
 * Un maestro pertenece a una escuela específica y tiene un nivel educativo
 */
public class Teacher {
    public static final String LEVEL_PARVULOS = "Párvulos";
    public static final String LEVEL_PRIMARIA = "Primaria";

    private int id;
    private String name;
    private String level; // "Párvulos" o "Primaria"
    private int schoolId;
    private double saldoValijaAnterior;
    private int saldoGratuidadAnterior;
    private double saldoUtilesRestante;

    /**
     * Constructor vacío
     */
    public Teacher() {
    }

    /**
     * Constructor con parámetros
     * @param id ID único del maestro
     * @param name Nombre del maestro
     * @param level Nivel educativo (Párvulos o Primaria)
     * @param schoolId ID de la escuela asociada
     */
    public Teacher(int id, String name, String level, int schoolId) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.schoolId = schoolId;
        this.saldoValijaAnterior = 0;
        this.saldoGratuidadAnterior = 0;
        this.saldoUtilesRestante = 0;
    }

    /**
     * Constructor completo
     */
    public Teacher(int id, String name, String level, int schoolId, double saldoValijaAnterior, 
                   int saldoGratuidadAnterior, double saldoUtilesRestante) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.schoolId = schoolId;
        this.saldoValijaAnterior = saldoValijaAnterior;
        this.saldoGratuidadAnterior = saldoGratuidadAnterior;
        this.saldoUtilesRestante = saldoUtilesRestante;
    }

    /**
     * Constructor sin ID (para nuevos maestros)
     * @param name Nombre del maestro
     * @param level Nivel educativo
     * @param schoolId ID de la escuela
     */
    public Teacher(String name, String level, int schoolId) {
        this.name = name;
        this.level = level;
        this.schoolId = schoolId;
        this.saldoValijaAnterior = 0;
        this.saldoGratuidadAnterior = 0;
        this.saldoUtilesRestante = 0;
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

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public int getSchoolId() {
        return schoolId;
    }

    public void setSchoolId(int schoolId) {
        this.schoolId = schoolId;
    }

    public double getSaldoValijaAnterior() {
        return saldoValijaAnterior;
    }

    public void setSaldoValijaAnterior(double saldoValijaAnterior) {
        this.saldoValijaAnterior = saldoValijaAnterior;
    }

    public int getSaldoGratuidadAnterior() {
        return saldoGratuidadAnterior;
    }

    public void setSaldoGratuidadAnterior(int saldoGratuidadAnterior) {
        this.saldoGratuidadAnterior = saldoGratuidadAnterior;
    }

    public double getSaldoUtilesRestante() {
        return saldoUtilesRestante;
    }

    public void setSaldoUtilesRestante(double saldoUtilesRestante) {
        this.saldoUtilesRestante = saldoUtilesRestante;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", level='" + level + '\'' +
                ", schoolId=" + schoolId +
                '}';
    }
}

