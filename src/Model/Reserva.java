package Model;

public class Reserva {
    private int reservaId;
    private String cliente;
    private  int fecha;
    private  int duracionHoras;
//! Conatructores
    public Reserva() {
    }

    public Reserva(int reservaId, String cliente, int fecha, int duracionHoras) {
        this.reservaId = reservaId;
        this.cliente = cliente;
        this.fecha = fecha;
        this.duracionHoras = duracionHoras;
    }
//! Getters and Sertters
    public int getReservaId() {
        return reservaId;
    }

    public void setReservaId(int reservaId) {
        this.reservaId = reservaId;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        if(cliente.equalsIgnoreCase("")){
            throw new IllegalArgumentException("El nombre de usuario nu puede estar vacio");
        }
        this.cliente = cliente;
    }

    public int getFecha() {
        return fecha;
    }

    public void setFecha(int fecha) {
        this.fecha = fecha;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        if(duracionHoras<=0){
            throw new IllegalArgumentException("Duracion de encuentro invalido, Debe ser de minimo 1 hora");
        }
        this.duracionHoras = duracionHoras;
    }
//!Metodo
@Override
public String toString() {
    return "id: " +reservaId+
            " cliente: " + cliente +
            " fecha: " +fecha+
            " duracion: " + duracionHoras ;
}

    public void MostrarInfo() {
        System.out.println("----------iNFO RESERVA-----------");
        System.out.println("El codigo de su reserva es el :"+ reservaId);
        System.out.println("Cliente: "+cliente);
        System.out.println("Fecha: "+fecha);
        System.out.println("Duracion: "+duracionHoras+" h");
        System.out.println("-------------------------------");
    }

}
