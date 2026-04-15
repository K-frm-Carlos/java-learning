import java.util.Locale;
import java.util.Scanner;

public class Ex {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int opcao;

        do{
            System.out.println("\n ===MENU===");
            System.out.println("1 - Saudação");
            System.out.println("2 - Operações Matemáticas");
            System.out.println("3 - IMC");
            System.out.println("4 - Aumento de Salário");
            System.out.println("5 - Salário Vendedor");
            System.out.println("6 - Troca de Valores");
            System.out.println("7 - Inversão");
            System.out.println("8 - Consumo de Combustível");
            System.out.println("9 - Conversão de Tempo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    ex1(sc);
                    break;
                case 2:
                    ex2(sc);
                    break;
                case 3:
                    ex3(sc);
                    break;
                case 4:
                    ex4(sc);
                    break;
                case 5:
                    ex5(sc);
                    break;
                case 6:
                    ex6(sc);
                    break;
                case 7:
                    ex7(sc);
                    break;
                case 8:
                    ex8(sc);
                    break;
                case 9:
                    ex9(sc);
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção Inválida!");
            }

        } while (opcao != 0);
        sc.close();
    }

    public static void ex1(Scanner sc) {
        System.out.println("Digite seu nome!");
        String nome = sc.nextLine();

        System.out.println("Olá, " + nome);
    }

    public static void ex2(Scanner sc) {
        System.out.println("Digite o valor A");
        double n1 = sc.nextDouble();
        System.out.println("Digite o valor B");
        double n2 = sc.nextDouble();

        double soma = n1 + n2;
        double mult = n1 * n2;
        double sub = n1 - n2;
        double div = n1 / n2;

        System.out.printf("A soma de A + B é: %.2f%n", soma);
        System.out.printf("A multiplicação de A * B é: %.2f%n", mult);
        System.out.printf("A subtração de A - B é: %.2f%n", sub);
        System.out.printf("A divisão de A / B é: %.2f%n", div);
    }

    public static void ex3(Scanner sc){
        System.out.println("Digite sua Altura: ");
        double a = sc.nextDouble();
        System.out.println("Digite seu Peso: ");
        double p = sc.nextDouble();

        double imc = p / (a * a);

        System.out.printf("Seu IMC é de: %.2f%n", imc);
    }

    public static void ex4(Scanner sc){
        System.out.println("Digite seu salário: ");
        double s = sc.nextDouble();

        double ns = s * 1.15;

        System.out.printf("Seu novo salário será de: %.2f%n", ns);
    }

    public static void ex5(Scanner sc){
        System.out.println("Digite seu nome: ");
        String name = sc.nextLine();
        System.out.println("Digite a quantia de produtos vendidos: ");
        double p = sc.nextDouble();
        System.out.println("Digite o valor total de suas vendas: ");
        double t = sc.nextDouble();

        double s = 1800 + (150 * p) + (t * 0.03);

        System.out.printf(name, "Seu salário final é de: R$ %.2f%n", s);
    }

    public static void ex6(Scanner sc){
        System.out.println("Digite o valor de A: ");
        int a = sc.nextInt();
        System.out.println("Digite o valor de B: ");
        int b = sc.nextInt();

        System.out.println("\n --Antes da Troca--");
        System.out.println("A = " + a + "| B = " + b);

        int in = a;
        a = b;
        b = in;

        System.out.println("\n --Depois da Troca--");
        System.out.println("A = " + a + "| B = " + b);
    }

    public static void ex7(Scanner sc){
        System.out.println("Digite um número com 4 dígitos: ");
        String num = sc.nextLine();
        
        String i = new StringBuilder(num).reverse().toString();
        System.out.println(i);
    }

    public static void ex8(Scanner sc){
        System.out.println("Escreva a distância percorrida: (Km)");
        double d = sc.nextDouble();
        System.out.println("Digite a quantidade de combustível gasto: (l)");
        double g = sc.nextDouble();

        double c = d / g;

        System.out.printf("O consumo de seu veículo é de: %.2f (Kml)%n", c);
    }

    public static void ex9(Scanner sc){
        System.out.println("Digite o valor em Horas: ");
        double h = sc.nextDouble();

        double m = h * 60;
        int i = (int) m;
        double r = m - i;
        int s = (int) Math.round(r * 60);

        System.out.printf("O tempo em horas equivale a: %dmin %ds%n", i, s);
    }


}
