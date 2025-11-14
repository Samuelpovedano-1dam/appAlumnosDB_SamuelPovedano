package com.example.appalumnosdb;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AgregarAlumno extends Fragment {

    private AlumnoViewModel alumnoViewModel;
    private NavController navController;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Infla el layout del nuevo alumno
        return inflater.inflate(R.layout.fragment_agregar_alumno, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        alumnoViewModel = new ViewModelProvider(requireActivity()).get(AlumnoViewModel.class);
        navController = Navigation.findNavController(view);

        // Referencias a las vistas
        EditText textoNombre = view.findViewById(R.id.texto_nombre);
        EditText textoNota = view.findViewById(R.id.texto_nota);
        Button botonGuardar = view.findViewById(R.id.boton_guardar);
        Button botonCancelar = view.findViewById(R.id.boton_cancelar);

        // Lógica para guardar el alumno
        botonGuardar.setOnClickListener(v -> {
            String nombre = textoNombre.getText().toString().trim();
            String notaStr = textoNota.getText().toString().trim();

            if (nombre.isEmpty() || notaStr.isEmpty()) {
                Toast.makeText(getContext(), "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                float nota = Float.parseFloat(notaStr);

                // VALIDACIÓN DE RANGO: Comprobar que la nota esté entre 0.00 y 10.00
                if (nota < 0.00f || nota > 10.00f) {
                    Toast.makeText(getContext(), "La nota debe estar entre 0.00 y 10.00", Toast.LENGTH_LONG).show();
                    textoNota.setError("Rango no válido (0.00 - 10.00)");
                    return; // Detiene la ejecución si el rango es incorrecto
                }

                // Si la validación es exitosa
                Alumno nuevoAlumno = new Alumno(nombre, nota);
                alumnoViewModel.insertar(nuevoAlumno); // Inserta en la BD
                navController.popBackStack(); // Vuelve a la lista

            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "La nota debe ser un número decimal válido", Toast.LENGTH_LONG).show();
                textoNota.setError("Formato numérico no válido");
            }
        });

        // Lógica para cancelar
        botonCancelar.setOnClickListener(v -> {
            navController.popBackStack(); // Vuelve a la lista
        });
    }
}