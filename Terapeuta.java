//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripción: Clase que representa a un Terapeuta

public class Terapeuta extends TrabajadorMedico {
    private String tipoTerapia;
    private int duracionPromedioSesion; // en minutos
    private int sesionesRealizadas;

    public Terapeuta(String idEmpleado, String nombreCompleto, String departamento,
                    int anosExperiencia, double salarioBase, String tipoTerapia,
                    int duracionPromedioSesion) {
        super(idEmpleado, nombreCompleto, departamento, anosExperiencia, salarioBase);
        this.tipoTerapia = tipoTerapia;
        this.duracionPromedioSesion = duracionPromedioSesion;
        this.sesionesRealizadas = 0;
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase();
    }

    @Override
    public String getTipoEspecializacion() {
        return "Terapeuta - " + tipoTerapia + " (Sesión: " + duracionPromedioSesion + " min)";
    }

    public String getTipoTerapia() {
        return tipoTerapia;
    }

    public void setTipoTerapia(String tipoTerapia) {
        this.tipoTerapia = tipoTerapia;
    }

    public int getDuracionPromedioSesion() {
        return duracionPromedioSesion;
    }

    public void setDuracionPromedioSesion(int duracionPromedioSesion) {
        this.duracionPromedioSesion = duracionPromedioSesion;
    }

    public int getSesionesRealizadas() {
        return sesionesRealizadas;
    }

    public void setSesionesRealizadas(int sesionesRealizadas) {
        this.sesionesRealizadas = sesionesRealizadas;
    }

    public void agregarSesion() {
        this.sesionesRealizadas++;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Tipo: %s | Sesiones: %d | Salario Total: Q%.2f",
                getTipoEspecializacion(), sesionesRealizadas, calcularSalario());
    }
}
