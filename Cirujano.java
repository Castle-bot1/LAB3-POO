//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripción: Clase que representa a un Cirujano

public class Cirujano extends TrabajadorMedico {
    private String tipoOperaciones;
    private int horasCirugiaDisponibles;
    private double tarifaPorHora;
    private double bonoRiesgo;
    private int horasTrabajadas;

    public Cirujano(String idEmpleado, String nombreCompleto, String departamento,
                   int anosExperiencia, double salarioBase, String tipoOperaciones,
                   int horasCirugiaDisponibles, double tarifaPorHora, double bonoRiesgo) {
        super(idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
        this.tipoOperaciones = tipoOperaciones;
        this.horasCirugiaDisponibles = horasCirugiaDisponibles;
        this.tarifaPorHora = tarifaPorHora;
        this.bonoRiesgo = bonoRiesgo;
        this.horasTrabajadas = 0;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (horasTrabajadas * tarifaPorHora) + bonoRiesgo;
    }

    @Override
    public String getTipoEspecializacion() {
        return "Cirujano - " + tipoOperaciones;
    }

    public String getTipoOperaciones() {
        return tipoOperaciones;
    }

    public void setTipoOperaciones(String tipoOperaciones) {
        this.tipoOperaciones = tipoOperaciones;
    }

    public int getHorasCirugiaDisponibles() {
        return horasCirugiaDisponibles;
    }

    public void setHorasCirugiaDisponibles(int horasCirugiaDisponibles) {
        this.horasCirugiaDisponibles = horasCirugiaDisponibles;
    }

    public double getTarifaPorHora() {
        return tarifaPorHora;
    }

    public void setTarifaPorHora(double tarifaPorHora) {
        this.tarifaPorHora = tarifaPorHora;
    }

    public double getBonoRiesgo() {
        return bonoRiesgo;
    }

    public void setBonoRiesgo(double bonoRiesgo) {
        this.bonoRiesgo = bonoRiesgo;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public void agregarHorasCirugia(int horas) {
        this.horasTrabajadas += horas;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tipo: %s | Horas Trabajadas: %d | Bono Riesgo: Q%.2f | Salario Total: Q%.2f",
                getTipoEspecializacion(), horasTrabajadas, bonoRiesgo, calcularSalario());
    }
}