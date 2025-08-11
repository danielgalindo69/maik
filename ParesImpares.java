import java.util.Scanner;

public class ParesImpares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for(int i = 1; i<=10; i++){
            System.out.print("Ingrese el numero "+i+" de 10: ");
            int numero = scanner.nextInt();
            if(numero % 2 == 0){
                System.out.println("El numero "+numero+" es par");
            } else {
                System.out.println("El numero "+numero+" es impar");
            }
        }
        scanner.close();
    }
}
