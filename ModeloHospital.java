//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripción: Clase que representa la logistica de un Hospital.

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class ModeloHospital {
    private List<TrabajadorMedico> personal;
    private List<CitaMedica> citas;

    public ModeloHospital() {
        this.personal = new ArrayList<>();
        this.citas = new ArrayList<>();
    }

    // Organización del personal médico
    public void agregarTrabajador(TrabajadorMedico trabajador) {
        personal.add(trabajador);
    }

    public TrabajadorMedico buscarTrabajador(String idEmpleado) {
        for (TrabajadorMedico trabajador : personal) {
            if (trabajador.getIdEmpleado().equals(idEmpleado)) {
                return trabajador;
            }
        }
        return null;
    }

    public List<TrabajadorMedico> obtenerTodoElPersonal() {
        return new ArrayList<>(personal);
    }

    public List<TrabajadorMedico> obtenerPersonalPorDepartamento(String departamento) {
        List<TrabajadorMedico> resultado = new ArrayList<>();
        for (TrabajadorMedico trabajador : personal) {
            if (trabajador.getDepartamento().equalsIgnoreCase(departamento)) {
                resultado.add(trabajador);
            }
        }
        return resultado;
    }

    // Gestión de las Citas Médicas
    public void agregarCita(CitaMedica cita) {
        citas.add(cita);
    }

    public CitaMedica buscarCita(String idCita) {
        for (CitaMedica cita : citas) {
            if (cita.getIdCita().equals(idCita)) {
                return cita;
            }
        }
        return null;
    }

    public List<CitaMedica> obtenerTodasLasCitas() {
        return new ArrayList<>(citas);
    }

    public List<CitaMedica> obtenerCitasPorEstado(CitaMedica.EstadoCita estado) {
        List<CitaMedica> resultado = new ArrayList<>();
        for (CitaMedica cita : citas) {
            if (cita.getEstado() == estado) {
                resultado.add(cita);
            }
        }
        return resultado;
    }

    public List<CitaMedica> obtenerCitasPorTrabajador(String idTrabajador) {
        List<CitaMedica> resultado = new ArrayList<>();
        for (CitaMedica cita : citas) {
            if (cita.getIdTrabajadorAsignado().equals(idTrabajador)) {
                resultado.add(cita);
            }
        }
        return resultado;
    }

    // Sistema de Reagendamiento de las Citas
    public boolean verificarDisponibilidad(String idTrabajador, LocalDateTime fechaHora) {
        for (CitaMedica cita : citas) {
            if (cita.getIdTrabajadorAsignado().equals(idTrabajador) &&
                cita.getFechaHora().equals(fechaHora) &&
                (cita.getEstado() == CitaMedica.EstadoCita.PROGRAMADA ||
                 cita.getEstado() == CitaMedica.EstadoCita.CONFIRMADA)) {
                return false;
            }
        }
        return true;
    }

    public List<String> detectarConflictos(String idTrabajador, LocalDateTime fechaHora) {
        List<String> conflictos = new ArrayList<>();
        for (CitaMedica cita : citas) {
            if (cita.getIdTrabajadorAsignado().equals(idTrabajador) &&
                cita.getFechaHora().equals(fechaHora) &&
                (cita.getEstado() == CitaMedica.EstadoCita.PROGRAMADA ||
                 cita.getEstado() == CitaMedica.EstadoCita.CONFIRMADA)) {
                conflictos.add("Conflicto con cita " + cita.getIdCita() + " del paciente " + cita.getNombrePaciente());
            }
        }
        return conflictos;
    }

    public boolean reagendarCita(String idCita, LocalDateTime nuevaFecha) {
        CitaMedica cita = buscarCita(idCita);
        if (cita != null) {
            if (verificarDisponibilidad(cita.getIdTrabajadorAsignado(), nuevaFecha)) {
                cita.reagendar(nuevaFecha);
                return true;
            }
        }
        return false;
    }

    // Asignaciones del personal médico
    public TrabajadorMedico encontrarPersonalDisponible(String especializacion, LocalDateTime fechaHora) {
        for (TrabajadorMedico trabajador : personal) {
            if (trabajador.getTipoEspecializacion().contains(especializacion)) {
                if (verificarDisponibilidad(trabajador.getIdEmpleado(), fechaHora)) {
                    return trabajador;
                }
            }
        }
        return null;
    }

    // Cálculo de Nómina por Departamento
    public double calcularNominaDepartamento(String departamento) {
        double total = 0.0;
        for (TrabajadorMedico trabajador : personal) {
            if (trabajador.getDepartamento().equalsIgnoreCase(departamento)) {
                total += trabajador.calcularSalario();
            }
        }
        return total;
    }

    public double calcularNominaTotal() {
        double total = 0.0;
        for (TrabajadorMedico trabajador : personal) {
            total += trabajador.calcularSalario();
        }
        return total;
    }

    // Análisis de Utilización
    public int contarCitasPorTrabajador(String idTrabajador) {
        int contador = 0;
        for (CitaMedica cita : citas) {
            if (cita.getIdTrabajadorAsignado().equals(idTrabajador)) {
                contador++;
            }
        }
        return contador;
    }

    // Gestión paraConflictos de Horarios
    public boolean resolverConflictoAutomatico(String idCita) {
        CitaMedica cita = buscarCita(idCita);
        if (cita == null) return false;

        LocalDateTime fechaOriginal = cita.getFechaHora();
        
        // Intento de reagendar 1 hora después
        for (int i = 1; i <= 8; i++) {
            LocalDateTime nuevaFecha = fechaOriginal.plusHours(i);
            if (verificarDisponibilidad(cita.getIdTrabajadorAsignado(), nuevaFecha)) {
                cita.reagendar(nuevaFecha);
                return true;
            }
        }
        return false;
    }

    // Obtengo la lista de departamentos únicos
    public List<String> obtenerDepartamentos() {
        List<String> departamentos = new ArrayList<>();
        for (TrabajadorMedico trabajador : personal) {
            if (!departamentos.contains(trabajador.getDepartamento())) {
                departamentos.add(trabajador.getDepartamento());
            }
        }
        return departamentos;
    }

    // Las Estadísticas
    public int contarPersonalPorTipo(Class<?> tipo) {
        int contador = 0;
        for (TrabajadorMedico trabajador : personal) {
            if (tipo.isInstance(trabajador)) {
                contador++;
            }
        }
        return contador;
    }
}