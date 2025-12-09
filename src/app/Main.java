package app;

import Model.Reserva;
import Service.SistemaReservas;

public class Main {
    public static void main(String[] args) {
//! Creacion reservas
        Reserva reserva1=new Reserva();
        reserva1.setReservaId(12);
        reserva1.setCliente("Andres");
        reserva1.setFecha(120326);
        reserva1.setDuracionHoras(2);

    Reserva reserva2=new Reserva(5,"Santiago Rios",140923,4);
    Reserva reserva3=new Reserva(36,"Diana moya",121214,1);

    reserva1.MostrarInfo();
    reserva2.MostrarInfo();
    reserva3.MostrarInfo();
    //! Se agregan las reservas
    SistemaReservas agrega1=new SistemaReservas();
    agrega1.AgregarReserva(reserva1);
    agrega1.AgregarReserva(reserva2);
    agrega1.AgregarReserva(reserva3);

    //! Lista de reservas
    agrega1.listarReservas();
    agrega1.contarReservas();

    //! Eliminar Rserva
        try{
            agrega1.eliminarReserva(1);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Error "+e.getMessage());
        }
        try{
            agrega1.eliminarReserva(12);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Error "+e.getMessage());
        }

        agrega1.listarReservas();


    }
}