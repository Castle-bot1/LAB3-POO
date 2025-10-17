//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripcion: Clase que representa a un trabajador con sus atributos.

public abstract class TrabajadorMedico {
    private String idEmpleado;
    private String nombreCompleto;
    private String departamento;
    private int anosExperiencia;
    private double salarioBase;

    public TrabajadorMedico(String idEmpleado, String nombreCompleto, String departamento, 
                           int anosExperiencia, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombreCompleto = nombreCompleto;
        this.departamento = departamento;
        this.anosExperiencia = anosExperiencia;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();
    public abstract String getTipoEspecializacion();

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(String idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    public void setAnosExperiencia(int anosExperiencia) {
        this.anosExperiencia = anosExperiencia;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Nombre: %s | Depto: %s | Experiencia: %d años | Salario Base: Q%.2f",
                idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
    }
}