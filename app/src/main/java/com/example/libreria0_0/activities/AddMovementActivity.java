package com.example.libreria0_0.activities;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.example.libreria0_0.R;
import com.example.libreria0_0.database.DatabaseHelper;
import com.example.libreria0_0.database.MovementDAO;
import com.example.libreria0_0.database.ResourceDAO;
import com.example.libreria0_0.database.TeacherDAO;
import com.example.libreria0_0.models.Movement;
import com.example.libreria0_0.models.Resource;
import com.example.libreria0_0.models.Teacher;
import com.example.libreria0_0.utils.Constants;
import com.example.libreria0_0.utils.ImageUtil;
import com.example.libreria0_0.utils.ValidationHelper;

import java.io.File;
import java.util.List;

/**
 * AddMovementActivity - Actividad para registrar movimientos de recursos
 */
public class AddMovementActivity extends AppCompatActivity {

    private Spinner teacherSpinner;
    private Spinner resourceSpinner;
    private Spinner movementTypeSpinner;
    private EditText quantityInput;
    private EditText descriptionInput;
    private EditText personaRetiraInput; // NUEVO - Campo para persona que retira
    private Button cameraButton;
    private Button galleryButton;
    private Button removePhotoButton;
    private Button saveButton;
    private Button cancelButton;
    private ImageView previewImage;

    private TeacherDAO teacherDAO;
    private ResourceDAO resourceDAO;
    private MovementDAO movementDAO;

    private List<Teacher> teacherList;
    private int selectedTeacherId = -1;
    private String selectedResourceType = Constants.RESOURCE_TYPE_VALIJA;
    private String imagePath = null;
    private File photoFile = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_movement);

        initializeViews();
        setupDatabase();
        setupSpinners();
        setupButtons();
        checkTeacherExtra();
    }

    /**
     * Inicializa las vistas
     */
    private void initializeViews() {
        teacherSpinner = findViewById(R.id.spinner_teacher);
        resourceSpinner = findViewById(R.id.spinner_resource);
        movementTypeSpinner = findViewById(R.id.spinner_movement_type);
        quantityInput = findViewById(R.id.input_quantity);
        descriptionInput = findViewById(R.id.input_description);
        personaRetiraInput = findViewById(R.id.input_persona_retira); // NUEVO
        cameraButton = findViewById(R.id.btn_camera);
        galleryButton = findViewById(R.id.btn_gallery);
        removePhotoButton = findViewById(R.id.btn_remove_photo);
        saveButton = findViewById(R.id.btn_save);
        cancelButton = findViewById(R.id.btn_cancel);
        previewImage = findViewById(R.id.preview_image);
    }

    /**
     * Configura la base de datos
     */
    private void setupDatabase() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        teacherDAO = new TeacherDAO(dbHelper);
        resourceDAO = new ResourceDAO(dbHelper);
        movementDAO = new MovementDAO(dbHelper);
    }

    /**
     * Configura los spinners
     */
    private void setupSpinners() {
        // Spinner de maestros
        teacherList = teacherDAO.getAllTeachers();
        String[] teacherNames = new String[teacherList.size()];
        for (int i = 0; i < teacherList.size(); i++) {
            teacherNames[i] = teacherList.get(i).getName();
        }
        ArrayAdapter<String> teacherAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, teacherNames);
        teacherAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        teacherSpinner.setAdapter(teacherAdapter);

        // Spinner de recursos
        String[] resourceTypes = {Constants.RESOURCE_TYPE_VALIJA, Constants.RESOURCE_TYPE_GRATUITY};
        ArrayAdapter<String> resourceAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, resourceTypes);
        resourceAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        resourceSpinner.setAdapter(resourceAdapter);

        // Spinner de tipo de movimiento
        String[] movementTypes = {Constants.MOVEMENT_TYPE_ENTRY, Constants.MOVEMENT_TYPE_EXIT};
        ArrayAdapter<String> movementAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, movementTypes);
        movementAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        movementTypeSpinner.setAdapter(movementAdapter);
    }

    /**
     * Configura los listeners de botones
     */
    private void setupButtons() {
        cameraButton.setOnClickListener(v -> takePhoto());
        galleryButton.setOnClickListener(v -> selectFromGallery());
        removePhotoButton.setOnClickListener(v -> removePhoto());
        saveButton.setOnClickListener(v -> saveMovement());
        cancelButton.setOnClickListener(v -> finish());
    }

    /**
     * Verifica si se pasó un ID de maestro como extra
     */
    private void checkTeacherExtra() {
        Intent intent = getIntent();
        if (intent.hasExtra(Constants.EXTRA_TEACHER_ID)) {
            int teacherId = intent.getIntExtra(Constants.EXTRA_TEACHER_ID, -1);
            for (int i = 0; i < teacherList.size(); i++) {
                if (teacherList.get(i).getId() == teacherId) {
                    teacherSpinner.setSelection(i);
                    break;
                }
            }
        }
    }

    /**
     * Toma una foto con la cámara
     */
    private void takePhoto() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA},
                    Constants.PERMISSION_REQUEST_CAMERA);
            return;
        }

        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        photoFile = ImageUtil.createImageFile(this);
        if (photoFile != null) {
            Uri photoUri = FileProvider.getUriForFile(this,
                    "com.example.libreria0_0.fileprovider", photoFile);
            intent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
            startActivityForResult(intent, Constants.REQUEST_CODE_CAMERA);
        }
    }

    /**
     * Selecciona una foto de la galería
     */
    private void selectFromGallery() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE},
                    Constants.PERMISSION_REQUEST_STORAGE);
            return;
        }

        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, Constants.REQUEST_CODE_GALLERY);
    }

    /**
     * Elimina la foto
     */
    private void removePhoto() {
        imagePath = null;
        previewImage.setVisibility(ImageView.GONE);
        removePhotoButton.setVisibility(Button.GONE);
        Toast.makeText(this, "Foto eliminada", Toast.LENGTH_SHORT).show();
    }

    /**
     * Guarda el movimiento
     */
    private void saveMovement() {
        // Obtener datos seleccionados
        if (teacherSpinner.getSelectedItemPosition() < 0) {
            Toast.makeText(this, "Seleccione un maestro", Toast.LENGTH_SHORT).show();
            return;
        }

        selectedTeacherId = teacherList.get(teacherSpinner.getSelectedItemPosition()).getId();
        selectedResourceType = resourceSpinner.getSelectedItem().toString();
        String movementType = movementTypeSpinner.getSelectedItem().toString();
        String quantityStr = quantityInput.getText().toString().trim();
        String description = descriptionInput.getText().toString().trim();
        String personaRetira = personaRetiraInput.getText().toString().trim(); // NUEVO

        // Validaciones
        if (!ValidationHelper.isValidQuantity(quantityStr)) {
            Toast.makeText(this, R.string.error_invalid_quantity, Toast.LENGTH_SHORT).show();
            return;
        }

        // NUEVO - Validar que persona_retira no esté vacío
        if (personaRetira.isEmpty()) {
            Toast.makeText(this, "Por favor ingrese quién retira el recurso", Toast.LENGTH_SHORT).show();
            return;
        }

        int quantity = Integer.parseInt(quantityStr);

        // Crear movimiento con personaQueRetira
        Movement movement = new Movement(selectedTeacherId, selectedResourceType, movementType,
                quantity, description, imagePath, personaRetira); // NUEVO parámetro

        long result = movementDAO.insertMovement(movement);
        if (result > 0) {
            // Actualizar cantidad del recurso
            updateResourceQuantity(selectedTeacherId, selectedResourceType, movementType, quantity);
            Toast.makeText(this, R.string.success_saved, Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Actualiza la cantidad del recurso después de un movimiento
     */
    private void updateResourceQuantity(int teacherId, String resourceType, String movementType, int quantity) {
        Resource resource = resourceDAO.getResourceByTeacherAndType(teacherId, resourceType);
        if (resource != null) {
            if (Constants.MOVEMENT_TYPE_ENTRY.equals(movementType)) {
                resourceDAO.increaseQuantity(resource.getId(), quantity);
            } else if (Constants.MOVEMENT_TYPE_EXIT.equals(movementType)) {
                resourceDAO.decreaseQuantity(resource.getId(), quantity);
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode != RESULT_OK) {
            return;
        }

        if (requestCode == Constants.REQUEST_CODE_CAMERA && photoFile != null) {
            imagePath = photoFile.getAbsolutePath();
            showPhotoPreview();
        } else if (requestCode == Constants.REQUEST_CODE_GALLERY && data != null) {
            Uri selectedImage = data.getData();
            String[] filePathColumn = {MediaStore.Images.Media.DATA};
            try {
                android.database.Cursor cursor = getContentResolver().query(selectedImage, filePathColumn,
                        null, null, null);
                if (cursor != null) {
                    cursor.moveToFirst();
                    imagePath = cursor.getString(cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA));
                    cursor.close();
                    showPhotoPreview();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Muestra la vista previa de la foto
     */
    private void showPhotoPreview() {
        if (imagePath != null) {
            Bitmap bitmap = ImageUtil.loadBitmapFromFileScaled(imagePath, 400, 400);
            if (bitmap != null) {
                previewImage.setImageBitmap(bitmap);
                previewImage.setVisibility(ImageView.VISIBLE);
                removePhotoButton.setVisibility(Button.VISIBLE);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            if (requestCode == Constants.PERMISSION_REQUEST_CAMERA) {
                takePhoto();
            } else if (requestCode == Constants.PERMISSION_REQUEST_STORAGE) {
                selectFromGallery();
            }
        }
    }
}

