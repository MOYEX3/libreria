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
import com.example.libreria0_0.adapters.MovementAdapter;
import com.example.libreria0_0.database.DatabaseHelper;
import com.example.libreria0_0.database.MovementDAO;
import com.example.libreria0_0.models.Movement;
import com.example.libreria0_0.utils.Constants;

import java.util.List;

/**
 * MovementsHistoryActivity - Pantalla que muestra el historial de movimientos
 */
public class MovementsHistoryActivity extends AppCompatActivity {

    private RecyclerView movementsRecyclerView;
    private TextView emptyMessageTextView;
    private Button addButton;
    private Button backButton;
    private MovementAdapter movementAdapter;
    private MovementDAO movementDAO;
    private List<Movement> movementList;
    private int teacherId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movements_history);

        initializeViews();
        setupDatabase();
        getTeacherInfo();
        loadMovements();
        setupRecyclerView();
        setupButtons();
    }

    /**
     * Inicializa las vistas
     */
    private void initializeViews() {
        movementsRecyclerView = findViewById(R.id.movements_recycler);
        emptyMessageTextView = findViewById(R.id.empty_message);
        addButton = findViewById(R.id.btn_add_movement);
        backButton = findViewById(R.id.btn_back);
    }

    /**
     * Configura la base de datos
     */
    private void setupDatabase() {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        movementDAO = new MovementDAO(dbHelper);
    }

    /**
     * Obtiene el ID del maestro del Intent
     */
    private void getTeacherInfo() {
        Intent intent = getIntent();
        teacherId = intent.getIntExtra(Constants.EXTRA_TEACHER_ID, -1);
    }

    /**
     * Carga los movimientos del maestro
     */
    private void loadMovements() {
        movementList = movementDAO.getMovementsByTeacher(teacherId);
    }

    /**
     * Configura el RecyclerView
     */
    private void setupRecyclerView() {
        movementsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        movementAdapter = new MovementAdapter(movementList, new MovementAdapter.OnMovementClickListener() {
            @Override
            public void onMovementClick(Movement movement) {
                showMovementDetails(movement);
            }

            @Override
            public void onMovementLongClick(Movement movement) {
                showDeleteConfirmation(movement);
            }
        });
        movementsRecyclerView.setAdapter(movementAdapter);
        updateEmptyView();
    }

    /**
     * Configura los botones
     */
    private void setupButtons() {
        addButton.setOnClickListener(v -> {
            Intent intent = new Intent(MovementsHistoryActivity.this, AddMovementActivity.class);
            intent.putExtra(Constants.EXTRA_TEACHER_ID, teacherId);
            startActivity(intent);
        });

        backButton.setOnClickListener(v -> finish());
    }

    /**
     * Muestra los detalles de un movimiento
     */
    private void showMovementDetails(Movement movement) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Detalles del Movimiento")
                .setMessage(
                        "Recurso: " + movement.getResourceType() + "\n" +
                        "Tipo: " + movement.getMovementType() + "\n" +
                        "Cantidad: " + movement.getQuantity() + "\n" +
                        "Descripción: " + (movement.getDescription() != null ? movement.getDescription() : "N/A") + "\n" +
                        "Con evidencia: " + (movement.getImagePath() != null ? "Sí" : "No")
                )
                .setPositiveButton("Cerrar", null)
                .show();
    }

    /**
     * Muestra diálogo de confirmación para eliminar
     */
    private void showDeleteConfirmation(Movement movement) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.confirm_delete))
                .setMessage(getString(R.string.delete_movement_message))
                .setPositiveButton(getString(R.string.yes), (dialog, which) -> {
                    deleteMovement(movement);
                })
                .setNegativeButton(getString(R.string.no), null)
                .show();
    }

    /**
     * Elimina un movimiento
     */
    private void deleteMovement(Movement movement) {
        movementDAO.deleteMovement(movement.getId());
        loadMovements();
        movementAdapter.updateList(movementList);
        updateEmptyView();
    }

    /**
     * Actualiza la visibilidad del mensaje vacío
     */
    private void updateEmptyView() {
        if (movementList.isEmpty()) {
            movementsRecyclerView.setVisibility(RecyclerView.GONE);
            emptyMessageTextView.setVisibility(TextView.VISIBLE);
        } else {
            movementsRecyclerView.setVisibility(RecyclerView.VISIBLE);
            emptyMessageTextView.setVisibility(TextView.GONE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMovements();
        if (movementAdapter != null) {
            movementAdapter.updateList(movementList);
        }
        updateEmptyView();
    }
}

