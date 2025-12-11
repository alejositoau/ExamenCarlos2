public class Main {
    public static void main(String[] args) {

        GestorReservas gestor = new GestorReservas(4);
        
        SalaTradicional salaT1 = new SalaTradicional("T001", "Jurasic World", 5000, 120);
        SalaTradicional salaT2 = new SalaTradicional("T002", "La Tumba De Las Luciernagas", 5500, 140);
        Sala3D sala3D1 = new Sala3D("D001", "Maleficio", 8000, 3000);
        Sala3D sala3D2 = new Sala3D("D002", "Así en la tierra como en el infierno", 9000, 4000);
        
        gestor.agregarReserva(salaT1);
        gestor.agregarReserva(salaT2);
        gestor.agregarReserva(sala3D1);
        gestor.agregarReserva(sala3D2);
        
        double totalGeneral = 0;
        
        System.out.println("Lista de reservas: ");

        for (int i = 0; i < gestor.getReservas().length; i++) {
            Reserva reserva = gestor.getReservas()[i];
            if (reserva != null) {
                System.out.println(reserva.obtenerDetalles());
                totalGeneral += reserva.calcularCosto();
            }
        }

        System.out.println("\n"+"Costo total acumulado: " + totalGeneral);
    }
}