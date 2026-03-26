package com.example.libreria0_0.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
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
 * TeacherDetailsActivity - Pantalla de detalles del maestro
 */
public class TeacherDetailsActivity extends AppCompatActivity {

    private TextView teacherNameDisplay;
    private TextView teacherLevelDisplay;
    private TextView valijaQuantityDisplay;
    private TextView gratuitQuantityDisplay;
    private Button manageValijaButton;
    private Button manageGratuitButton;
    private Button addMovementButton;
    private Button viewHistoryButton;
    private Button backButton;
    private TeacherDAO teacherDAO;
    private ResourceDAO resourceDAO;
    private Teacher currentTeacher;
    private Resource valijaResource;
    private Resource gratuitResource;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_details);

        initializeViews();
        setupDatabase();
        getTeacherInfo();
        loadTeacherData();
        setupButtons();
    }

    /**
     * Inicializa las vistas
     */
    private void initializeViews() {
        teacherNameDisplay = findViewById(R.id.teacher_name_display);
        teacherLevelDisplay = findViewById(R.id.teacher_level_display);
        valijaQuantityDisplay = findViewById(R.id.valija_quantity);
        gratuitQuantityDisplay = findViewById(R.id.gratuity_quantity);
        manageValijaButton = findViewById(R.id.btn_manage_valija);
        manageGratuitButton = findViewById(R.id.btn_manage_gratuity);
        addMovementButton = findViewById(R.id.btn_add_movement);
        viewHistoryButton = findViewById(R.id.btn_view_history);
        backButton = findViewById(R.id.btn_back);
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
     * Obtiene información del maestro
     */
    private void getTeacherInfo() {
        Intent intent = getIntent();
        int teacherId = intent.getIntExtra(Constants.EXTRA_TEACHER_ID, -1);
        currentTeacher = teacherDAO.getTeacherById(teacherId);
    }

    /**
     * Carga los datos del maestro
     */
    private void loadTeacherData() {
        if (currentTeacher != null) {
            teacherNameDisplay.setText(currentTeacher.getName());
            teacherLevelDisplay.setText(currentTeacher.getLevel());

            // Cargar recursos
            valijaResource = resourceDAO.getResourceByTeacherAndType(
                    currentTeacher.getId(), Constants.RESOURCE_TYPE_VALIJA);
            gratuitResource = resourceDAO.getResourceByTeacherAndType(
                    currentTeacher.getId(), Constants.RESOURCE_TYPE_GRATUITY);

            // Mostrar cantidades
            int valijaQty = valijaResource != null ? valijaResource.getQuantity() : 0;
            int gratuitQty = gratuitResource != null ? gratuitResource.getQuantity() : 0;

            valijaQuantityDisplay.setText(String.valueOf(valijaQty));
            gratuitQuantityDisplay.setText(String.valueOf(gratuitQty));
        }
    }

    /**
     * Configura los listeners de botones
     */
    private void setupButtons() {
        manageValijaButton.setOnClickListener(v -> showEditQuantityDialog(Constants.RESOURCE_TYPE_VALIJA));
        manageGratuitButton.setOnClickListener(v -> showEditQuantityDialog(Constants.RESOURCE_TYPE_GRATUITY));
        addMovementButton.setOnClickListener(v -> {
            Intent intent = new Intent(TeacherDetailsActivity.this, AddMovementActivity.class);
            intent.putExtra(Constants.EXTRA_TEACHER_ID, currentTeacher.getId());
            startActivity(intent);
        });
        viewHistoryButton.setOnClickListener(v -> {
            Intent intent = new Intent(TeacherDetailsActivity.this, MovementsHistoryActivity.class);
            intent.putExtra(Constants.EXTRA_TEACHER_ID, currentTeacher.getId());
            startActivity(intent);
        });
        backButton.setOnClickListener(v -> finish());
    }

    /**
     * Muestra diálogo para editar cantidad de recurso
     */
    private void showEditQuantityDialog(String resourceType) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Editar " + resourceType);

        EditText input = new EditText(this);
        input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);

        if (Constants.RESOURCE_TYPE_VALIJA.equals(resourceType) && valijaResource != null) {
            input.setText(String.valueOf(valijaResource.getQuantity()));
        } else if (Constants.RESOURCE_TYPE_GRATUITY.equals(resourceType) && gratuitResource != null) {
            input.setText(String.valueOf(gratuitResource.getQuantity()));
        }

        builder.setView(input);
        builder.setPositiveButton("Guardar", (dialog, which) -> {
            String quantityStr = input.getText().toString().trim();
            if (ValidationHelper.isValidQuantity(quantityStr)) {
                int quantity = Integer.parseInt(quantityStr);
                updateResourceQuantity(resourceType, quantity);
            } else {
                Toast.makeText(this, R.string.error_invalid_quantity, Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }

    /**
     * Actualiza la cantidad de un recurso
     */
    private void updateResourceQuantity(String resourceType, int newQuantity) {
        if (Constants.RESOURCE_TYPE_VALIJA.equals(resourceType)) {
            if (valijaResource == null) {
                valijaResource = new Resource(currentTeacher.getId(), Constants.RESOURCE_TYPE_VALIJA, newQuantity);
                resourceDAO.insertResource(valijaResource);
            } else {
                valijaResource.setQuantity(newQuantity);
                resourceDAO.updateResource(valijaResource);
            }
            valijaQuantityDisplay.setText(String.valueOf(newQuantity));
        } else if (Constants.RESOURCE_TYPE_GRATUITY.equals(resourceType)) {
            if (gratuitResource == null) {
                gratuitResource = new Resource(currentTeacher.getId(), Constants.RESOURCE_TYPE_GRATUITY, newQuantity);
                resourceDAO.insertResource(gratuitResource);
            } else {
                gratuitResource.setQuantity(newQuantity);
                resourceDAO.updateResource(gratuitResource);
            }
            gratuitQuantityDisplay.setText(String.valueOf(newQuantity));
        }

        Toast.makeText(this, R.string.success_updated, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTeacherData();
    }
}

