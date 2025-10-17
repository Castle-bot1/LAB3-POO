//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripción: Clase que representa a un Farmaceutico

public class Farmaceutico extends TrabajadorMedico {
    private int limitePrescripcionesDia;
    private String licenciaSustancias;
    private int prescripcionesDespachadas;

    public Farmaceutico(String idEmpleado, String nombreCompleto, String departamento,
                       int anosExperiencia, double salarioBase, int limitePrescripcionesDia,
                       String licenciaSustancias) {
        super(idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
        this.limitePrescripcionesDia = limitePrescripcionesDia;
        this.licenciaSustancias = licenciaSustancias;
        this.prescripcionesDespachadas = 0;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase();
    }

    @Override
    public String getTipoEspecializacion() {
        return "Farmacéutico - Licencia: " + licenciaSustancias;
    }

    public int getLimitePrescripcionesDia() {
        return limitePrescripcionesDia;
    }

    public void setLimitePrescripcionesDia(int limitePrescripcionesDia) {
        this.limitePrescripcionesDia = limitePrescripcionesDia;
    }

    public String getLicenciaSustancias() {
        return licenciaSustancias;
    }

    public void setLicenciaSustancias(String licenciaSustancias) {
        this.licenciaSustancias = licenciaSustancias;
    }

    public int getPrescripcionesDespachadas() {
        return prescripcionesDespachadas;
    }

    public void setPrescripcionesDespachadas(int prescripcionesDespachadas) {
        this.prescripcionesDespachadas = prescripcionesDespachadas;
    }

    public void agregarPrescripcion() {
        this.prescripcionesDespachadas++;
    }

    public boolean puedeDespacharMas() {
        return prescripcionesDespachadas < limitePrescripcionesDia;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tipo: %s | Prescripciones: %d/%d | Salario Total: Q%.2f",
                getTipoEspecializacion(), prescripcionesDespachadas, limitePrescripcionesDia, calcularSalario());
    }
}