//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripción: Clase que representa a una cita médica en el hospital.

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CitaMedica {
    private String idCita;
    private String nombrePaciente;
    private String idTrabajadorAsignado;
    private LocalDateTime fechaHora;
    private String tipoCita; // consulta general, cirugía, terapia, diagnóstico
    private EstadoCita estado;
    private String historialCambios;

    public enum EstadoCita {
        PROGRAMADA, CONFIRMADA, EN_PROGRESO, COMPLETADA, CANCELADA, REAGENDADA
    }

    public CitaMedica(String idCita, String nombrePaciente, String idTrabajadorAsignado,
                     LocalDateTime fechaHora, String tipoCita) {
        this.idCita = idCita;
        this.nombrePaciente = nombrePaciente;
        this.idTrabajadorAsignado = idTrabajadorAsignado;
        this.fechaHora = fechaHora;
        this.tipoCita = tipoCita;
        this.estado = EstadoCita.PROGRAMADA;
        this.historialCambios = "Creada: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public void cambiarEstado(EstadoCita nuevoEstado) {
        this.estado = nuevoEstado;
        this.historialCambios += " | " + nuevoEstado + ": " + 
                                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public void reagendar(LocalDateTime nuevaFecha) {
        this.fechaHora = nuevaFecha;
        cambiarEstado(EstadoCita.REAGENDADA);
    }

    public String getIdCita() {
        return idCita;
    }

    public void setIdCita(String idCita) {
        this.idCita = idCita;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public String getIdTrabajadorAsignado() {
        return idTrabajadorAsignado;
    }

    public void setIdTrabajadorAsignado(String idTrabajadorAsignado) {
        this.idTrabajadorAsignado = idTrabajadorAsignado;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getTipoCita() {
        return tipoCita;
    }

    public void setTipoCita(String tipoCita) {
        this.tipoCita = tipoCita;
    }

    public EstadoCita getEstado() {
        return estado;
    }

    public void setEstado(EstadoCita estado) {
        this.estado = estado;
    }

    public String getHistorialCambios() {
        return historialCambios;
    }

    @Override
    public String toString() {
        return String.format("Cita ID: %s | Paciente: %s | Médico ID: %s | Fecha: %s | Tipo: %s | Estado: %s",
                idCita, nombrePaciente, idTrabajadorAsignado, 
                fechaHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                tipoCita, estado);
    }
}
