//Creador: Diego Castillo 
//Fecha: 16/10/2025
//Descripcion: Clase que controla todo nuestro sistema.

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class ControladorHospital {
    private ModeloHospital modelo;
    private VistaHospital vista;
    private Scanner scanner;

    public ControladorHospital(ModeloHospital modelo, VistaHospital vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean continuar = true;
        
        while (continuar) {
            vista.mostrarMenuPrincipal();
            int opcion = leerEntero();
            scanner.nextLine();
            
            switch (opcion) {
                case 1:
                    agregarDoctorGeneral();
                    break;
                case 2:
                    agregarCirujano();
                    break;
                case 3:
                    agregarEnfermero();
                    break;
                case 4:
                    agregarRadiologo();
                    break;
                case 5:
                    agregarFarmaceutico();
                    break;
                case 6:
                    agregarTerapeuta();
                    break;
                case 7:
                    mostrarTodoElPersonal();
                    break;
                case 8:
                    buscarTrabajador();
                    break;
                case 9:
                    mostrarPersonalPorDepartamento();
                    break;
                case 10:
                    crearCitaMedica();
                    break;
                case 11:
                    cambiarEstadoCita();
                    break;
                case 12:
                    reagendarCita();
                    break;
                case 13:
                    mostrarTodasLasCitas();
                    break;
                case 14:
                    mostrarCitasPorEstado();
                    break;
                case 15:
                    mostrarCitasPorTrabajador();
                    break;
                case 16:
                    verificarDisponibilidad();
                    break;
                case 17:
                    detectarConflictos();
                    break;
                case 18:
                    asignacionInteligente();
                    break;
                case 19:
                    reporteNominaDepartamento();
                    break;
                case 20:
                    reporteNominaTotal();
                    break;
                case 21:
                    gestionConflictosAutomatica();
                    break;
                case 22:
                    analisisUtilizacion();
                    break;
                case 23:
                    reportePersonalCompleto();
                    break;
                case 24:
                    reporteCitasPorEstadoYTrabajador();
                    break;
                case 25:
                    analisisFinanciero();
                    break;
                case 26:
                    historialReagendamientos();
                    break;
                case 0:
                    vista.mostrarDespedida();
                    continuar = false;
                    break;
                default:
                    vista.mostrarError("Opción no válida. Intente nuevamente.");
            }
        }
        
        scanner.close();
    }

    private void agregarDoctorGeneral() {
        System.out.println("\n--- AGREGAR DOCTOR GENERAL ---");
        System.out.print("ID de empleado: ");
        String id = scanner.nextLine();
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Departamento: ");
        String depto = scanner.nextLine();
        System.out.print("Años de experiencia: ");
        int exp = leerEntero();
        scanner.nextLine();
        System.out.print("Salario base: ");
        double salario = leerDouble();
        scanner.nextLine();
        System.out.print("Especialización: ");
        String esp = scanner.nextLine();
        System.out.print("Capacidad de pacientes por día: ");
        int capacidad = leerEntero();
        scanner.nextLine();
        System.out.print("Tarifa por consulta: ");
        double tarifa = leerDouble();
        scanner.nextLine();

        DoctorGeneral doctor = new DoctorGeneral(id, nombre, depto, exp, salario, esp, capacidad, tarifa);
        modelo.agregarTrabajador(doctor);
        vista.mostrarExito("Doctor General agregado exitosamente.");
    }

    private void agregarCirujano() {
        System.out.println("\n--- AGREGAR CIRUJANO ---");
        System.out.print("ID de empleado: ");
        String id = scanner.nextLine();
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Departamento: ");
        String depto = scanner.nextLine();
        System.out.print("Años de experiencia: ");
        int exp = leerEntero();
        scanner.nextLine();
        System.out.print("Salario base: ");
        double salario = leerDouble();
        scanner.nextLine();
        System.out.print("Tipo de operaciones: ");
        String tipo = scanner.nextLine();
        System.out.print("Horas de cirugía disponibles: ");
        int horas = leerEntero();
        scanner.nextLine();
        System.out.print("Tarifa por hora: ");
        double tarifa = leerDouble();
        scanner.nextLine();
        System.out.print("Bono por riesgo: ");
        double bono = leerDouble();
        scanner.nextLine();

        Cirujano cirujano = new Cirujano(id, nombre, depto, exp, salario, tipo, horas, tarifa, bono);
        modelo.agregarTrabajador(cirujano);
        vista.mostrarExito("Cirujano agregado exitosamente.");
    }

    private void agregarEnfermero() {
        System.out.println("\n--- AGREGAR ENFERMERO/A ---");
        System.out.print("ID de empleado: ");
        String id = scanner.nextLine();
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Departamento: ");
        String depto = scanner.nextLine();
        System.out.print("Años de experiencia: ");
        int exp = leerEntero();
        scanner.nextLine();
        System.out.print("Salario base: ");
        double salario = leerDouble();
        scanner.nextLine();
        System.out.print("Tipo de turno (diurno/nocturno): ");
        String turno = scanner.nextLine();
        System.out.print("Nivel de certificación: ");
        String nivel = scanner.nextLine();
        System.out.print("Bonificación nocturna: ");
        double bono = leerDouble();
        scanner.nextLine();

        Enfermero enfermero = new Enfermero(id, nombre, depto, exp, salario, turno, nivel, bono);
        modelo.agregarTrabajador(enfermero);
        vista.mostrarExito("Enfermero/a agregado exitosamente.");
    }

    private void agregarRadiologo() {
        System.out.println("\n--- AGREGAR RADIÓLOGO ---");
        System.out.print("ID de empleado: ");
        String id = scanner.nextLine();
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Departamento: ");
        String depto = scanner.nextLine();
        System.out.print("Años de experiencia: ");
        int exp = leerEntero();
        scanner.nextLine();
        System.out.print("Salario base: ");
        double salario = leerDouble();
        scanner.nextLine();
        System.out.print("Equipos certificados: ");
        String equipos = scanner.nextLine();
        System.out.print("Tarifa por estudio: ");
        double tarifa = leerDouble();
        scanner.nextLine();

        Radiologo radiologo = new Radiologo(id, nombre, depto, exp, salario, equipos, tarifa);
        modelo.agregarTrabajador(radiologo);
        vista.mostrarExito("Radiólogo agregado exitosamente.");
    }

    private void agregarFarmaceutico() {
        System.out.println("\n--- AGREGAR FARMACÉUTICO ---");
        System.out.print("ID de empleado: ");
        String id = scanner.nextLine();
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Departamento: ");
        String depto = scanner.nextLine();
        System.out.print("Años de experiencia: ");
        int exp = leerEntero();
        scanner.nextLine();
        System.out.print("Salario base: ");
        double salario = leerDouble();
        scanner.nextLine();
        System.out.print("Límite de prescripciones por día: ");
        int limite = leerEntero();
        scanner.nextLine();
        System.out.print("Licencia para sustancias controladas: ");
        String licencia = scanner.nextLine();

        Farmaceutico farmaceutico = new Farmaceutico(id, nombre, depto, exp, salario, limite, licencia);
        modelo.agregarTrabajador(farmaceutico);
        vista.mostrarExito("Farmacéutico agregado exitosamente.");
    }

    private void agregarTerapeuta() {
        System.out.println("\n--- AGREGAR TERAPEUTA ---");
        System.out.print("ID de empleado: ");
        String id = scanner.nextLine();
        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();
        System.out.print("Departamento: ");
        String depto = scanner.nextLine();
        System.out.print("Años de experiencia: ");
        int exp = leerEntero();
        scanner.nextLine();
        System.out.print("Salario base: ");
        double salario = leerDouble();
        scanner.nextLine();
        System.out.print("Tipo de terapia: ");
        String tipo = scanner.nextLine();
        System.out.print("Duración promedio de sesión (minutos): ");
        int duracion = leerEntero();
        scanner.nextLine();

        Terapeuta terapeuta = new Terapeuta(id, nombre, depto, exp, salario, tipo, duracion);
        modelo.agregarTrabajador(terapeuta);
        vista.mostrarExito("Terapeuta agregado exitosamente.");
    }

    private void mostrarTodoElPersonal() {
        List<TrabajadorMedico> personal = modelo.obtenerTodoElPersonal();
        vista.mostrarListaPersonal(personal);
    }

    private void buscarTrabajador() {
        System.out.print("\nIngrese ID del trabajador: ");
        String id = scanner.nextLine();
        TrabajadorMedico trabajador = modelo.buscarTrabajador(id);
        
        if (trabajador != null) {
            vista.mostrarTrabajador(trabajador);
        } else {
            vista.mostrarError("Trabajador no encontrado.");
        }
    }

    private void mostrarPersonalPorDepartamento() {
        System.out.print("\nIngrese nombre del departamento: ");
        String depto = scanner.nextLine();
        List<TrabajadorMedico> personal = modelo.obtenerPersonalPorDepartamento(depto);
        
        if (!personal.isEmpty()) {
            vista.mostrarListaPersonal(personal);
        } else {
            vista.mostrarError("No se encontró personal en ese departamento.");
        }
    }

    private void crearCitaMedica() {
        System.out.println("\n--- CREAR CITA MÉDICA ---");
        System.out.print("ID de cita: ");
        String idCita = scanner.nextLine();
        System.out.print("Nombre del paciente: ");
        String paciente = scanner.nextLine();
        System.out.print("ID del trabajador asignado: ");
        String idTrabajador = scanner.nextLine();
        
        TrabajadorMedico trabajador = modelo.buscarTrabajador(idTrabajador);
        if (trabajador == null) {
            vista.mostrarError("El trabajador no existe.");
            return;
        }
        
        System.out.print("Fecha y hora (dd/MM/yyyy HH:mm): ");
        String fechaStr = scanner.nextLine();
        LocalDateTime fecha = parsearFecha(fechaStr);
        
        if (fecha == null) {
            vista.mostrarError("Formato de fecha inválido.");
            return;
        }
        
        System.out.print("Tipo de cita (consulta general/cirugía/terapia/diagnóstico): ");
        String tipo = scanner.nextLine();
        
        CitaMedica cita = new CitaMedica(idCita, paciente, idTrabajador, fecha, tipo);
        modelo.agregarCita(cita);
        vista.mostrarExito("Cita médica creada exitosamente.");
    }

    private void cambiarEstadoCita() {
        System.out.print("\nIngrese ID de la cita: ");
        String id = scanner.nextLine();
        CitaMedica cita = modelo.buscarCita(id);
        
        if (cita == null) {
            vista.mostrarError("Cita no encontrada.");
            return;
        }
        
        System.out.println("\nEstados disponibles:");
        System.out.println("1. PROGRAMADA");
        System.out.println("2. CONFIRMADA");
        System.out.println("3. EN_PROGRESO");
        System.out.println("4. COMPLETADA");
        System.out.println("5. CANCELADA");
        System.out.println("6. REAGENDADA");
        System.out.print("Seleccione el nuevo estado: ");
        int opcion = leerEntero();
        scanner.nextLine();
        
        CitaMedica.EstadoCita[] estados = CitaMedica.EstadoCita.values();
        if (opcion >= 1 && opcion <= estados.length) {
            cita.cambiarEstado(estados[opcion - 1]);
            vista.mostrarExito("Estado de la cita actualizado.");
        } else {
            vista.mostrarError("Opción no válida.");
        }
    }

    private void reagendarCita() {
        System.out.print("\nIngrese ID de la cita: ");
        String id = scanner.nextLine();
        System.out.print("Nueva fecha y hora (dd/MM/yyyy HH:mm): ");
        String fechaStr = scanner.nextLine();
        LocalDateTime fecha = parsearFecha(fechaStr);
        
        if (fecha == null) {
            vista.mostrarError("Formato de fecha inválido.");
            return;
        }
        
        if (modelo.reagendarCita(id, fecha)) {
            vista.mostrarExito("Cita reagendada exitosamente.");
        } else {
            vista.mostrarError("No se pudo reagendar. Verifique disponibilidad.");
        }
    }

    private void mostrarTodasLasCitas() {
        List<CitaMedica> citas = modelo.obtenerTodasLasCitas();
        vista.mostrarListaCitas(citas);
    }

    private void mostrarCitasPorEstado() {
        System.out.println("\nEstados disponibles:");
        System.out.println("1. PROGRAMADA");
        System.out.println("2. CONFIRMADA");
        System.out.println("3. EN_PROGRESO");
        System.out.println("4. COMPLETADA");
        System.out.println("5. CANCELADA");
        System.out.println("6. REAGENDADA");
        System.out.print("Seleccione el estado: ");
        int opcion = leerEntero();
        scanner.nextLine();
        
        CitaMedica.EstadoCita[] estados = CitaMedica.EstadoCita.values();
        if (opcion >= 1 && opcion <= estados.length) {
            List<CitaMedica> citas = modelo.obtenerCitasPorEstado(estados[opcion - 1]);
            vista.mostrarListaCitas(citas);
        } else {
            vista.mostrarError("Opción no válida.");
        }
    }

    private void mostrarCitasPorTrabajador() {
        System.out.print("\nIngrese ID del trabajador: ");
        String id = scanner.nextLine();
        List<CitaMedica> citas = modelo.obtenerCitasPorTrabajador(id);
        vista.mostrarListaCitas(citas);
    }

    private void verificarDisponibilidad() {
        System.out.print("\nIngrese ID del trabajador: ");
        String id = scanner.nextLine();
        System.out.print("Fecha y hora (dd/MM/yyyy HH:mm): ");
        String fechaStr = scanner.nextLine();
        LocalDateTime fecha = parsearFecha(fechaStr);
        
        if (fecha == null) {
            vista.mostrarError("Formato de fecha inválido.");
            return;
        }
        
        boolean disponible = modelo.verificarDisponibilidad(id, fecha);
        if (disponible) {
            vista.mostrarExito("El trabajador está disponible en ese horario.");
        } else {
            vista.mostrarError("El trabajador NO está disponible en ese horario.");
        }
    }

    private void detectarConflictos() {
        System.out.print("\nIngrese ID del trabajador: ");
        String id = scanner.nextLine();
        System.out.print("Fecha y hora (dd/MM/yyyy HH:mm): ");
        String fechaStr = scanner.nextLine();
        LocalDateTime fecha = parsearFecha(fechaStr);
        
        if (fecha == null) {
            vista.mostrarError("Formato de fecha inválido.");
            return;
        }
        
        List<String> conflictos = modelo.detectarConflictos(id, fecha);
        vista.mostrarConflictos(conflictos);
    }

    private void asignacionInteligente() {
        System.out.println("\n--- ASIGNACIÓN INTELIGENTE DE PERSONAL ---");
        System.out.print("Especialización requerida: ");
        String esp = scanner.nextLine();
        System.out.print("Fecha y hora (dd/MM/yyyy HH:mm): ");
        String fechaStr = scanner.nextLine();
        LocalDateTime fecha = parsearFecha(fechaStr);
        
        if (fecha == null) {
            vista.mostrarError("Formato de fecha inválido.");
            return;
        }
        
        TrabajadorMedico trabajador = modelo.encontrarPersonalDisponible(esp, fecha);
        if (trabajador != null) {
            vista.mostrarMensaje("\n✓ Personal disponible encontrado:");
            vista.mostrarTrabajador(trabajador);
        } else {
            vista.mostrarError("No hay personal disponible con esa especialización.");
        }
    }

    private void reporteNominaDepartamento() {
        System.out.print("\nIngrese nombre del departamento: ");
        String depto = scanner.nextLine();
        double nomina = modelo.calcularNominaDepartamento(depto);
        vista.mostrarReporteNomina(depto, nomina);
    }

    private void reporteNominaTotal() {
        List<TrabajadorMedico> personal = modelo.obtenerTodoElPersonal();
        double total = modelo.calcularNominaTotal();
        vista.mostrarReporteNominaCompleto(personal, total);
    }

    private void gestionConflictosAutomatica() {
        System.out.print("\nIngrese ID de la cita con conflicto: ");
        String id = scanner.nextLine();
        
        if (modelo.resolverConflictoAutomatico(id)) {
            vista.mostrarExito("Conflicto resuelto automáticamente. Cita reagendada.");
            CitaMedica cita = modelo.buscarCita(id);
            if (cita != null) {
                vista.mostrarCita(cita);
            }
        } else {
            vista.mostrarError("No se pudo resolver el conflicto automáticamente.");
        }
    }

    private void analisisUtilizacion() {
        System.out.print("\nIngrese ID del trabajador: ");
        String id = scanner.nextLine();
        TrabajadorMedico trabajador = modelo.buscarTrabajador(id);
        
        if (trabajador == null) {
            vista.mostrarError("Trabajador no encontrado.");
            return;
        }
        
        int totalCitas = modelo.contarCitasPorTrabajador(id);
        vista.mostrarAnalisisUtilizacion(id, trabajador.getNombreCompleto(), totalCitas);
    }

    private void reportePersonalCompleto() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("REPORTE COMPLETO DE PERSONAL");
        System.out.println("═".repeat(80));
        
        List<TrabajadorMedico> personal = modelo.obtenerTodoElPersonal();
        
        for (TrabajadorMedico trabajador : personal) {
            System.out.println("\n" + trabajador.toString());
            
            if (trabajador instanceof DoctorGeneral) {
                DoctorGeneral doc = (DoctorGeneral) trabajador;
                System.out.println("  → Consultas realizadas: " + doc.getConsultasRealizadas());
                System.out.println("  → Capacidad diaria: " + doc.getCapacidadPacientesPorDia() + " pacientes");
            } else if (trabajador instanceof Cirujano) {
                Cirujano cir = (Cirujano) trabajador;
                System.out.println("  → Horas de cirugía trabajadas: " + cir.getHorasTrabajadas());
                System.out.println("  → Horas disponibles: " + cir.getHorasCirugiaDisponibles());
            } else if (trabajador instanceof Radiologo) {
                Radiologo rad = (Radiologo) trabajador;
                System.out.println("  → Estudios realizados: " + rad.getEstudiosRealizados());
            } else if (trabajador instanceof Farmaceutico) {
                Farmaceutico farm = (Farmaceutico) trabajador;
                System.out.println("  → Prescripciones despachadas: " + farm.getPrescripcionesDespachadas());
                System.out.println("  → Límite diario: " + farm.getLimitePrescripcionesDia());
            } else if (trabajador instanceof Terapeuta) {
                Terapeuta ter = (Terapeuta) trabajador;
                System.out.println("  → Sesiones realizadas: " + ter.getSesionesRealizadas());
            } else if (trabajador instanceof Enfermero) {
                Enfermero enf = (Enfermero) trabajador;
                System.out.println("  → Turno activo: " + enf.getTipoTurno());
            }
        }
        
        System.out.println("\n" + "═".repeat(80));
        vista.mostrarEstadisticas(modelo);
    }

    private void reporteCitasPorEstadoYTrabajador() {
        System.out.println("\n--- REPORTE DE CITAS POR ESTADO Y TRABAJADOR ---");
        
        System.out.println("\n" + "═".repeat(80));
        System.out.println("RESUMEN DE CITAS POR TRABAJADOR");
        System.out.println("═".repeat(80));
        
        for (TrabajadorMedico trabajador : modelo.obtenerTodoElPersonal()) {
            List<CitaMedica> citas = modelo.obtenerCitasPorTrabajador(trabajador.getIdEmpleado());
            
            if (!citas.isEmpty()) {
                System.out.println("\n" + trabajador.getNombreCompleto() + " (" + trabajador.getIdEmpleado() + ")");
                
                int programadas = 0, confirmadas = 0, enProgreso = 0, completadas = 0, canceladas = 0, reagendadas = 0;
                
                for (CitaMedica cita : citas) {
                    switch (cita.getEstado()) {
                        case PROGRAMADA: 
                            programadas++; 
                            break;
                        case CONFIRMADA: 
                            confirmadas++; 
                            break;
                        case EN_PROGRESO: 
                            enProgreso++; 
                            break;
                        case COMPLETADA: 
                            completadas++; 
                            break;
                        case CANCELADA: 
                            canceladas++; 
                            break;
                        case REAGENDADA: 
                            reagendadas++; 
                            break;
                    }
                }
                
                System.out.println("  Programadas: " + programadas + " | Confirmadas: " + confirmadas + 
                                 " | En Progreso: " + enProgreso + " | Completadas: " + completadas +
                                 " | Canceladas: " + canceladas + " | Reagendadas: " + reagendadas);
                System.out.println("  Total: " + citas.size() + " citas");
            }
        }
        System.out.println("═".repeat(80));
    }

    private void analisisFinanciero() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("ANÁLISIS FINANCIERO COMPLETO DEL HOSPITAL");
        System.out.println("═".repeat(80));
        
        List<String> departamentos = modelo.obtenerDepartamentos();
        double totalGeneral = 0.0;
        
        System.out.println("\nNÓMINA POR DEPARTAMENTO:");
        System.out.println("-".repeat(80));
        
        for (String depto : departamentos) {
            double nomina = modelo.calcularNominaDepartamento(depto);
            totalGeneral += nomina;
            System.out.println(String.format("%-30s: Q%.2f", depto, nomina));
        }
        
        System.out.println("-".repeat(80));
        System.out.println(String.format("%-30s: Q%.2f", "NÓMINA TOTAL", totalGeneral));
        
        System.out.println("\n\nDISTRIBUCIÓN POR TIPO DE PERSONAL:");
        System.out.println("-".repeat(80));
        
        double totalDoctores = 0, totalCirujanos = 0, totalEnfermeros = 0;
        double totalRadiologos = 0, totalFarmaceuticos = 0, totalTerapeutas = 0;
        
        for (TrabajadorMedico trabajador : modelo.obtenerTodoElPersonal()) {
            if (trabajador instanceof DoctorGeneral) {
                totalDoctores += trabajador.calcularSalario();
            } else if (trabajador instanceof Cirujano) {
                totalCirujanos += trabajador.calcularSalario();
            } else if (trabajador instanceof Enfermero) {
                totalEnfermeros += trabajador.calcularSalario();
            } else if (trabajador instanceof Radiologo) {
                totalRadiologos += trabajador.calcularSalario();
            } else if (trabajador instanceof Farmaceutico) {
                totalFarmaceuticos += trabajador.calcularSalario();
            } else if (trabajador instanceof Terapeuta) {
                totalTerapeutas += trabajador.calcularSalario();
            }
        }
        
        System.out.println(String.format("Doctores Generales  : Q%.2f", totalDoctores));
        System.out.println(String.format("Cirujanos           : Q%.2f", totalCirujanos));
        System.out.println(String.format("Enfermeros          : Q%.2f", totalEnfermeros));
        System.out.println(String.format("Radiólogos          : Q%.2f", totalRadiologos));
        System.out.println(String.format("Farmacéuticos       : Q%.2f", totalFarmaceuticos));
        System.out.println(String.format("Terapeutas          : Q%.2f", totalTerapeutas));
        
        System.out.println("═".repeat(80));
    }

    private void historialReagendamientos() {
        System.out.println("\n" + "═".repeat(80));
        System.out.println("HISTORIAL DE REAGENDAMIENTOS");
        System.out.println("═".repeat(80));
        
        List<CitaMedica> todasCitas = modelo.obtenerTodasLasCitas();
        boolean hayReagendadas = false;
        
        for (CitaMedica cita : todasCitas) {
            if (cita.getHistorialCambios().contains("REAGENDADA")) {
                hayReagendadas = true;
                System.out.println("\nCita: " + cita.getIdCita());
                System.out.println("Paciente: " + cita.getNombrePaciente());
                System.out.println("Historial: " + cita.getHistorialCambios());
                System.out.println("-".repeat(80));
            }
        }
        
        if (!hayReagendadas) {
            System.out.println("\nNo hay citas reagendadas en el sistema.");
        }
        
        System.out.println("═".repeat(80));
    }

    private int leerEntero() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            return -1;
        }
    }

    private double leerDouble() {
        try {
            return scanner.nextDouble();
        } catch (Exception e) {
            scanner.nextLine();
            return 0.0;
        }
    }

    private LocalDateTime parsearFecha(String fechaStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            return LocalDateTime.parse(fechaStr, formatter);
        } catch (Exception e) {
            return null;
        }
    }
}