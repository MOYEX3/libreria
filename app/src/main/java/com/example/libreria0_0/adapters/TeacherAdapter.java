package com.example.libreria0_0.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.libreria0_0.R;
import com.example.libreria0_0.models.Teacher;

import java.util.List;

/**
 * TeacherAdapter - Adapter para mostrar lista de maestros en RecyclerView
 */
public class TeacherAdapter extends RecyclerView.Adapter<TeacherAdapter.TeacherViewHolder> {

    private List<Teacher> teachers;
    private OnTeacherClickListener listener;

    /**
     * Interface para manejar clicks en items
     */
    public interface OnTeacherClickListener {
        void onTeacherClick(Teacher teacher);
        void onTeacherLongClick(Teacher teacher);
    }

    /**
     * Constructor
     * @param teachers Lista de maestros
     * @param listener Listener para clicks
     */
    public TeacherAdapter(List<Teacher> teachers, OnTeacherClickListener listener) {
        this.teachers = teachers;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TeacherViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_teacher, parent, false);
        return new TeacherViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull TeacherViewHolder holder, int position) {
        Teacher teacher = teachers.get(position);
        holder.bind(teacher, listener);
    }

    @Override
    public int getItemCount() {
        return teachers.size();
    }

    /**
     * Actualiza la lista de maestros
     * @param newTeachers Nueva lista
     */
    public void updateList(List<Teacher> newTeachers) {
        this.teachers = newTeachers;
        notifyDataSetChanged();
    }

    /**
     * ViewHolder para ítems de maestro
     */
    static class TeacherViewHolder extends RecyclerView.ViewHolder {

        TextView nameTextView;
        TextView levelTextView;

        TeacherViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTextView = itemView.findViewById(R.id.teacher_name);
            levelTextView = itemView.findViewById(R.id.teacher_level);
        }

        void bind(Teacher teacher, OnTeacherClickListener listener) {
            nameTextView.setText(teacher.getName());
            levelTextView.setText(teacher.getLevel());

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTeacherClick(teacher);
                }
            });

            itemView.setOnLongClickListener(v -> {
                if (listener != null) {
                    listener.onTeacherLongClick(teacher);
                }
                return true;
            });
        }
    }
}

