package com.example.libreria0_0.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 * DateTimeUtil - Utilidades para manejo de fechas y horas
 */
public class DateTimeUtil {

    private static final String DATE_FORMAT = "dd/MM/yyyy";
    private static final String DATE_TIME_FORMAT = "dd/MM/yyyy HH:mm";
    private static final String TIME_FORMAT = "HH:mm";

    /**
     * Formatea un timestamp a formato de fecha
     * @param timestamp Marca de tiempo en milisegundos
     * @return Fecha formateada como "dd/MM/yyyy"
     */
    public static String formatDate(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT, new Locale("es", "ES"));
        return sdf.format(new Date(timestamp));
    }

    /**
     * Formatea un timestamp a formato de fecha y hora
     * @param timestamp Marca de tiempo en milisegundos
     * @return Fecha y hora formateadas como "dd/MM/yyyy HH:mm"
     */
    public static String formatDateTime(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_FORMAT, new Locale("es", "ES"));
        return sdf.format(new Date(timestamp));
    }

    /**
     * Formatea un timestamp a formato de hora
     * @param timestamp Marca de tiempo en milisegundos
     * @return Hora formateada como "HH:mm"
     */
    public static String formatTime(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat(TIME_FORMAT, new Locale("es", "ES"));
        return sdf.format(new Date(timestamp));
    }

    /**
     * Obtiene el timestamp del inicio del día actual
     * @return Timestamp del inicio del día
     */
    public static long getTodayStartTimestamp() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }

    /**
     * Obtiene el timestamp del final del día actual
     * @return Timestamp del final del día
     */
    public static long getTodayEndTimestamp() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTimeInMillis();
    }

    /**
     * Obtiene el timestamp del inicio de la semana actual
     * @return Timestamp del inicio de la semana (lunes)
     */
    public static long getWeekStartTimestamp() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }

    /**
     * Obtiene el timestamp del final de la semana actual
     * @return Timestamp del final de la semana (domingo)
     */
    public static long getWeekEndTimestamp() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_WEEK, Calendar.SUNDAY);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTimeInMillis();
    }

    /**
     * Obtiene el timestamp del inicio del mes actual
     * @return Timestamp del inicio del mes
     */
    public static long getMonthStartTimestamp() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTimeInMillis();
    }

    /**
     * Obtiene el timestamp del final del mes actual
     * @return Timestamp del final del mes
     */
    public static long getMonthEndTimestamp() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTimeInMillis();
    }

    /**
     * Compara dos timestamps y retorna si la primera fecha es anterior a la segunda
     * @param timestamp1 Primera fecha
     * @param timestamp2 Segunda fecha
     * @return true si timestamp1 < timestamp2
     */
    public static boolean isBefore(long timestamp1, long timestamp2) {
        return timestamp1 < timestamp2;
    }

    /**
     * Compara dos timestamps y retorna si la primera fecha es posterior a la segunda
     * @param timestamp1 Primera fecha
     * @param timestamp2 Segunda fecha
     * @return true si timestamp1 > timestamp2
     */
    public static boolean isAfter(long timestamp1, long timestamp2) {
        return timestamp1 > timestamp2;
    }

    /**
     * Obtiene el timestamp actual
     * @return Timestamp actual en milisegundos
     */
    public static long getCurrentTimestamp() {
        return System.currentTimeMillis();
    }
}

