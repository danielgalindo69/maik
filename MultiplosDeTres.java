import java.util.Scanner;

public class MultiplosDeTres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int numero = scanner.nextInt();

        System.out.println("\nLos multiplos de 3 menor a "+numero+" son: ");
        for(int i = 3; i<=numero; i+=3){
            System.out.print(i+" ");
        }

        System.out.print("\n");
        scanner.close();
    }
}
