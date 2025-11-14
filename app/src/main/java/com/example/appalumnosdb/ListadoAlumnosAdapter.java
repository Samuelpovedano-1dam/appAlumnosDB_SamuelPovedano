package com.example.appalumnosdb;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ListadoAlumnosAdapter extends RecyclerView.Adapter<ListadoAlumnosAdapter.AlumnoViewHolder> {

    private List<Alumno> alumnos;
    private final AlumnoViewModel alumnoViewModel;

    // Constructor que recibe el ViewModel para poder realizar operaciones
    public ListadoAlumnosAdapter(AlumnoViewModel viewModel) {
        this.alumnoViewModel = viewModel;
    }

    public void establecerLista(List<Alumno> nuevosAlumnos) {
        this.alumnos = nuevosAlumnos;
        notifyDataSetChanged();
    }

    // Necesario para la funcionalidad de 'swipe'
    public Alumno obtenerAlumno(int posicion) {
        if (alumnos != null && posicion >= 0 && posicion < alumnos.size()) {
            return alumnos.get(posicion);
        }
        return null;
    }

    @NonNull
    @Override
    public AlumnoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Infla el ViewHolder usando el layout ViewHolderAlumno.xml
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholderalumno, parent, false);
        return new AlumnoViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull AlumnoViewHolder holder, int position) {
        Alumno alumno = alumnos.get(position);

        holder.etNombre.setText(alumno.getNombre());
        holder.etNota.setText(String.valueOf(alumno.getNota()));

        // Listener para actualizar el alumno al hacer clic en Modificar
        holder.btnModificar.setOnClickListener(v -> {
            String nuevoNombre = holder.etNombre.getText().toString().trim();
            String nuevaNotaStr = holder.etNota.getText().toString().trim();

            if (nuevoNombre.isEmpty() || nuevaNotaStr.isEmpty()) {
                Toast.makeText(v.getContext(), "El nombre y la nota no pueden estar vacíos.", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                float nuevaNota = Float.parseFloat(nuevaNotaStr);

                // VALIDACIÓN DE RANGO: Comprobar que la nota esté entre 0.00 y 10.00
                if (nuevaNota < 0.00f || nuevaNota > 10.00f) {
                    Toast.makeText(v.getContext(), "La nota debe estar entre 0.00 y 10.00", Toast.LENGTH_LONG).show();
                    holder.etNota.setError("Rango no válido (0.00 - 10.00)");
                    return; // Detiene la actualización si el rango es incorrecto
                }

                // Si la validación es exitosa, se llama al ViewModel para actualizar
                alumnoViewModel.actualizar(alumno, nuevoNombre, nuevaNota);
                Toast.makeText(v.getContext(), "Alumno modificado correctamente", Toast.LENGTH_SHORT).show();

            } catch (NumberFormatException e) {
                Toast.makeText(v.getContext(), "La nota debe ser un número decimal válido", Toast.LENGTH_LONG).show();
                holder.etNota.setError("Formato numérico no válido");
            }
        });

        // Listener para eliminar el alumno al hacer clic en Borrar
        holder.btnBorrar.setOnClickListener(v -> {
            alumnoViewModel.eliminar(alumno);
        });
    }

    @Override
    public int getItemCount() {
        return alumnos != null ? alumnos.size() : 0;
    }

    public static class AlumnoViewHolder extends RecyclerView.ViewHolder {
        public EditText etNombre;
        public EditText etNota;
        public Button btnModificar;
        public Button btnBorrar;

        public AlumnoViewHolder(View itemView) {
            super(itemView);
            // Referencias a los IDs definidos en ViewHolderAlumno.xml
            etNombre = itemView.findViewById(R.id.etNombre);
            etNota = itemView.findViewById(R.id.etNota);
            btnModificar = itemView.findViewById(R.id.btnModificar);
            btnBorrar = itemView.findViewById(R.id.btnBorrar);
        }
    }
}