package com.citas.principal;

import com.citas.dao.PacienteDAO;
import com.citas.modelo.Paciente;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PacienteDAO dao = new PacienteDAO();

        System.out.println("--- 1. PROBANDO INSERCIÓN (CREATE) ---");
        Paciente nuevoPaciente = new Paciente("10203040", "Carlos", "Mendoza", "3115551234", "carlos@correo.com");
        if (dao.insertar(nuevoPaciente)) {
            System.out.println("¡Paciente registrado con éxito!");
        }

        System.out.println("\n--- 2. PROBANDO LECTURA (READ) ---");
        List<Paciente> lista = dao.listar();
        for (Paciente p : lista) {
            System.out.println("ID: " + p.getIdPaciente() + " | " + p.getNombre() + " " + p.getApellido() + " | Doc: " + p.getDocumento());
        }

        // NOTA: Para probar Update y Delete, necesitamos saber qué ID asignó la base de datos.
        // Si tu lista no está vacía y el primer paciente tiene ID 1, puedes descomentar las líneas de abajo:
        
        /*
        System.out.println("\n--- 3. PROBANDO ACTUALIZACIÓN (UPDATE) ---");
        if (!lista.isEmpty()) {
            Paciente pacienteAEditar = lista.get(0);
            pacienteAEditar.setTelefono("3009998877"); // Cambiamos el teléfono
            if (dao.actualizar(pacienteAEditar)) {
                System.out.println("¡Paciente actualizado correctamente!");
            }
        }
        */
    }
}