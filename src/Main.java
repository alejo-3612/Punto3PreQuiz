import clases.SistemaReserva;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    SistemaReserva reserva = new SistemaReserva();
    boolean continuar = true;
    while (continuar) {
        System.out.println("      SISTEMA DE RESERVAS     ");
        System.out.println("1. Registrar salón");
        System.out.println("2. Registrar profesor");
        System.out.println("3. Crear reserva");
        System.out.println("4. Cancelar reserva");
        System.out.println("5. Listar reservas por fecha");
        System.out.println("6. Mostrar salones disponibles");
        System.out.println("0. Salir");

        System.out.print("Seleccione una opción: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        try {
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese codigo del salon: ");
                    String codigoSalon = sc.nextLine();
                    System.out.println("Ingrese capacidad del salon: ");
                    int capacidadSalon = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Ingrese la ubicacion del salon: ");
                    String ubicacionSalon = sc.nextLine();
                    reserva.registrarSalon(codigoSalon, capacidadSalon, ubicacionSalon);
                    System.out.println("Salon registrado exitosamente");
                    break;
                case 2:
                    System.out.println("Ingrese ID del profesor: ");
                    String idProfesor = sc.nextLine();
                    System.out.println("Ingrese nombre del profesor: ");
                    String nombreProfesor = sc.nextLine();
                    System.out.println("Ingrese el correo del profesor: ");
                    String correoProfesor = sc.nextLine();
                    reserva.registrarProfesor(idProfesor, nombreProfesor, correoProfesor);
                    System.out.println("Profesor registrado exitosamente");
                    break;
                case 3:
                    System.out.println("Ingrese la fecha (YYYY-MM-DD): ");
                    String fecha = sc.nextLine();
                    System.out.println("Hora inicio: ");
                    int horaInicio = sc.nextInt();
                    System.out.println("Hora fin: ");
                    int horaFin = sc.nextInt();
                    System.out.println("Cantidad de asistentes: ");
                    int asistentes = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Codigo salon: ");
                    String codigoSalon1 = sc.nextLine();
                    System.out.println("ID profesor: ");
                    String idProfesor1 = sc.nextLine();
                    int idReserva = reserva.crearReserva(fecha, horaInicio, horaFin, asistentes, codigoSalon1, idProfesor1);
                    System.out.println("Reserva creada  exitosamente con ID: " + idReserva);
                    break;
                case 4:
                    System.out.println("Ingrese ID de la reserva a cancelar: ");
                    int idReserva2 = sc.nextInt();
                    sc.nextLine();
                    reserva.cancelarReserva(idReserva2);
                    System.out.println("Reserva cancelada exitosamente ");
                    break;
                case 5:
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    String fecha2 = sc.nextLine();
                    reserva.listarReservaPorFecha(fecha2);
                    break;
                case 6:
                    System.out.print("Fecha (YYYY-MM-DD): ");
                    String fecha3 = sc.nextLine();
                    System.out.println("Hora inicio: ");
                    int horaInicio3 = sc.nextInt();
                    System.out.println("Hora fin: ");
                    int horaFin3 = sc.nextInt();
                    sc.nextLine();
                    reserva.mostrarSalonesDisponibles(fecha3, horaInicio3, horaFin3);
                    break;
                case 0:
                    continuar = false;
                    System.out.println("Saliendo");
                    break;
                    default:
                        System.out.println("Opcion Invalida");
            }




        }catch(Exception e){
            System.out.println("Error : " + e.getMessage());
        }
    }
    }
}