//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripción: Clase Principal
//Debo de dar créditos a mi cuñado Hugo Palma, porque me ayudo a realizar parte del codigo y lógica del programa, sin la ayuda de mi cuñado no hubiera logrado entregar este laboratorio.

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        ModeloHospital modelo = new ModeloHospital();
        VistaHospital vista = new VistaHospital();
        ControladorHospital controlador = new ControladorHospital(modelo, vista);
        
        // Cargar datos de ejemplo 
        cargarDatosEjemplo(modelo);
        
        // Mensaje de bienvenida
        vista.mostrarMensaje("\n_____________________________________________________________");
        vista.mostrarMensaje(  "|  BIENVENIDO AL SISTEMA INTEGRAL DE GESTIÓN HOSPITALARIA    |");
        vista.mostrarMensaje(  "|                                                            |");
        vista.mostrarMensaje(  "|  Este sistema permite gestionar personal médico, citas,    |");
        vista.mostrarMensaje(  "|  nóminas, y realizar asignaciones inteligentes             |");
        vista.mostrarMensaje(  "|____________________________________________________________|");
        
        
        controlador.iniciar();
    }
    
    private static void cargarDatosEjemplo(ModeloHospital modelo) {
        // Agregar personal de ejemplo
        
        // Doctores Generales
        DoctorGeneral doc1 = new DoctorGeneral("DOC001", "Dr. Carlos Méndez", 
                "Medicina General", 10, 5000.0, "Medicina Interna", 15, 200.0);
        doc1.setConsultasRealizadas(25);
        
        DoctorGeneral doc2 = new DoctorGeneral("DOC002", "Dra. María López", 
                "Pediatría", 8, 5200.0, "Pediatría General", 12, 180.0);
        doc2.setConsultasRealizadas(18);
        
        // Cirujanos
        Cirujano cir1 = new Cirujano("CIR001", "Dr. Roberto García", 
                "Cirugía", 15, 7000.0, "Cirugía Cardiovascular", 40, 500.0, 2000.0);
        cir1.setHorasTrabajadas(32);
        
        Cirujano cir2 = new Cirujano("CIR002", "Dra. Ana Martínez", 
                "Cirugía", 12, 6800.0, "Cirugía Plástica", 35, 450.0, 1500.0);
        cir2.setHorasTrabajadas(28);
        
        // Enfermeros
        Enfermero enf1 = new Enfermero("ENF001", "Luisa Hernández", 
                "Emergencias", 5, 3500.0, "nocturno", "Certificación Avanzada", 800.0);
        
        Enfermero enf2 = new Enfermero("ENF002", "José Ramírez", 
                "UCI", 7, 3800.0, "diurno", "Especialista en Cuidados Intensivos", 0.0);
        
        Enfermero enf3 = new Enfermero("ENF003", "Carmen Flores", 
                "Pediatría", 6, 3600.0, "nocturno", "Certificación en Pediatría", 750.0);
        
        // Radiólogos
        Radiologo rad1 = new Radiologo("RAD001", "Dr. Miguel Ángel Torres", 
                "Radiología", 9, 5500.0, "Rayos X, TAC, Resonancia Magnética", 150.0);
        rad1.setEstudiosRealizados(45);
        
        Radiologo rad2 = new Radiologo("RAD002", "Dra. Patricia Gómez", 
                "Radiología", 11, 5700.0, "Ultrasonido, Mamografía", 140.0);
        rad2.setEstudiosRealizados(38);
        
        // Farmacéuticos
        Farmaceutico farm1 = new Farmaceutico("FAR001", "Lic. Fernando Castro", 
                "Farmacia", 6, 4000.0, 100, "Tipo A - Sustancias Controladas");
        farm1.setPrescripcionesDespachadas(67);
        
        Farmaceutico farm2 = new Farmaceutico("FAR002", "Lic. Sandra Morales", 
                "Farmacia", 4, 3800.0, 80, "Tipo B - General");
        farm2.setPrescripcionesDespachadas(52);
        
        // Terapeutas
        Terapeuta ter1 = new Terapeuta("TER001", "Lic. Diego Ruiz", 
                "Rehabilitación", 7, 4200.0, "Fisioterapia", 60);
        ter1.setSesionesRealizadas(34);
        
        Terapeuta ter2 = new Terapeuta("TER002", "Lic. Gabriela Vásquez", 
                "Psicología", 5, 4500.0, "Psicoterapia Cognitiva", 50);
        ter2.setSesionesRealizadas(28);
        
        // Agregar todo el personal al modelo
        modelo.agregarTrabajador(doc1);
        modelo.agregarTrabajador(doc2);
        modelo.agregarTrabajador(cir1);
        modelo.agregarTrabajador(cir2);
        modelo.agregarTrabajador(enf1);
        modelo.agregarTrabajador(enf2);
        modelo.agregarTrabajador(enf3);
        modelo.agregarTrabajador(rad1);
        modelo.agregarTrabajador(rad2);
        modelo.agregarTrabajador(farm1);
        modelo.agregarTrabajador(farm2);
        modelo.agregarTrabajador(ter1);
        modelo.agregarTrabajador(ter2);
        
        // Agregar citas de ejemplo
        LocalDateTime ahora = LocalDateTime.now();
        
        CitaMedica cita1 = new CitaMedica("CIT001", "Juan Pérez", "DOC001", 
                ahora.plusDays(1).withHour(9).withMinute(0), "consulta general");
        cita1.cambiarEstado(CitaMedica.EstadoCita.CONFIRMADA);
        
        CitaMedica cita2 = new CitaMedica("CIT002", "María González", "DOC002", 
                ahora.plusDays(1).withHour(10).withMinute(0), "consulta general");
        cita2.cambiarEstado(CitaMedica.EstadoCita.PROGRAMADA);
        
        CitaMedica cita3 = new CitaMedica("CIT003", "Pedro Rodríguez", "CIR001", 
                ahora.plusDays(2).withHour(14).withMinute(0), "cirugía");
        cita3.cambiarEstado(CitaMedica.EstadoCita.CONFIRMADA);
        
        CitaMedica cita4 = new CitaMedica("CIT004", "Laura Sánchez", "RAD001", 
                ahora.plusDays(1).withHour(11).withMinute(30), "diagnóstico");
        cita4.cambiarEstado(CitaMedica.EstadoCita.COMPLETADA);
        
        CitaMedica cita5 = new CitaMedica("CIT005", "Carlos Morales", "TER001", 
                ahora.plusDays(1).withHour(15).withMinute(0), "terapia");
        cita5.cambiarEstado(CitaMedica.EstadoCita.EN_PROGRESO);
        
        CitaMedica cita6 = new CitaMedica("CIT006", "Ana Jiménez", "DOC001", 
                ahora.plusDays(3).withHour(9).withMinute(0), "consulta general");
        cita6.cambiarEstado(CitaMedica.EstadoCita.PROGRAMADA);
        
        CitaMedica cita7 = new CitaMedica("CIT007", "Roberto Castro", "CIR002", 
                ahora.plusDays(4).withHour(10).withMinute(0), "cirugía");
        cita7.cambiarEstado(CitaMedica.EstadoCita.CANCELADA);
        
        CitaMedica cita8 = new CitaMedica("CIT008", "Isabel Ramírez", "TER002", 
                ahora.plusDays(2).withHour(16).withMinute(0), "terapia");
        cita8.cambiarEstado(CitaMedica.EstadoCita.REAGENDADA);
        
        // Agregar todas las citas al modelo
        modelo.agregarCita(cita1);
        modelo.agregarCita(cita2);
        modelo.agregarCita(cita3);
        modelo.agregarCita(cita4);
        modelo.agregarCita(cita5);
        modelo.agregarCita(cita6);
        modelo.agregarCita(cita7);
        modelo.agregarCita(cita8);
    }
}