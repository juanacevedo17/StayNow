package view;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
import Controlador.ControladorStayNow;
import Model.Hotel;
import Model.Apartamento;
import Model.Cabaña;
import Model.Reserva;
import Model.Pago;
import java.util.List;


/**
 * Clase principal que representa la interfaz de usuario del sistema StayNow
 * @author juan acevedo
 */
public class AppStayNow {
    private ControladorStayNow controlador;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter;
    
    /**
     * Constructor de la aplicación
     */
    public AppStayNow() {
        this.controlador = new ControladorStayNow();
        this.scanner = new Scanner(System.in);
        this.dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    }
    
    /**
     * Método principal que inicia la aplicación
     */
    public void iniciar() {
        System.out.println("=== BIENVENIDO A STAYNOW - SISTEMA DE GESTIÓN DE RESERVAS ===");
        
        while (true) {
            mostrarMenuPrincipal();
            int opcion = leerEntero();
            
            switch (opcion) {
                case 1:
                    registrarCliente();
                    break;
                case 2:
                    registrarAlojamiento();
                    break;
                case 3:
                    crearReserva();
                    break;
                case 4:
                    mostrarReservas();
                    break;
                case 5:
                    registrarPago();
                    break;
                case 6:
                    exportarDatosCSV();
                    break;
                case 7:
                    System.out.println("¡Gracias por usar StayNow!");
                    return;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
    }
    
    /**
     * Muestra el menú principal
     */
    private void mostrarMenuPrincipal() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Registrar cliente");
        System.out.println("2. Registrar alojamiento");
        System.out.println("3. Crear reserva");
        System.out.println("4. Mostrar reservas");
        System.out.println("5. Registrar pago");
        System.out.println("6. Exportar datos CSV");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }
    
    /**
     * Registra un nuevo cliente
     */
    private void registrarCliente() {
        System.out.println("\n--- REGISTRAR CLIENTE ---");
        System.out.print("ID del cliente: ");
        String id = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        controlador.registrarCliente(id, nombre, email);
    }
    
    /**
     * Registra un nuevo alojamiento
     */
    private void registrarAlojamiento() {
        System.out.println("\n--- REGISTRAR ALOJAMIENTO ---");
        System.out.println("1. Hotel");
        System.out.println("2. Apartamento");
        System.out.println("3. Cabaña");
        System.out.print("Seleccione tipo de alojamiento: ");
        
        int tipo = leerEntero();
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Ubicación: ");
        String ubicacion = scanner.nextLine();
        System.out.print("Precio por noche: ");
        double precio = leerDouble();
        
        try {
            switch (tipo) {
                case 1: // Hotel
                    System.out.print("Estrellas (1-5): ");
                    int estrellas = leerEntero();
                    System.out.print("¿Incluye desayuno? (true/false): ");
                    boolean desayuno = leerBoolean();
                    controlador.registrarAlojamiento(new Hotel(codigo, nombre, ubicacion, precio, estrellas, desayuno));
                    break;
                case 2: // Apartamento
                    System.out.print("Número de habitaciones: ");
                    int habitaciones = leerEntero();
                    System.out.print("¿Tiene parqueadero? (true/false): ");
                    boolean parqueadero = leerBoolean();
                    controlador.registrarAlojamiento(new Apartamento(codigo, nombre, ubicacion, precio, habitaciones, parqueadero));
                    break;
                case 3: // Cabaña
                    System.out.print("Zona: ");
                    String zona = scanner.nextLine();
                    System.out.print("Capacidad de personas: ");
                    int capacidad = leerEntero();
                    controlador.registrarAlojamiento(new Cabaña(codigo, nombre, ubicacion, precio, zona, capacidad));
                    break;
                default:
                    System.out.println("Tipo de alojamiento inválido.");
            }
        } catch (Exception e) {
            System.out.println("Error al registrar alojamiento: " + e.getMessage());
        }
    }
    
    /**
     * Crea una nueva reserva
     */
    private void crearReserva() {
        System.out.println("\n--- CREAR RESERVA ---");
        
        // Mostrar clientes disponibles
        System.out.println("Clientes disponibles:");
        controlador.getClientes().forEach(System.out::println);
        System.out.print("ID del cliente: ");
        String idCliente = scanner.nextLine();
        
        // Mostrar alojamientos disponibles
        System.out.println("\nAlojamientos disponibles:");
        controlador.getAlojamientos().forEach(System.out::println);
        System.out.print("Código del alojamiento: ");
        String codigoAlojamiento = scanner.nextLine();
        
        try {
            System.out.print("Fecha de entrada (dd/MM/yyyy): ");
            LocalDate fechaEntrada = leerFecha();
            System.out.print("Fecha de salida (dd/MM/yyyy): ");
            LocalDate fechaSalida = leerFecha();
            
            Reserva reserva = controlador.crearReserva(idCliente, codigoAlojamiento, fechaEntrada, fechaSalida);
            System.out.println("Reserva creada exitosamente!");
            System.out.println("Detalles: " + reserva);
            
        } catch (Exception e) {
            System.out.println("Error al crear reserva: " + e.getMessage());
        }
    }
    
    /**
     * Muestra todas las reservas
     */
    private void mostrarReservas() {
        System.out.println("\n--- RESERVAS REGISTRADAS ---");
        List<Reserva> reservas = controlador.getReservas();
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
        } else {
            reservas.forEach(System.out::println);
        }
    }
    
    /**
     * Registra un pago para una reserva
     */
    private void registrarPago() {
        System.out.println("\n--- REGISTRAR PAGO ---");
        
        // Mostrar reservas pendientes
        System.out.println("Reservas pendientes de pago:");
        controlador.getReservas().stream()
            .filter(r -> "PENDIENTE".equals(r.getEstado()))
            .forEach(System.out::println);
        
        System.out.print("ID de la reserva: ");
        String idReserva = scanner.nextLine();
        System.out.print("Método de pago (EFECTIVO/TARJETA/TRANSFERENCIA): ");
        String metodoPago = scanner.nextLine();
        
        try {
            Pago pago = controlador.registrarPago(idReserva, metodoPago);
            System.out.println("Pago registrado exitosamente!");
            System.out.println("Detalles: " + pago);
            
        } catch (Exception e) {
            System.out.println("Error al registrar pago: " + e.getMessage());
        }
    }
    
    /**
     * Exporta todos los datos a archivos CSV
     */
    private void exportarDatosCSV() {
        System.out.println("\n--- EXPORTAR DATOS CSV ---");
        controlador.guardarDatosCSV();
    }
    
    // Métodos auxiliares para lectura de datos
    private int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Por favor, ingrese un número válido: ");
            }
        }
    }
    
    private double leerDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Por favor, ingrese un número válido: ");
            }
        }
    }
    
    private boolean leerBoolean() {
        while (true) {
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("true") || input.equals("1") || input.equals("sí") || input.equals("si")) {
                return true;
            } else if (input.equals("false") || input.equals("0") || input.equals("no")) {
                return false;
            } else {
                System.out.print("Por favor, ingrese 'true' o 'false': ");
            }
        }
    }
    
    private LocalDate leerFecha() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return LocalDate.parse(input, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.print("Formato de fecha inválido. Use dd/MM/yyyy: ");
            }
        }
    }
    
    /**
     * Método principal que inicia la aplicación
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        AppStayNow app = new AppStayNow();
        app.iniciar();
    }
}