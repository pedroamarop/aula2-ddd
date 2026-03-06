import java.util.Scanner;

public class media {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Criar media

        double n1;
        double n2;
        double media;


        System.out.print("Insira o primeiro número: ");
        n1 = scanner.nextDouble();


        System.out.print("Insira o segundo número: ");
        n2 = scanner.nextDouble();

        media = (n1 + n2)/2;

        System.out.printf("A média é:  %.2f" , media);

    }
}
