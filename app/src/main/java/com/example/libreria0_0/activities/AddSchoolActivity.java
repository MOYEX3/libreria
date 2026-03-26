package com.example.libreria0_0.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.libreria0_0.R;
import com.example.libreria0_0.database.DatabaseHelper;
import com.example.libreria0_0.database.SchoolDAO;
import com.example.libreria0_0.models.School;
import com.example.libreria0_0.utils.Constants;
import com.example.libreria0_0.utils.ValidationHelper;

/**
 * AddSchoolActivity - Actividad para agregar o editar una escuela
 */
public class AddSchoolActivity extends AppCompatActivity {

    private EditText schoolNameInput;
    private Button saveButton;
    private Button cancelButton;
    private SchoolDAO schoolDAO;
    private School currentSchool;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_school);

        initializeViews();
        setupDatabase();
        checkForEditMode();
        setupButtons();
    }

    /**
     * Inicializa las vistas
     */
    private void initializeViews() {
        try {
            schoolNameInput = findViewById(R.id.input_school_name);
            saveButton = findViewById(R.id.btn_save);
            cancelButton = findViewById(R.id.btn_cancel);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Configura la base de datos
     */
    private void setupDatabase() {
        try {
            DatabaseHelper dbHelper = new DatabaseHelper(this);
            schoolDAO = new SchoolDAO(dbHelper);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Verifica si estamos editando una escuela existente
     */
    private void checkForEditMode() {
        try {
            Intent intent = getIntent();
            if (intent != null && intent.hasExtra(Constants.EXTRA_SCHOOL_ID)) {
                int schoolId = intent.getIntExtra(Constants.EXTRA_SCHOOL_ID, -1);
                if (schoolDAO != null) {
                    currentSchool = schoolDAO.getSchoolById(schoolId);
                }
                if (currentSchool != null && schoolNameInput != null) {
                    schoolNameInput.setText(currentSchool.getName());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Configura los listeners de botones
     */
    private void setupButtons() {
        try {
            if (saveButton != null) {
                saveButton.setOnClickListener(v -> saveSchool());
            }
            if (cancelButton != null) {
                cancelButton.setOnClickListener(v -> finish());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Guarda la escuela
     */
    private void saveSchool() {
        String schoolName = schoolNameInput.getText().toString().trim();

        // Validación
        if (!ValidationHelper.isValidSchoolName(schoolName)) {
            Toast.makeText(this, R.string.error_invalid_name, Toast.LENGTH_SHORT).show();
            return;
        }

        if (currentSchool != null) {
            // Actualizar
            currentSchool.setName(schoolName);
            schoolDAO.updateSchool(currentSchool);
            Toast.makeText(this, R.string.success_updated, Toast.LENGTH_SHORT).show();
        } else {
            // Crear
            School newSchool = new School(schoolName);
            long result = schoolDAO.insertSchool(newSchool);
            if (result > 0) {
                Toast.makeText(this, R.string.success_saved, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        finish();
    }
}

