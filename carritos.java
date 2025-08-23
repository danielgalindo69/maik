class Vehiculo {
    private String marca;
    private String modelo;
    private int velocidad;


    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getVelocidad() {
        return velocidad;
    }

    protected void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public void mostrarInfo() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Velocidad: " + velocidad + " km/h");
    }

    public void acelerar() {
        velocidad += 10;
        System.out.println("el vehículo acelera a " + velocidad + " km/h");
    }
}

class Auto extends Vehiculo {

    public Auto(String marca, String modelo) {
        super(marca, modelo); // Llamada al constructor de la clase padre
    }

    @Override
    public void acelerar() {
        setVelocidad(getVelocidad() + 20); // Los autos aceleran más rápido
        System.out.println("el carrinho " + getMarca() + "del modelo " + getModelo() +
                " acelera  a " + getVelocidad() + " km/h");
    }
}

class Motocicleta extends Vehiculo {

    public Motocicleta(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void acelerar() {
        setVelocidad(getVelocidad() + 30); // Las motos aceleran aún más rápido
        System.out.println("la motocicleta " + getMarca() + "del modelo " + getModelo() +
                " acelera a " + getVelocidad()  );
    }
}

class Camion extends Vehiculo {

    public Camion(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void acelerar() {
        setVelocidad(getVelocidad() + 5);
        System.out.println("el camión " + getMarca() + getModelo() +
                " acelera  a " + getVelocidad() + " km/h ");
    }
}

public class carritos {
    public static void main(String[] args) {


        Vehiculo vehiculoGenerico = new Vehiculo("Genérico", "Básico");
        Auto auto = new Auto("Toyota", "Corolla");
        Motocicleta moto = new Motocicleta("Honda", "CBR600");
        Camion camion = new Camion("Volvo", "FH16");

        Vehiculo[] flota = {vehiculoGenerico, auto, moto, camion};

        System.out.println("info inicial");
        for (int i = 0; i < flota.length; i++) {
            flota[i].mostrarInfo();
        }

        System.out.println("aceleracion");
        for (int i = 0; i < flota.length; i++) {
            flota[i].acelerar();
        }


        System.out.println("\n--- INFORMACIÓN FINAL ---");
        for (Vehiculo vehiculo : flota) {
            vehiculo.mostrarInfo();
        }


    }
}