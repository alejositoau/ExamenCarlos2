public class GestorReservas {
    private Reserva[] reservas;
    private int contador;

    public GestorReservas(int capacidad) {
        reservas = new Reserva[capacidad];
        contador = 0;
    }

    public void agregarReserva(Reserva reserva) {
        if (contador < reservas.length) {
            reservas[contador] = reserva;
            contador++;
        } else {
            System.out.println(" No se pueden agregar más reservas, la capacidad está al limite. ");
        }
    }

    public Reserva[] getReservas() {
        return reservas;
    }
    public int getContador() {
        return contador;
    }
}
