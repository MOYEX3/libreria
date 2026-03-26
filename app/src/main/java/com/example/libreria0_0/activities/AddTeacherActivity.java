package com.example.libreria0_0.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.libreria0_0.R;
import com.example.libreria0_0.database.DatabaseHelper;
import com.example.libreria0_0.database.ResourceDAO;
import com.example.libreria0_0.database.TeacherDAO;
import com.example.libreria0_0.models.Resource;
import com.example.libreria0_0.models.Teacher;
import com.example.libreria0_0.utils.Constants;
import com.example.libreria0_0.utils.ValidationHelper;

/**
 * AddTeacherActivity - Actividad para agregar o editar un maestro
 */
public class AddTeacherActivity extends AppCompatActivity {

    private EditText teacherNameInput;
    private Spinner levelSpinner;
    private EditText valijaQuantityInput;
    private EditText gratuitytQuantityInput;
    private Button saveButton;
    private Button cancelButton;
    private TeacherDAO teacherDAO;
    private ResourceDAO resourceDAO;
    private Teacher currentTeacher;
    private int schoolId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_teacher);

        initializeViews();
        setupDatabase();
        setupSpinners();
        getIntentData();
        checkForEditMode();
        setupButtons();
    }

    /**
     * Inicializa las vistas
     */
    private void initializeViews() {
        teacherNameInput = findViewById(R.id.input_teacher_name);
        levelSpinner = findViewById(R.id.spinner_level);
        valijaQuantityInput = findViewById(R.id.input_valija_quantity);
        gratuitytQuantityInput = findViewById(R.id.input_gratuity_quantity);
        saveButton = findViewById(R.id.btn_save);
        cancelButton = findViewById(R.id.btn_cancel);
    }

    /**
     * Configura la base de datos
     */
    private void setupDatabase() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        teacherDAO = new TeacherDAO(dbHelper);
        resourceDAO = new ResourceDAO(dbHelper);
    }

    /**
     * Configura el spinner de niveles
     */
    private void setupSpinners() {
        String[] levels = {Constants.LEVEL_PARVULOS, Constants.LEVEL_PRIMARIA};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, levels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        levelSpinner.setAdapter(adapter);
    }

    /**
     * Obtiene información del Intent
     */
    private void getIntentData() {
        Intent intent = getIntent();
        schoolId = intent.getIntExtra(Constants.EXTRA_SCHOOL_ID, -1);
    }

    /**
     * Verifica si estamos editando un maestro existente
     */
    private void checkForEditMode() {
        Intent intent = getIntent();
        if (intent.hasExtra(Constants.EXTRA_TEACHER_ID)) {
            int teacherId = intent.getIntExtra(Constants.EXTRA_TEACHER_ID, -1);
            currentTeacher = teacherDAO.getTeacherById(teacherId);
            if (currentTeacher != null) {
                teacherNameInput.setText(currentTeacher.getName());
                
                // Seleccionar el nivel
                String[] levels = {Constants.LEVEL_PARVULOS, Constants.LEVEL_PRIMARIA};
                int levelIndex = 0;
                for (int i = 0; i < levels.length; i++) {
                    if (levels[i].equals(currentTeacher.getLevel())) {
                        levelIndex = i;
                        break;
                    }
                }
                levelSpinner.setSelection(levelIndex);

                // Cargar recursos existentes
                Resource valijaResource = resourceDAO.getResourceByTeacherAndType(
                        teacherId, Constants.RESOURCE_TYPE_VALIJA);
                if (valijaResource != null) {
                    valijaQuantityInput.setText(String.valueOf(valijaResource.getQuantity()));
                    valijaQuantityInput.setEnabled(false); // No editable en modo edición
                }

                Resource gratuitResource = resourceDAO.getResourceByTeacherAndType(
                        teacherId, Constants.RESOURCE_TYPE_GRATUITY);
                if (gratuitResource != null) {
                    gratuitytQuantityInput.setText(String.valueOf(gratuitResource.getQuantity()));
                    gratuitytQuantityInput.setEnabled(false); // No editable en modo edición
                }
            }
        }
    }

    /**
     * Configura los listeners de botones
     */
    private void setupButtons() {
        saveButton.setOnClickListener(v -> saveTeacher());
        cancelButton.setOnClickListener(v -> finish());
    }

    /**
     * Guarda el maestro
     */
    private void saveTeacher() {
        String teacherName = teacherNameInput.getText().toString().trim();
        String level = levelSpinner.getSelectedItem().toString();
        String valijaQtyStr = valijaQuantityInput.getText().toString().trim();
        String gratuitQtyStr = gratuitytQuantityInput.getText().toString().trim();

        // Validaciones
        if (!ValidationHelper.isValidTeacherName(teacherName)) {
            Toast.makeText(this, R.string.error_invalid_name, Toast.LENGTH_SHORT).show();
            return;
        }

        int valijaQty = valijaQtyStr.isEmpty() ? 0 : ValidationHelper.parseInteger(valijaQtyStr);
        int gratuitQty = gratuitQtyStr.isEmpty() ? 0 : ValidationHelper.parseInteger(gratuitQtyStr);

        if (valijaQty < 0 || gratuitQty < 0) {
            Toast.makeText(this, R.string.error_invalid_quantity, Toast.LENGTH_SHORT).show();
            return;
        }

        if (currentTeacher != null) {
            // Actualizar
            currentTeacher.setName(teacherName);
            currentTeacher.setLevel(level);
            teacherDAO.updateTeacher(currentTeacher);
            Toast.makeText(this, R.string.success_updated, Toast.LENGTH_SHORT).show();
        } else {
            // Crear
            Teacher newTeacher = new Teacher(teacherName, level, schoolId);
            long result = teacherDAO.insertTeacher(newTeacher);
            if (result > 0) {
                int teacherId = (int) result;

                // Crear recursos
                if (valijaQty > 0) {
                    Resource valijaResource = new Resource(teacherId, Constants.RESOURCE_TYPE_VALIJA, valijaQty);
                    resourceDAO.insertResource(valijaResource);
                }

                if (gratuitQty > 0) {
                    Resource gratuitResource = new Resource(teacherId, Constants.RESOURCE_TYPE_GRATUITY, gratuitQty);
                    resourceDAO.insertResource(gratuitResource);
                }

                Toast.makeText(this, R.string.success_saved, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        finish();
    }
}

