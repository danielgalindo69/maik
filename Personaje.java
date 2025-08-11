public class Personaje {
    String nombre;
    String poder;
    Boolean arma;
    Boolean bueno;
    Integer vida;
    Integer ataque;

    public Personaje(String nombre, String poder, Boolean arma, Boolean bueno, Integer vida, Integer ataque) {
        this.nombre = nombre;
        this.poder = poder;
        this.arma = arma;
        this.bueno = bueno;
        this.vida = vida;
        this.ataque = ataque;
    }

    public void mostrarPersonaje(){
        System.out.println("El nombre es: " + nombre);
        System.out.println("El poder es: " + poder);
        System.out.println("El arma es: " + arma);
        System.out.println("El bueno es: " + bueno);
        System.out.println("La vida es: " + vida);
        System.out.println("El ataque es de: " + ataque);
    }

    public void ataquePersonaje(Personaje objetivo){
        objetivo.vida -= ataque;
        System.out.println(nombre + " ataco a " + objetivo.nombre + " y le quito " + ataque);
    }

    public void curarPersonaje(Personaje objetivo, Integer cantidad){
        objetivo.vida += cantidad;
        System.out.println(nombre + " curo a " + objetivo.nombre + " y le sumo " + cantidad + " de vida");
    }

    public static void main(String[] args) {
        Personaje ironman = new Personaje("Ironman", "Plata", true, true, 100, 90);
        Personaje spiderman = new Personaje("Spiderman", "Sentido aracnido", true, true, 100, 80);
        Personaje drStrange = new Personaje("DrStrange", "Curar", true, true, 100, 70);

        ironman.mostrarPersonaje();
        System.out.println();
        spiderman.mostrarPersonaje();
        System.out.println();
        ironman.ataquePersonaje(spiderman);
        System.out.println();
        spiderman.mostrarPersonaje();
        System.out.println();
        drStrange.curarPersonaje(spiderman, 50);
        System.out.println();
        spiderman.mostrarPersonaje();
    }
}