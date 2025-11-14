package com.example.appalumnosdb;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class ListadoAlumnos extends Fragment {

    private AlumnoViewModel alumnoViewModel;
    private NavController navController;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Infla el layout del listado de alumnos [cite: 249]
        return inflater.inflate(R.layout.fragment_listado_alumnos, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Inicializar ViewModel y NavController
        alumnoViewModel = new ViewModelProvider(requireActivity()).get(AlumnoViewModel.class);
        navController = Navigation.findNavController(view);

        // Referencias a las vistas
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView); // [cite: 257]
        FloatingActionButton fab = view.findViewById(R.id.irANuevoAlumno); // [cite: 262]

        // Configurar el Adaptador
        ListadoAlumnosAdapter alumnosAdapter = new ListadoAlumnosAdapter(alumnoViewModel);
        recyclerView.setAdapter(alumnosAdapter);
        // El layoutManager está definido en el XML [cite: 260]

        // Observar el LiveData del ViewModel
        alumnoViewModel.obtener().observe(getViewLifecycleOwner(), alumnos -> {
            alumnosAdapter.establecerLista(alumnos);
        });

        // Configurar el botón para ir a crear un nuevo alumno
        fab.setOnClickListener(v -> {
            // Asume que la acción R.id.action_listadoAlumnosFr_to_nuevoAlumnoFr existe en navegacion_alumnos.xml [cite: 246]
            navController.navigate(R.id.action_listadoAlumnos_to_agregarAlumno);
        });
    }
}