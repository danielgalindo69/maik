import java.util.Scanner;

public class NumeroalReves {
    public static void main(String[] args) {
        String sumaDigitos = "";
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int numero = scanner.nextInt();
        int numeroCopia = numero;

        while(numero / 10 >= 1){
            sumaDigitos += numero % 10;
            numero = numero / 10;
        }

        sumaDigitos += numero;

        System.out.println("El numero al reves de "+numeroCopia+" es: "+sumaDigitos);
        scanner.close();
    }
}
