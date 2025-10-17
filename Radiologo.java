//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripción: Clase que representa a un Radiologo

public class Radiologo extends TrabajadorMedico {
    private String equiposCertificados;
    private double tarifaPorEstudio;
    private int estudiosRealizados;

    public Radiologo(String idEmpleado, String nombreCompleto, String departamento,
                    int anosExperiencia, double salarioBase, String equiposCertificados,
                    double tarifaPorEstudio) {
        super(idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
        this.equiposCertificados = equiposCertificados;
        this.tarifaPorEstudio = tarifaPorEstudio;
        this.estudiosRealizados = 0;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (estudiosRealizados * tarifaPorEstudio);
    }

    @Override
    public String getTipoEspecializacion() {
        return "Radiólogo - Equipos: " + equiposCertificados;
    }

    public String getEquiposCertificados() {
        return equiposCertificados;
    }

    public void setEquiposCertificados(String equiposCertificados) {
        this.equiposCertificados = equiposCertificados;
    }

    public double getTarifaPorEstudio() {
        return tarifaPorEstudio;
    }

    public void setTarifaPorEstudio(double tarifaPorEstudio) {
        this.tarifaPorEstudio = tarifaPorEstudio;
    }

    public int getEstudiosRealizados() {
        return estudiosRealizados;
    }

    public void setEstudiosRealizados(int estudiosRealizados) {
        this.estudiosRealizados = estudiosRealizados;
    }

    public void agregarEstudio() {
        this.estudiosRealizados++;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tipo: %s | Estudios: %d | Salario Total: Q%.2f",
                getTipoEspecializacion(), estudiosRealizados, calcularSalario());
    }
}