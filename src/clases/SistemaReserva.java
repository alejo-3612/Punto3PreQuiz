package clases;

import excepciones.*;

public class SistemaReserva {
    private Salon[] salon;
    private int nSalon;
    private Profesor[] profesor;
    private int nProfesor;
    private Reserva[] reserva;
    private int nReserva;
    private int consecutivoReserva;
   public SistemaReserva() {
       salon = new Salon[50];
       profesor = new Profesor[50];
       reserva = new Reserva[50];
       nSalon = 0;
       nProfesor = 0;
       nReserva = 0;
       consecutivoReserva = 1;
   }
    public boolean fechaValida(String fecha) {
        return fecha.matches("\\d{4}-\\d{2}-\\d{2}");
    }
    public Salon buscarSalonPorCodigo(String codigo) {
       for (int i = 0; i < nSalon; i++) {
           if(salon[i].getCodigo().equals(codigo)) {
               return salon[i];
           }

       }
       return null;
    }
    public Profesor buscarProfesorPorId(String id) {
       for (int i = 0; i < nProfesor; i++) {
           if (profesor[i].getId().equals(id)) {
               return profesor[i];
           }
       }
       return null;
    }
    public boolean existeReservaSolapada (Reserva nuevaReserva) {
       for (int i = 0; i < nReserva; i++) {
           if (reserva[i].seCruzaCon(nuevaReserva)) {
               return true;
           }
       }
       return false;
    }
   public void registrarSalon(String codigo , int capacidad , String ubicacion) throws SalonDuplicadoException, CapacidadInvalidaException {
    if ( capacidad <= 0 ) {
        throw new CapacidadInvalidaException("Capacidad invalida");

    }
    for (int i = 0; i < nSalon; i++) {
        if (salon[i].getCodigo().equals(codigo)) {
            throw new SalonDuplicadoException("Salon ya registrado");
        }

    }
    salon[nSalon++] = new Salon(codigo,capacidad,ubicacion);

   }
   public void registrarProfesor(String id, String nombre, String correo) throws ProfesorDuplicadoException {
       for (int i = 0; i < nProfesor; i++) {
           if (profesor[i].getNombre().equals(nombre)) {
               throw new ProfesorDuplicadoException("Profesor ya registrado");
           }
       }
       profesor[nProfesor++] = new Profesor(id, nombre, correo);
   }
   public int  crearReserva(String fecha, int horaInicio, int horaFin, int asistentes, String codigoSalon, String idProfesor) throws ReservaException {
       if (!fechaValida(fecha)){
           throw new FechaInvalidaException("Fecha invalida");
       }
       if (horaInicio < 7 || horaFin > 20 || horaInicio>=horaFin) {
           throw new HorarioInvalidaException("Horario invalido");
       }
       if ((horaFin - horaInicio) > 3) {
           throw new HorarioInvalidaException("Duracion invalida");

       }
       Salon salon = buscarSalonPorCodigo(codigoSalon);
       if (salon == null) {
           throw new SalonNoExisteException("Salon no encontrado");
       }
       Profesor profesor = buscarProfesorPorId(codigoSalon);
       if (profesor == null) {
           throw new ProfesorNoExisteException("Profesor no encontrado");
       }
       if(asistentes < 0 || asistentes > salon.getCapacidad()) {
           throw new CapacidadInvalidaException("Cantidad invalida de asistentes");
       }
       Reserva nuevaR = new Reserva(consecutivoReserva,fecha,horaInicio,horaFin,asistentes,salon,profesor);
       if(existeReservaSolapada(nuevaR)) {
           throw new ReservaSolapadaException("Reserva ya existe en ese horario");
       }
       reserva[nReserva++] = nuevaR;
       return consecutivoReserva++;


   }
   public void cancelarReserva (int idReserva) throws  ReservaNoExisteException {
       int pos = -1;
       for (int i = 0; i < nReserva; i++) {
           if (reserva[i].getIdReserva() == idReserva) {
               pos = i;
               break;
           }
       }
       if (pos == -1){
           throw new ReservaNoExisteException("Reserva no encontrada");
       }
       for (int i = 0; i < nReserva - 1 ; i++) {
           reserva[i] = reserva[i+1];
       }
       nReserva--;
   }
    public void listarReservaPorFecha(String fecha) throws ReservaNoExisteException {
       for (int i = 0; i < nReserva; i++) {
           if (reserva[i].getFecha().equals(fecha)) {
               System.out.println(reserva[i]);
           }
       }
    }
    public void mostrarSalonesDisponibles(String fecha, int horaInicio, int horaFin) {
       for (int i = 0; i < nSalon; i++) {
           boolean ocupado = false;
        for (int j = 0; j < nReserva; j++) {
            if (reserva[j].getFecha().equals(fecha) && reserva[j].getSalon().equals(salon[i]) && horaInicio< reserva[j].getHoraFin() && horaFin< reserva[j].getHoraInicio()) {
                ocupado = true;
                break;
            }
        }
        if (!ocupado) {
            System.out.println(salon[i]);
        }
       }
    }



}
