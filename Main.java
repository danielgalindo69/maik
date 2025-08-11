 
 import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);      
          System.out.print("ingrese su primera nota ");
        double numero = scanner.nextDouble();

        System.out.print("ingrese su segunda nota ");
        double numero2 = scanner.nextDouble();

        System.out.print("ingrese su tercera nota ");
        double numero3 = scanner.nextDouble();

        double promedio = (numero + numero2 + numero3) / 3;
        System.out.println("su promedio es: " + promedio);

        scanner.close();

    }

}





