package Controlador;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import Model.Alojamiento;   
import Model.Cliente;
import Model.Reserva;
import Model.Pago;
import Model.Hotel;
import Model.Apartamento;
import Model.Cabaña;
import Excepciones.ClienteNoEncontradoException;
import Excepciones.AlojamientoNoEncontradoException;
import Excepciones.FechaInvalidaException;

/**
 * Controlador principal del sistema StayNow que gestiona la lógica de negocio
 * @author juan acevedo
 */
public class ControladorStayNow {
    private List<Cliente> clientes;
    private List<Alojamiento> alojamientos;
    private List<Reserva> reservas;
    private List<Pago> pagos;
    
    private static final String ARCHIVO_CLIENTES = "clientes.csv";
    private static final String ARCHIVO_ALOJAMIENTOS = "alojamientos.csv";
    private static final String ARCHIVO_RESERVAS = "reservas.csv";
    private static final String ARCHIVO_PAGOS = "pagos.csv";
    
    /**
     * Constructor del controlador
     */
    public ControladorStayNow() {
        this.clientes = new ArrayList<>();
        this.alojamientos = new ArrayList<>();
        this.reservas = new ArrayList<>();
        this.pagos = new ArrayList<>();
        cargarDatosCSV();
    }
    
    /**
     * Registra un nuevo cliente en el sistema
     * @param id ID del cliente
     * @param nombre Nombre del cliente
     * @param email Email del cliente
     */
    public void registrarCliente(String id, String nombre, String email) {
        Cliente cliente = new Cliente(id, nombre, email);
        clientes.add(cliente);
        System.out.println("Cliente registrado exitosamente: " + cliente);
    }
    
    /**
     * Registra un nuevo alojamiento en el sistema
     * @param alojamiento Alojamiento a registrar
     */
    public void registrarAlojamiento(Alojamiento alojamiento) {
        alojamientos.add(alojamiento);
        System.out.println("Alojamiento registrado exitosamente: " + alojamiento);
    }
    
    /**
     * Crea una nueva reserva en el sistema
     * @param idCliente ID del cliente
     * @param codigoAlojamiento Código del alojamiento
     * @param fechaEntrada Fecha de entrada
     * @param fechaSalida Fecha de salida
     * @return Reserva creada
     * @throws ClienteNoEncontradoException Si el cliente no existe
     * @throws AlojamientoNoEncontradoException Si el alojamiento no existe
     * @throws FechaInvalidaException Si las fechas son inválidas
     */
    public Reserva crearReserva(String idCliente, String codigoAlojamiento, 
                               LocalDate fechaEntrada, LocalDate fechaSalida) 
            throws ClienteNoEncontradoException, AlojamientoNoEncontradoException, FechaInvalidaException {
        
        Cliente cliente = buscarCliente(idCliente);
        Alojamiento alojamiento = buscarAlojamiento(codigoAlojamiento);
        
        Reserva reserva = new Reserva(cliente, alojamiento, fechaEntrada, fechaSalida);
        reservas.add(reserva);
        
        System.out.println("Reserva creada exitosamente: " + reserva);
        return reserva;
    }
    
    /**
     * Registra un pago para una reserva
     * @param idReserva ID de la reserva
     * @param metodoPago Método de pago utilizado
     * @return Pago registrado
     * @throws Exception Si la reserva no existe
     */
    public Pago registrarPago(String idReserva, String metodoPago) throws Exception {
        Reserva reserva = buscarReserva(idReserva);
        
        Pago pago = new Pago(reserva, metodoPago);
        if (pago.registrarPago()) {
            pagos.add(pago);
            System.out.println("Pago registrado exitosamente: " + pago);
            return pago;
        } else {
            throw new Exception("Error al procesar el pago");
        }
    }
    
    /**
     * Busca un cliente por ID
     * @param idCliente ID del cliente
     * @return Cliente encontrado
     * @throws ClienteNoEncontradoException Si el cliente no existe
     */
    public Cliente buscarCliente(String idCliente) throws ClienteNoEncontradoException {
        return clientes.stream()
            .filter(c -> c.getId().equals(idCliente))
            .findFirst()
            .orElseThrow(() -> new ClienteNoEncontradoException("Cliente no encontrado: " + idCliente));
    }
    
    /**
     * Busca un alojamiento por código
     * @param codigoAlojamiento Código del alojamiento
     * @return Alojamiento encontrado
     * @throws AlojamientoNoEncontradoException Si el alojamiento no existe
     */
    public Alojamiento buscarAlojamiento(String codigoAlojamiento) throws AlojamientoNoEncontradoException {
        return alojamientos.stream()
            .filter(a -> a.getCodigo().equals(codigoAlojamiento))
            .findFirst()
            .orElseThrow(() -> new AlojamientoNoEncontradoException("Alojamiento no encontrado: " + codigoAlojamiento));
    }
    
    /**
     * Busca una reserva por ID
     * @param idReserva ID de la reserva
     * @return Reserva encontrada
     * @throws Exception Si la reserva no existe
     */
    public Reserva buscarReserva(String idReserva) throws Exception {
        return reservas.stream()
            .filter(r -> r.getIdReserva().equals(idReserva))
            .findFirst()
            .orElseThrow(() -> new Exception("Reserva no encontrada: " + idReserva));
    }
    
    // Métodos de obtención de listas
    public List<Cliente> getClientes() { return new ArrayList<>(clientes); }
    public List<Alojamiento> getAlojamientos() { return new ArrayList<>(alojamientos); }
    public List<Reserva> getReservas() { return new ArrayList<>(reservas); }
    public List<Pago> getPagos() { return new ArrayList<>(pagos); }
    
    // Métodos de persistencia CSV
    /**
     * Guarda todos los datos en archivos CSV
     */
    public void guardarDatosCSV() {
        try {
            guardarClientesCSV();
            guardarAlojamientosCSV();
            guardarReservasCSV();
            guardarPagosCSV();
            System.out.println("Datos guardados exitosamente en archivos CSV");
        } catch (IOException e) {
            System.err.println("Error al guardar datos: " + e.getMessage());
        }
    }
    
    /**
     * Carga todos los datos desde archivos CSV
     */
    public void cargarDatosCSV() {
        try {
            cargarClientesCSV();
            cargarAlojamientosCSV();
            cargarReservasCSV();
            cargarPagosCSV();
            System.out.println("Datos cargados exitosamente desde archivos CSV");
        } catch (IOException e) {
            System.err.println("Error al cargar datos: " + e.getMessage());
        }
    }
    
    // Métodos privados para guardar datos
    private void guardarClientesCSV() throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_CLIENTES))) {
            writer.println("ID,NOMBRE,EMAIL");
            for (Cliente cliente : clientes) {
                writer.println(cliente.toCSV());
            }
        }
    }
    
    private void guardarAlojamientosCSV() throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_ALOJAMIENTOS))) {
            writer.println("TIPO,CODIGO,NOMBRE,UBICACION,PRECIO_NOCHE,ATRIBUTO1,ATRIBUTO2,ATRIBUTO3");
            for (Alojamiento alojamiento : alojamientos) {
                writer.println(alojamiento.toCSV());
            }
        }
    }
    
    private void guardarReservasCSV() throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_RESERVAS))) {
            writer.println("ID_RESERVA,ID_CLIENTE,CODIGO_ALOJAMIENTO,FECHA_ENTRADA,FECHA_SALIDA,TOTAL,ESTADO");
            for (Reserva reserva : reservas) {
                writer.println(reserva.toCSV());
            }
        }
    }
    
    private void guardarPagosCSV() throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_PAGOS))) {
            writer.println("ID_PAGO,ID_RESERVA,MONTO,METODO_PAGO,FECHA_PAGO");
            for (Pago pago : pagos) {
                writer.println(pago.toCSV());
            }
        }
    }
    
    // Métodos privados para cargar datos
    private void cargarClientesCSV() throws IOException {
        File archivo = new File(ARCHIVO_CLIENTES);
        if (!archivo.exists()) return;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean primeraLinea = true;
            
            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }
                
                String[] datos = linea.split(",");
                if (datos.length >= 3) {
                    registrarCliente(datos[0], datos[1], datos[2]);
                }
            }
        }
    }
    
    private void cargarAlojamientosCSV() throws IOException {
        File archivo = new File(ARCHIVO_ALOJAMIENTOS);
        if (!archivo.exists()) return;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean primeraLinea = true;
            
            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }
                
                String[] datos = linea.split(",");
                if (datos.length >= 5) {
                    String tipo = datos[0];
                    String codigo = datos[1];
                    String nombre = datos[2];
                    String ubicacion = datos[3];
                    double precio = Double.parseDouble(datos[4]);
                    
                    switch (tipo) {
                        case "HOTEL":
                            int estrellas = Integer.parseInt(datos[5]);
                            boolean desayuno = Boolean.parseBoolean(datos[6]);
                            alojamientos.add(new Hotel(codigo, nombre, ubicacion, precio, estrellas, desayuno));
                            break;
                        case "APARTAMENTO":
                            int habitaciones = Integer.parseInt(datos[5]);
                            boolean parqueadero = Boolean.parseBoolean(datos[6]);
                            alojamientos.add(new Apartamento(codigo, nombre, ubicacion, precio, habitaciones, parqueadero));
                            break;
                        case "CABAÑA":
                            String zona = datos[5];
                            int capacidad = Integer.parseInt(datos[6]);
                            alojamientos.add(new Cabaña(codigo, nombre, ubicacion, precio, zona, capacidad));
                            break;
                    }
                }
            }
        }
    }
    
    private void cargarReservasCSV() throws IOException {
        File archivo = new File(ARCHIVO_RESERVAS);
        if (!archivo.exists()) return;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean primeraLinea = true;
            
            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }
                
                String[] datos = linea.split(",");
                if (datos.length >= 6) {
                    try {
                        Cliente cliente = buscarCliente(datos[1]);
                        Alojamiento alojamiento = buscarAlojamiento(datos[2]);
                        
                        LocalDate fechaEntrada = LocalDate.parse(datos[3]);
                        LocalDate fechaSalida = LocalDate.parse(datos[4]);
                        
                        Reserva reserva = new Reserva(cliente, alojamiento, fechaEntrada, fechaSalida);
                        reserva.setEstado(datos[6]);
                        reservas.add(reserva);
                        
                    } catch (Exception e) {
                        System.err.println("Error al cargar reserva: " + e.getMessage());
                    }
                }
            }
        }
    }
    
    private void cargarPagosCSV() throws IOException {
        File archivo = new File(ARCHIVO_PAGOS);
        if (!archivo.exists()) return;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean primeraLinea = true;
            
            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }
                
                String[] datos = linea.split(",");
                if (datos.length >= 5) {
                    try {
                        Reserva reserva = buscarReserva(datos[1]);
                        double monto = Double.parseDouble(datos[2]);
                        String metodo = datos[3];
                        
                        // Para cargar pagos, necesitaríamos reconstruir el objeto Pago
                        // Esto es una simplificación
                        System.out.println("Pago cargado: " + datos[0]);
                        
                    } catch (Exception e) {
                        System.err.println("Error al cargar pago: " + e.getMessage());
                    }
                }
            }
        }
    }
}