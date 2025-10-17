//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripción: Clase que representa a un Doctor General

public class DoctorGeneral extends TrabajadorMedico {
    private String especializacion;
    private int capacidadPacientesPorDia;
    private double tarifaConsulta;
    private int consultasRealizadas;

    public DoctorGeneral(String idEmpleado, String nombreCompleto, String departamento,
                        int anosExperiencia, double salarioBase, String especializacion,
                        int capacidadPacientesPorDia, double tarifaConsulta) {
        super(idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
        this.especializacion = especializacion;
        this.capacidadPacientesPorDia = capacidadPacientesPorDia;
        this.tarifaConsulta = tarifaConsulta;
        this.consultasRealizadas = 0;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (consultasRealizadas * tarifaConsulta);
    }

    @Override
    public String getTipoEspecializacion() {
        return "Doctor General - " + especializacion;
    }

    public String getEspecializacion() {
        return especializacion;
    }

    public void setEspecializacion(String especializacion) {
        this.especializacion = especializacion;
    }

    public int getCapacidadPacientesPorDia() {
        return capacidadPacientesPorDia;
    }

    public void setCapacidadPacientesPorDia(int capacidadPacientesPorDia) {
        this.capacidadPacientesPorDia = capacidadPacientesPorDia;
    }

    public double getTarifaConsulta() {
        return tarifaConsulta;
    }

    public void setTarifaConsulta(double tarifaConsulta) {
        this.tarifaConsulta = tarifaConsulta;
    }

    public int getConsultasRealizadas() {
        return consultasRealizadas;
    }

    public void setConsultasRealizadas(int consultasRealizadas) {
        this.consultasRealizadas = consultasRealizadas;
    }

    public void agregarConsulta() {
        this.consultasRealizadas++;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tipo: %s | Consultas: %d | Salario Total: Q%.2f",
                getTipoEspecializacion(), consultasRealizadas, calcularSalario());
    }
}
