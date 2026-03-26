package com.example.libreria0_0.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * ImageUtil - Utilidades para manejo de imágenes
 */
public class ImageUtil {

    private static final String IMAGE_DIRECTORY = "libreria_images";
    private static final String IMAGE_FORMAT = "JPEG";
    private static final int COMPRESSION_QUALITY = 80;
    private static final int MAX_IMAGE_WIDTH = 1024;
    private static final int MAX_IMAGE_HEIGHT = 768;

    /**
     * Obtiene el directorio para guardar imágenes
     * @param context Contexto de la aplicación
     * @return Directorio para imágenes
     */
    public static File getImageDirectory(Context context) {
        File mediaDir = new File(context.getExternalFilesDir(null), IMAGE_DIRECTORY);
        if (!mediaDir.exists()) {
            mediaDir.mkdirs();
        }
        return mediaDir;
    }

    /**
     * Crea un archivo de imagen con nombre único basado en timestamp
     * @param context Contexto de la aplicación
     * @return Archivo creado o null si falla
     */
    public static File createImageFile(Context context) {
        try {
            File imageDir = getImageDirectory(context);
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
            String imageName = "IMG_" + timeStamp + ".jpg";
            return new File(imageDir, imageName);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Guarda una bitmap en un archivo
     * @param bitmap Bitmap a guardar
     * @param imageFile Archivo destino
     * @return true si se guardó exitosamente
     */
    public static boolean saveBitmapToFile(Bitmap bitmap, File imageFile) {
        try {
            // Redimensionar si es necesario
            Bitmap resizedBitmap = resizeBitmap(bitmap);

            FileOutputStream fos = new FileOutputStream(imageFile);
            resizedBitmap.compress(Bitmap.CompressFormat.JPEG, COMPRESSION_QUALITY, fos);
            fos.close();

            // Liberar memoria
            if (resizedBitmap != bitmap) {
                resizedBitmap.recycle();
            }

            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Redimensiona un bitmap si es muy grande
     * @param bitmap Bitmap original
     * @return Bitmap redimensionado o el original si es pequeño
     */
    public static Bitmap resizeBitmap(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();

        if (width <= MAX_IMAGE_WIDTH && height <= MAX_IMAGE_HEIGHT) {
            return bitmap;
        }

        float ratio = (float) width / height;
        int newWidth = MAX_IMAGE_WIDTH;
        int newHeight = (int) (newWidth / ratio);

        if (newHeight > MAX_IMAGE_HEIGHT) {
            newHeight = MAX_IMAGE_HEIGHT;
            newWidth = (int) (newHeight * ratio);
        }

        return Bitmap.createScaledBitmap(bitmap, newWidth, newHeight, true);
    }

    /**
     * Carga una bitmap desde un archivo
     * @param filePath Ruta del archivo
     * @return Bitmap cargada o null si falla
     */
    public static Bitmap loadBitmapFromFile(String filePath) {
        try {
            return BitmapFactory.decodeFile(filePath);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Carga una bitmap redimensionada desde un archivo (para preview)
     * @param filePath Ruta del archivo
     * @param maxWidth Ancho máximo
     * @param maxHeight Alto máximo
     * @return Bitmap cargada o null si falla
     */
    public static Bitmap loadBitmapFromFileScaled(String filePath, int maxWidth, int maxHeight) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(filePath, options);

            int photoWidth = options.outWidth;
            int photoHeight = options.outHeight;

            int scaleFactor = 1;
            if (photoWidth > maxWidth || photoHeight > maxHeight) {
                scaleFactor = Math.max(photoWidth / maxWidth, photoHeight / maxHeight);
            }

            options.inJustDecodeBounds = false;
            options.inSampleSize = scaleFactor;

            return BitmapFactory.decodeFile(filePath, options);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Elimina un archivo de imagen
     * @param filePath Ruta del archivo
     * @return true si se eliminó exitosamente
     */
    public static boolean deleteImage(String filePath) {
        try {
            File file = new File(filePath);
            return file.delete();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Verifica si un archivo de imagen existe
     * @param filePath Ruta del archivo
     * @return true si existe
     */
    public static boolean imageExists(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return false;
        }
        File file = new File(filePath);
        return file.exists() && file.isFile();
    }
}

