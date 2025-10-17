//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripcion: Clase que muestra al usuario el sistema.

import java.util.List;

public class VistaHospital {

    public void mostrarMenuPrincipal() {
        System.out.println("SISTEMA INTEGRAL DE GESTIÓN HOSPITALARIA");
        System.out.println("----------------------------------------");
        System.out.println("\n--- GESTION DE PERSONAL ---");
        System.out.println("1.  Agregar Doctor General");
        System.out.println("2.  Agregar Cirujano");
        System.out.println("3.  Agregar Enfermero/a");
        System.out.println("4.  Agregar Radiólogo");
        System.out.println("5.  Agregar Farmacéutico");
        System.out.println("6.  Agregar Terapeuta");
        System.out.println("7.  Mostrar Todo el Personal");
        System.out.println("8.  Buscar Trabajador por ID");
        System.out.println("9.  Mostrar Personal por Departamento");
        System.out.println("\n--- GESTION DE CITAS ---");
        System.out.println("10. Crear Cita Médica");
        System.out.println("11. Cambiar Estado de Cita");
        System.out.println("12. Reagendar Cita");
        System.out.println("13. Mostrar Todas las Citas");
        System.out.println("14. Mostrar Citas por Estado");
        System.out.println("15. Mostrar Citas por Trabajador");
        System.out.println("16. Verificar Disponibilidad");
        System.out.println("17. Detectar Conflictos de Horario");
        System.out.println("\n--- OPERACIONES DEL MANAGER ---");
        System.out.println("18. Asignación Inteligente de Personal");
        System.out.println("19. Reporte de Nómina por Departamento");
        System.out.println("20. Reporte de Nómina Total");
        System.out.println("21. Gestión de Conflictos Automática");
        System.out.println("22. Análisis de Utilización del Personal");
        System.out.println("23. Reporte de Personal Completo");
        System.out.println("24. Reporte de Citas por Estado y Trabajador");
        System.out.println("25. Análisis Financiero Completo");
        System.out.println("26. Historial de Reagendamientos");
        System.out.println("\n0.  Salir del Sistema");
        System.out.print("\nSeleccione una opción: ");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String error) {
        System.out.println("ERROR: " + error);
    }

    public void mostrarExito(String mensaje) {
        System.out.println("ÉXITO: " + mensaje);
    }

    public void mostrarTrabajador(TrabajadorMedico trabajador) {
        System.out.println("\n" + "═".repeat(80));
        System.out.println(trabajador.toString());
        System.out.println("═".repeat(80));
    }

    public void mostrarListaPersonal(List<TrabajadorMedico> personal) {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("LISTADO DE PERSONAL MÉDICO");
        System.out.println("═".repeat(80));
        
        if (personal.isEmpty()) {
            System.out.println("No hay personal registrado.");
        } else {
            int contador = 1;
            for (TrabajadorMedico trabajador : personal) {
                System.out.println(contador + ". " + trabajador.toString());
                contador++;
            }
        }
        System.out.println("═".repeat(80));
        System.out.println("Total de trabajadores: " + personal.size());
    }

    public void mostrarCita(CitaMedica cita) {
        System.out.println("\n" + "═".repeat(80));
        System.out.println(cita.toString());
        System.out.println("Historial: " + cita.getHistorialCambios());
        System.out.println("═".repeat(80));
    }

    public void mostrarListaCitas(List<CitaMedica> citas) {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("LISTADO DE CITAS MÉDICAS");
        System.out.println("═".repeat(80));
        
        if (citas.isEmpty()) {
            System.out.println("No hay citas registradas.");
        } else {
            int contador = 1;
            for (CitaMedica cita : citas) {
                System.out.println(contador + ". " + cita.toString());
                contador++;
            }
        }
        System.out.println("═".repeat(80));
        System.out.println("Total de citas: " + citas.size());
    }

    public void mostrarReporteNomina(String departamento, double monto) {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("REPORTE DE NÓMINA - " + departamento.toUpperCase());
        System.out.println("═".repeat(80));
        System.out.println(String.format("Nómina Total: Q%.2f", monto));
        System.out.println("═".repeat(80));
    }

    public void mostrarReporteNominaCompleto(List<TrabajadorMedico> personal, double total) {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("REPORTE DE NÓMINA COMPLETO");
        System.out.println("═".repeat(80));
        
        for (TrabajadorMedico trabajador : personal) {
            System.out.println(String.format("%-15s | %-30s | Salario: Q%.2f",
                    trabajador.getIdEmpleado(),
                    trabajador.getNombreCompleto(),
                    trabajador.calcularSalario()));
        }
        
        System.out.println("═".repeat(80));
        System.out.println(String.format("NÓMINA TOTAL DEL HOSPITAL: Q%.2f", total));
        System.out.println("═".repeat(80));
    }

    public void mostrarConflictos(List<String> conflictos) {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("CONFLICTOS DETECTADOS");
        System.out.println("═".repeat(80));
        
        if (conflictos.isEmpty()) {
            System.out.println("No se detectaron conflictos.");
        } else {
            for (String conflicto : conflictos) {
                System.out.println("⚠ " + conflicto);
            }
        }
        System.out.println("═".repeat(80));
    }

    public void mostrarAnalisisUtilizacion(String idTrabajador, String nombre, int totalCitas) {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("ANÁLISIS DE UTILIZACIÓN");
        System.out.println("═".repeat(80));
        System.out.println("Trabajador: " + nombre + " (ID: " + idTrabajador + ")");
        System.out.println("Total de citas asignadas: " + totalCitas);
        System.out.println("═".repeat(80));
    }

    public void mostrarEstadisticas(ModeloHospital modelo) {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("ESTADÍSTICAS DEL HOSPITAL");
        System.out.println("═".repeat(80));
        System.out.println("Doctores Generales: " + modelo.contarPersonalPorTipo(DoctorGeneral.class));
        System.out.println("Cirujanos: " + modelo.contarPersonalPorTipo(Cirujano.class));
        System.out.println("Enfermeros: " + modelo.contarPersonalPorTipo(Enfermero.class));
        System.out.println("Radiólogos: " + modelo.contarPersonalPorTipo(Radiologo.class));
        System.out.println("Farmacéuticos: " + modelo.contarPersonalPorTipo(Farmaceutico.class));
        System.out.println("Terapeutas: " + modelo.contarPersonalPorTipo(Terapeuta.class));
        System.out.println("═".repeat(80));
    }

    public void mostrarDespedida() {
        System.out.println("\n -------------------------------------------------------------------");
        System.out.println("           Gracias por usar el Sistema de Gestión Hospitalaria        ");
        System.out.println(  "             ¡Que tenga un excelente día!                              ");
    }
}
