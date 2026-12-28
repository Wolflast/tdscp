package umu.tds.persistencia;

import umu.tds.modelo.categoria.Categoria;
import umu.tds.modelo.persona.Persona;
import umu.tds.repositorios.RepositorioCategoria;
import umu.tds.repositorios.RepositorioPersona;

public class PruebaPersistencia {
    public static void main(String[] args) {
        // 1. Forzar la creación de la BD y las tablas
        BaseDatos.getInstancia();

        // 2. Insertar una categoría
        Categoria cat = new Categoria("Comida");
        RepositorioCategoria.getInstancia().add(cat);

        // 3. Insertar una persona
        Persona p = new Persona("12345678A", "Juan");
        RepositorioPersona.getInstancia().add(p);

        System.out.println("Datos insertados correctamente");
    }
}