import java.util.Scanner;

public class SumarDigitos {
    public static void main(String[] args) {
        int sumaDigitos = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int numero = scanner.nextInt();
        int numeroCopia = numero;

        while(numero / 10 >= 1){
            sumaDigitos += numero % 10;
            numero = numero / 10;
        }

        sumaDigitos += numero;

        System.out.println("La suma de los digitos del numero "+numeroCopia+" es: "+sumaDigitos);
        scanner.close();
    }
}
