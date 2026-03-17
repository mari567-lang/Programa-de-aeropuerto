package airport;

public class Airport {

    
    static class Vuelo {
        private String numeroVuelo;
        private String destino;
        private String horaSalida;
        private double precio;
        private String aerolinea;
        private String puertaEmbarque;
        private String estado;

        public Vuelo(String numeroVuelo, String destino, String horaSalida, double precio,
                     String aerolinea, String puertaEmbarque, String estado) {
            this.numeroVuelo = numeroVuelo;
            this.destino = destino;
            this.horaSalida = horaSalida;
            this.precio = precio;
            this.aerolinea = aerolinea;
            this.puertaEmbarque = puertaEmbarque;
            this.estado = estado;
        }

        public String getNumeroVuelo() { return numeroVuelo; }
        public String getDestino() { return destino; }
        public String getHoraSalida() { return horaSalida; }
        public double getPrecio() { return precio; }
        public String getAerolinea() { return aerolinea; }
        public String getPuertaEmbarque() { return puertaEmbarque; }
        public String getEstado() { return estado; }
    }

    
    static class Pasajero extends Vuelo {
        private String nombre;
        private String asiento;

        public Pasajero(String nombre, String asiento, String numeroVuelo, String destino,
                        String horaSalida, double precio, String aerolinea,
                        String puertaEmbarque, String estado) {
            super(numeroVuelo, destino, horaSalida, precio, aerolinea, puertaEmbarque, estado);
            this.nombre = nombre;
            this.asiento = asiento;
        }

        
        public void mostrarTicket() {
            String linea = "+-----------------------------------------------------------+";
            System.out.println(linea);
            System.out.printf("| %-57s |\n", "PASE DE ABORDAR - " + getAerolinea());
            System.out.println(linea);
            System.out.printf("| %-15s : %-37s |\n", "Nombre", nombre);
            System.out.printf("| %-15s : %-37s |\n", "Vuelo", getNumeroVuelo());
            System.out.printf("| %-15s : %-37s |\n", "Destino", getDestino());
            System.out.printf("| %-15s : %-37s |\n", "Hora salida", getHoraSalida());
            System.out.printf("| %-15s : %-37s |\n", "Precio", String.format("%.2f DOP", getPrecio()));
            System.out.printf("| %-15s : %-37s |\n", "Puerta", getPuertaEmbarque());
            System.out.printf("| %-15s : %-37s |\n", "Estado", getEstado());
            System.out.printf("| %-15s : %-37s |\n", "Asiento", asiento);
            System.out.println(linea + "\n");
        }
    }

    public static void main(String[] args) {
        
        String destino = "Miami";
        String aerolinea = "Caribbean Airlines";
        String numeroVuelo = "CA456";
        String horaSalida = "18:45";
        String puerta = "C7";
        String estado = "Embarcando";
        double precio = 18000; // en pesos dominicanos

       
        Pasajero[] pasajeros = {
            new Pasajero("Juan Pérez", "12A", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("María Gómez", "12B", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Carlos Ruiz", "13A", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Ana López", "13B", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Pedro Martínez", "14A", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Laura Fernández", "14B", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("José Ramírez", "15A", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Lucía Torres", "15B", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Miguel Castillo", "16A", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Sofía Morales", "16B", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Andrés Peña", "17A", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Valeria Díaz", "17B", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Fernando Cruz", "18A", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado),
            new Pasajero("Isabel Herrera", "18B", numeroVuelo, destino, horaSalida, precio, aerolinea, puerta, estado)
        };

       
        for (Pasajero p : pasajeros) {
            p.mostrarTicket();
        }
    }
}
