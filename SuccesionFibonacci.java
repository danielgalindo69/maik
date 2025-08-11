import java.util.Scanner;

public class SuccesionFibonacci {
    public static void main(String[] args) {
        int i = 0;
        int aumentador = 1;
        int suma = 0;
        Scanner scanner = new Scanner(System.in);
    
        System.out.print("Ingrese un numero: ");
        int numero = scanner.nextInt();

        while(suma <= numero){
            System.out.println(suma);
            suma = i+aumentador;
            aumentador = i;
            i = suma;
        }

        scanner.close();
    }
}
