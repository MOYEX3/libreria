package com.example.libreria0_0;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.libreria0_0.activities.AddSchoolActivity;
import com.example.libreria0_0.activities.TeachersListActivity;
import com.example.libreria0_0.adapters.SchoolAdapter;
import com.example.libreria0_0.database.DatabaseHelper;
import com.example.libreria0_0.database.SchoolDAO;
import com.example.libreria0_0.models.School;
import com.example.libreria0_0.utils.Constants;

import java.util.List;

/**
 * MainActivity - Pantalla principal que muestra la lista de escuelas
 */
public class MainActivity extends AppCompatActivity {

    private RecyclerView schoolsRecyclerView;
    private TextView emptyMessageTextView;
    private SchoolAdapter schoolAdapter;
    private SchoolDAO schoolDAO;
    private List<School> schoolList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupDatabase();
        loadSchools();
        setupRecyclerView();
        setupButtons();
    }

    /**
     * Inicializa las vistas
     */
    private void initializeViews() {
        try {
            schoolsRecyclerView = findViewById(R.id.schools_recycler);
            emptyMessageTextView = findViewById(R.id.empty_message);
            Button addButton = findViewById(R.id.btn_add_school);

            if (addButton != null) {
                addButton.setOnClickListener(v -> {
                    Intent intent = new Intent(MainActivity.this, AddSchoolActivity.class);
                    startActivity(intent);
                });
            }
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
            android.util.Log.e("MainActivity", "Error setting up database", e);
        }
    }

    /**
     * Carga todas las escuelas de la base de datos
     */
    private void loadSchools() {
        try {
            if (schoolDAO != null) {
                schoolList = schoolDAO.getAllSchools();
            }
            if (schoolList == null) {
                schoolList = new java.util.ArrayList<>();
            }
        } catch (Exception e) {
            e.printStackTrace();
            android.util.Log.e("MainActivity", "Error loading schools", e);
            schoolList = new java.util.ArrayList<>();
        }
    }

    /**
     * Configura el RecyclerView
     */
    private void setupRecyclerView() {
        try {
            if (schoolsRecyclerView == null) {
                return;
            }
            schoolsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            schoolAdapter = new SchoolAdapter(schoolList, new SchoolAdapter.OnSchoolClickListener() {
            @Override
            public void onSchoolClick(School school) {
                // Navegar a lista de maestros
                Intent intent = new Intent(MainActivity.this, TeachersListActivity.class);
                intent.putExtra(Constants.EXTRA_SCHOOL_ID, school.getId());
                intent.putExtra(Constants.EXTRA_SCHOOL_NAME, school.getName());
                startActivity(intent);
            }

            @Override
            public void onSchoolLongClick(School school) {
                showSchoolOptionsDialog(school);
            }
        });
        schoolsRecyclerView.setAdapter(schoolAdapter);
        updateEmptyView();
        } catch (Exception e) {
            e.printStackTrace();
            android.util.Log.e("MainActivity", "Error setting up RecyclerView", e);
        }
    }

    /**
     * Configura los botones
     */
    private void setupButtons() {
        // Los botones se configuran en initializeViews
    }

    /**
     * Muestra diálogo de opciones para una escuela
     */
    private void showSchoolOptionsDialog(School school) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(school.getName())
                .setItems(new String[]{"Editar", "Eliminar"}, (dialog, which) -> {
                    if (which == 0) {
                        // Editar
                        Intent intent = new Intent(MainActivity.this, AddSchoolActivity.class);
                        intent.putExtra(Constants.EXTRA_SCHOOL_ID, school.getId());
                        startActivity(intent);
                    } else if (which == 1) {
                        // Eliminar
                        showDeleteConfirmationDialog(school);
                    }
                })
                .show();
    }

    /**
     * Muestra diálogo de confirmación para eliminar
     */
    private void showDeleteConfirmationDialog(School school) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.confirm_delete))
                .setMessage(getString(R.string.delete_school_message))
                .setPositiveButton(getString(R.string.yes), (dialog, which) -> {
                    deleteSchool(school);
                })
                .setNegativeButton(getString(R.string.no), null)
                .show();
    }

    /**
     * Elimina una escuela
     */
    private void deleteSchool(School school) {
        schoolDAO.deleteSchool(school.getId());
        loadSchools();
        schoolAdapter.updateList(schoolList);
        updateEmptyView();
    }

    /**
     * Actualiza la visibilidad del mensaje vacío
     */
    private void updateEmptyView() {
        if (schoolList.isEmpty()) {
            schoolsRecyclerView.setVisibility(RecyclerView.GONE);
            emptyMessageTextView.setVisibility(TextView.VISIBLE);
        } else {
            schoolsRecyclerView.setVisibility(RecyclerView.VISIBLE);
            emptyMessageTextView.setVisibility(TextView.GONE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recargar escuelas cuando volvemos a esta pantalla
        loadSchools();
        if (schoolAdapter != null) {
            schoolAdapter.updateList(schoolList);
        }
        updateEmptyView();
    }
}

