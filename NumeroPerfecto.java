import java.util.Scanner;

public class NumeroPerfecto {
    public static void main(String[] args) {
        int sumaDivisores = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int numero = scanner.nextInt();

        for(int i = 1; i <= numero-1; i++){
            if(numero % i == 0){
                sumaDivisores += i;
            }
        }

        if(sumaDivisores == numero){
            System.out.println("El "+numero+" es un numero perfecto");
            System.out.println("El "+numero+" no es un numero perfecto");
        }

        scanner.close();
    }
}
