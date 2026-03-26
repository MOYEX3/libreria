package com.example.libreria0_0.utils;

/**
 * ValidationHelper - Utilidades para validación de datos
 */
public class ValidationHelper {

    /**
     * Valida si una cadena de texto no está vacía
     * @param text Texto a validar
     * @return true si el texto no está vacío
     */
    public static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }

    /**
     * Valida si una cadena de texto está vacía
     * @param text Texto a validar
     * @return true si el texto está vacío
     */
    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    /**
     * Valida si una cadena tiene una longitud mínima
     * @param text Texto a validar
     * @param minLength Longitud mínima
     * @return true si el texto cumple con la longitud mínima
     */
    public static boolean hasMinLength(String text, int minLength) {
        return isNotEmpty(text) && text.length() >= minLength;
    }

    /**
     * Valida si una cadena tiene una longitud máxima
     * @param text Texto a validar
     * @param maxLength Longitud máxima
     * @return true si el texto cumple con la longitud máxima
     */
    public static boolean hasMaxLength(String text, int maxLength) {
        return isEmpty(text) || text.length() <= maxLength;
    }

    /**
     * Valida si un número es válido y mayor a cero
     * @param value Número a validar
     * @return true si el número es mayor a cero
     */
    public static boolean isPositive(int value) {
        return value > 0;
    }

    /**
     * Valida si un número es válido y mayor o igual a cero
     * @param value Número a validar
     * @return true si el número es mayor o igual a cero
     */
    public static boolean isNonNegative(int value) {
        return value >= 0;
    }

    /**
     * Intenta parsear un string a entero
     * @param value String a parsear
     * @return Número parseado o -1 si falla
     */
    public static int parseInteger(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Valida si un string representa un número entero válido
     * @param value String a validar
     * @return true si es un número válido
     */
    public static boolean isValidInteger(String value) {
        try {
            Integer.parseInt(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Valida que el nombre de una escuela sea válido
     * @param schoolName Nombre de la escuela
     * @return true si es válido
     */
    public static boolean isValidSchoolName(String schoolName) {
        return hasMinLength(schoolName, 3) && hasMaxLength(schoolName, 100);
    }

    /**
     * Valida que el nombre de un maestro sea válido
     * @param teacherName Nombre del maestro
     * @return true si es válido
     */
    public static boolean isValidTeacherName(String teacherName) {
        return hasMinLength(teacherName, 3) && hasMaxLength(teacherName, 100);
    }

    /**
     * Valida que una descripción sea válida
     * @param description Descripción
     * @return true si es válido
     */
    public static boolean isValidDescription(String description) {
        return isEmpty(description) || hasMaxLength(description, 500);
    }

    /**
     * Valida que la cantidad sea válida
     * @param quantity Cantidad
     * @return true si es válido
     */
    public static boolean isValidQuantity(String quantity) {
        if (!isValidInteger(quantity)) {
            return false;
        }
        return isPositive(parseInteger(quantity));
    }

    /**
     * Valida que un nivel educativo sea válido
     * @param level Nivel a validar
     * @return true si es "Párvulos" o "Primaria"
     */
    public static boolean isValidLevel(String level) {
        return "Párvulos".equals(level) || "Primaria".equals(level);
    }
}

