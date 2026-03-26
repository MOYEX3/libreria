package com.example.libreria0_0.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.libreria0_0.R;
import com.example.libreria0_0.models.School;

import java.util.List;

/**
 * SchoolAdapter - Adapter para mostrar lista de escuelas en RecyclerView
 */
public class SchoolAdapter extends RecyclerView.Adapter<SchoolAdapter.SchoolViewHolder> {

    private List<School> schools;
    private OnSchoolClickListener listener;

    /**
     * Interface para manejar clicks en items
     */
    public interface OnSchoolClickListener {
        void onSchoolClick(School school);
        void onSchoolLongClick(School school);
    }

    /**
     * Constructor
     * @param schools Lista de escuelas
     * @param listener Listener para clicks
     */
    public SchoolAdapter(List<School> schools, OnSchoolClickListener listener) {
        this.schools = schools;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SchoolViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_school, parent, false);
        return new SchoolViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull SchoolViewHolder holder, int position) {
        School school = schools.get(position);
        holder.bind(school, listener);
    }

    @Override
    public int getItemCount() {
        return schools.size();
    }

    /**
     * Actualiza la lista de escuelas
     * @param newSchools Nueva lista
     */
    public void updateList(List<School> newSchools) {
        this.schools = newSchools;
        notifyDataSetChanged();
    }

    /**
     * ViewHolder para ítems de escuela
     */
    static class SchoolViewHolder extends RecyclerView.ViewHolder {

        TextView nameTextView;

        SchoolViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.school_name);
        }

        void bind(School school, OnSchoolClickListener listener) {
            nameTextView.setText(school.getName());

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onSchoolClick(school);
                }
            });

            itemView.setOnLongClickListener(v -> {
                if (listener != null) {
                    listener.onSchoolLongClick(school);
                }
                return true;
            });
        }
    }
}

