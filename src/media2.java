import java.util.Scanner;

public class media2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        double n1, n2, media;

        System.out.print("Adicione o primeiro numero: ");
        n1 = leitor.nextDouble();

        System.out.print("Adicione o segundo número: ");
        n2 = leitor.nextDouble();

        media = (n1+n2)/2;

        System.out.printf("A média é: %.2f" , media);


    }
}