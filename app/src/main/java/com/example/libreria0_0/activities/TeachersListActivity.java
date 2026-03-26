package com.example.libreria0_0.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.libreria0_0.R;
import com.example.libreria0_0.adapters.TeacherAdapter;
import com.example.libreria0_0.database.DatabaseHelper;
import com.example.libreria0_0.database.TeacherDAO;
import com.example.libreria0_0.models.Teacher;
import com.example.libreria0_0.utils.Constants;

import java.util.List;

/**
 * TeachersListActivity - Pantalla que muestra la lista de maestros de una escuela
 */
public class TeachersListActivity extends AppCompatActivity {

    private RecyclerView teachersRecyclerView;
    private TextView emptyMessageTextView;
    private TextView titleTextView;
    private TeacherAdapter teacherAdapter;
    private TeacherDAO teacherDAO;
    private List<Teacher> teacherList;
    private int schoolId;
    private String schoolName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teachers_list);

        initializeViews();
        setupDatabase();
        getSchoolInfo();
        loadTeachers();
        setupRecyclerView();
        setupButtons();
    }

    /**
     * Inicializa las vistas
     */
    private void initializeViews() {
        teachersRecyclerView = findViewById(R.id.teachers_recycler);
        emptyMessageTextView = findViewById(R.id.empty_message);
        titleTextView = findViewById(R.id.title);
        Button addButton = findViewById(R.id.btn_add_teacher);
        Button backButton = findViewById(R.id.btn_back);

        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(TeachersListActivity.this, AddTeacherActivity.class);
            intent.putExtra(Constants.EXTRA_SCHOOL_ID, schoolId);
            startActivity(intent);
        });

        backButton.setOnClickListener(v -> finish());
    }

    /**
     * Configura la base de datos
     */
    private void setupDatabase() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        teacherDAO = new TeacherDAO(dbHelper);
    }

    /**
     * Obtiene la información de la escuela del Intent
     */
    private void getSchoolInfo() {
        Intent intent = getIntent();
        schoolId = intent.getIntExtra(Constants.EXTRA_SCHOOL_ID, -1);
        schoolName = intent.getStringExtra(Constants.EXTRA_SCHOOL_NAME);

        if (schoolName != null) {
            titleTextView.setText(schoolName);
        }
    }

    /**
     * Carga los maestros de la escuela
     */
    private void loadTeachers() {
        teacherList = teacherDAO.getTeachersBySchool(schoolId);
    }

    /**
     * Configura el RecyclerView
     */
    private void setupRecyclerView() {
        teachersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        teacherAdapter = new TeacherAdapter(teacherList, new TeacherAdapter.OnTeacherClickListener() {
            @Override
            public void onTeacherClick(Teacher teacher) {
                // Navegar a detalles del maestro
                Intent intent = new Intent(TeachersListActivity.this, TeacherDetailsActivity.class);
                intent.putExtra(Constants.EXTRA_TEACHER_ID, teacher.getId());
                startActivity(intent);
            }

            @Override
            public void onTeacherLongClick(Teacher teacher) {
                showTeacherOptionsDialog(teacher);
            }
        });
        teachersRecyclerView.setAdapter(teacherAdapter);
        updateEmptyView();
    }

    /**
     * Configura los botones
     */
    private void setupButtons() {
        // Los botones se configuran en initializeViews
    }

    /**
     * Muestra diálogo de opciones para un maestro
     */
    private void showTeacherOptionsDialog(Teacher teacher) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(teacher.getName())
                .setItems(new String[]{"Editar", "Eliminar"}, (dialog, which) -> {
                    if (which == 0) {
                        // Editar
                        Intent intent = new Intent(TeachersListActivity.this, AddTeacherActivity.class);
                        intent.putExtra(Constants.EXTRA_TEACHER_ID, teacher.getId());
                        intent.putExtra(Constants.EXTRA_SCHOOL_ID, schoolId);
                        startActivity(intent);
                    } else if (which == 1) {
                        // Eliminar
                        showDeleteConfirmationDialog(teacher);
                    }
                })
                .show();
    }

    /**
     * Muestra diálogo de confirmación para eliminar
     */
    private void showDeleteConfirmationDialog(Teacher teacher) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.confirm_delete))
                .setMessage(getString(R.string.delete_teacher_message))
                .setPositiveButton(getString(R.string.yes), (dialog, which) -> {
                    deleteTeacher(teacher);
                })
                .setNegativeButton(getString(R.string.no), null)
                .show();
    }

    /**
     * Elimina un maestro
     */
    private void deleteTeacher(Teacher teacher) {
        teacherDAO.deleteTeacher(teacher.getId());
        loadTeachers();
        teacherAdapter.updateList(teacherList);
        updateEmptyView();
    }

    /**
     * Actualiza la visibilidad del mensaje vacío
     */
    private void updateEmptyView() {
        if (teacherList.isEmpty()) {
            teachersRecyclerView.setVisibility(RecyclerView.GONE);
            emptyMessageTextView.setVisibility(TextView.VISIBLE);
        } else {
            teachersRecyclerView.setVisibility(RecyclerView.VISIBLE);
            emptyMessageTextView.setVisibility(TextView.GONE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recargar maestros cuando volvemos a esta pantalla
        loadTeachers();
        if (teacherAdapter != null) {
            teacherAdapter.updateList(teacherList);
        }
        updateEmptyView();
    }
}

