package Service;

import Model.Reserva;

import java.util.ArrayList;

public class SistemaReservas {
    ArrayList<Reserva>reservas=new ArrayList<>();

    public  void AgregarReserva(Reserva r) {
        reservas.add(r);
        System.out.println("Se agrego la reserva");
    }

    public void eliminarReserva(int id) {
        for(int i=0;i<reservas.size();i++){
            Reserva r=reservas.get(i);
            if(r.getReservaId()==id){
                reservas.remove(i);
                System.out.println("Reserva eliminada");
                break;
            }
        }
        throw new ArrayIndexOutOfBoundsException("Reserva no encontrada");
    }



    public void listarReservas() {
        System.out.println("---------Lista de reservas---------");
    for (Reserva mostrar:reservas){
        System.out.println(mostrar);
    }
        System.out.println("-----------------------------------");
    }

    public void contarReservas() {
         int cont=0;
        for (Reserva mostrar:reservas){
            cont++;
        }
        System.out.println("------------Conteo de Reservas-----------");
        System.out.println("Actualmente hay "+cont+" reservas activas");
        System.out.println("-----------------------------------------");
    }
}
