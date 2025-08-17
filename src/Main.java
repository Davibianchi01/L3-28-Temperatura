import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double temperatura, soma = 0, menor = Double.MAX_VALUE, maior = Double.MIN_VALUE;
        int contador = 0;

        while (true) {
            System.out.print("Digite a temperatura (ou 999 para encerrar): ");
            temperatura = scanner.nextDouble();
            if (temperatura == 999) {
                break;
            }

            soma += temperatura;
            contador++;

            if (temperatura < menor) {
                menor = temperatura;
            }
            if (temperatura > maior) {
                maior = temperatura;
            }
        }

        if (contador > 0) {
            double media = soma / contador;
            System.out.println("Menor temperatura: " + menor);
            System.out.println("Maior temperatura: " + maior);
            System.out.println("Média das temperaturas: " + media);
        } else {
            System.out.println("Nenhuma temperatura foi informada.");
        }
    }
}
