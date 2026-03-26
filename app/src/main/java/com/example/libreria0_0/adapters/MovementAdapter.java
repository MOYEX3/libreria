package com.example.libreria0_0.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.libreria0_0.R;
import com.example.libreria0_0.models.Movement;
import com.example.libreria0_0.utils.DateTimeUtil;
import com.example.libreria0_0.utils.ImageUtil;

import java.util.List;

/**
 * MovementAdapter - Adapter para mostrar historial de movimientos en RecyclerView
 */
public class MovementAdapter extends RecyclerView.Adapter<MovementAdapter.MovementViewHolder> {

    private List<Movement> movements;
    private OnMovementClickListener listener;

    /**
     * Interface para manejar clicks en items
     */
    public interface OnMovementClickListener {
        void onMovementClick(Movement movement);
        void onMovementLongClick(Movement movement);
    }

    /**
     * Constructor
     * @param movements Lista de movimientos
     * @param listener Listener para clicks
     */
    public MovementAdapter(List<Movement> movements, OnMovementClickListener listener) {
        this.movements = movements;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MovementViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movement, parent, false);
        return new MovementViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MovementViewHolder holder, int position) {
        Movement movement = movements.get(position);
        holder.bind(movement, listener);
    }

    @Override
    public int getItemCount() {
        return movements.size();
    }

    /**
     * Actualiza la lista de movimientos
     * @param newMovements Nueva lista
     */
    public void updateList(List<Movement> newMovements) {
        this.movements = newMovements;
        notifyDataSetChanged();
    }

    /**
     * ViewHolder para ítems de movimiento
     */
    static class MovementViewHolder extends RecyclerView.ViewHolder {

        TextView resourceTypeTextView;
        TextView movementTypeTextView;
        TextView quantityTextView;
        TextView dateTimeTextView;
        TextView descriptionTextView;
        ImageView thumbnailImageView;

        MovementViewHolder(@NonNull View itemView) {
            super(itemView);
            resourceTypeTextView = itemView.findViewById(R.id.movement_resource_type);
            movementTypeTextView = itemView.findViewById(R.id.movement_type);
            quantityTextView = itemView.findViewById(R.id.movement_quantity);
            dateTimeTextView = itemView.findViewById(R.id.movement_datetime);
            descriptionTextView = itemView.findViewById(R.id.movement_description);
            thumbnailImageView = itemView.findViewById(R.id.movement_thumbnail);
        }

        void bind(Movement movement, OnMovementClickListener listener) {
            // Información del movimiento
            resourceTypeTextView.setText("Recurso: " + movement.getResourceType());
            movementTypeTextView.setText(movement.getMovementType());
            quantityTextView.setText("Cantidad: " + movement.getQuantity());
            dateTimeTextView.setText(DateTimeUtil.formatDateTime(movement.getTimestamp()));

            // Descripción
            if (movement.getDescription() != null && !movement.getDescription().isEmpty()) {
                descriptionTextView.setText(movement.getDescription());
                descriptionTextView.setVisibility(View.VISIBLE);
            } else {
                descriptionTextView.setVisibility(View.GONE);
            }

            // Imagen
            if (movement.getImagePath() != null && ImageUtil.imageExists(movement.getImagePath())) {
                thumbnailImageView.setVisibility(View.VISIBLE);
                thumbnailImageView.setImageBitmap(
                        ImageUtil.loadBitmapFromFileScaled(movement.getImagePath(), 100, 100)
                );
            } else {
                thumbnailImageView.setVisibility(View.GONE);
            }

            // Listeners
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onMovementClick(movement);
                }
            });

            itemView.setOnLongClickListener(v -> {
                if (listener != null) {
                    listener.onMovementLongClick(movement);
                }
                return true;
            });
        }
    }
}

