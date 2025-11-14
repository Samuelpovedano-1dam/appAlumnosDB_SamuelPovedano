package com.example.appalumnosdb;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Alumno.class}, version = 1)
public abstract class DataBase extends RoomDatabase
{
    private static volatile DataBase INSTANCIA;
    public abstract AlumnoDao getAlumnoDao();
    public static DataBase obtenerInstancia(final Context
                                                          context) {
        if (INSTANCIA == null) {
            synchronized (DataBase.class) {
                if (INSTANCIA == null) {
                    INSTANCIA = Room.databaseBuilder(context,
                                    DataBase.class,
                                    "alumnos.db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCIA;
    }
}
