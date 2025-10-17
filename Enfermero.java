//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripción: Clase que representa a un Enfermero o Enfermera

public class Enfermero extends TrabajadorMedico {
    private String tipoTurno; // diurno o nocturno
    private String nivelCertificacion;
    private double bonificacionNocturna;
    private boolean turnoNocturnoActivo;

    public Enfermero(String idEmpleado, String nombreCompleto, String departamento,
                    int anosExperiencia, double salarioBase, String tipoTurno,
                    String nivelCertificacion, double bonificacionNocturna) {
        super(idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
        this.tipoTurno = tipoTurno;
        this.nivelCertificacion = nivelCertificacion;
        this.bonificacionNocturna = bonificacionNocturna;
        this.turnoNocturnoActivo = tipoTurno.equalsIgnoreCase("nocturno");
    }

    @Override
    public double calcularSalario() {
        if (turnoNocturnoActivo) {
            return getSalarioBase() + bonificacionNocturna;
        }
        return getSalarioBase();
    }

    @Override
    public String getTipoEspecializacion() {
        return "Enfermero/a - " + nivelCertificacion + " (Turno: " + tipoTurno + ")";
    }

    public String getTipoTurno() {
        return tipoTurno;
    }

    public void setTipoTurno(String tipoTurno) {
        this.tipoTurno = tipoTurno;
        this.turnoNocturnoActivo = tipoTurno.equalsIgnoreCase("nocturno");
    }

    public String getNivelCertificacion() {
        return nivelCertificacion;
    }

    public void setNivelCertificacion(String nivelCertificacion) {
        this.nivelCertificacion = nivelCertificacion;
    }

    public double getBonificacionNocturna() {
        return bonificacionNocturna;
    }

    public void setBonificacionNocturna(double bonificacionNocturna) {
        this.bonificacionNocturna = bonificacionNocturna;
    }

    public boolean isTurnoNocturnoActivo() {
        return turnoNocturnoActivo;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tipo: %s | Bonificación Nocturna: Q%.2f | Salario Total: Q%.2f",
                getTipoEspecializacion(), turnoNocturnoActivo ? bonificacionNocturna : 0.0, calcularSalario());
    }
}