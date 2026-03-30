// Nome: Bernardo Candido de Queiroz
// Matrícula: 1261948200

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite um número inteiro para a contagem:");
        double n = entrada.nextDouble();

        double contagem = 1;

        if (n == 0) {
            System.out.print("número invalido, o valor deve ser maior que zero. ");
        }else{
            while (contagem <= n) {
                System.out.print(contagem + ", " + System.lineSeparator());
                contagem++;
            }

        }

        entrada.close();
    }
}
