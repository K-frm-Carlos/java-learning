import java.util.Locale;
import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int opcao;

        do{
            System.out.println("\n ===MENU===");
            System.out.println("1 - Desconto");
            System.out.println("2 - Contação Dólar");
            System.out.println("3 - Abastecimento");
            System.out.println("4 - Salário Pedreiro");
            System.out.println("5 - Acrécimo de Valor");
            System.out.println("6 - Contação Euro");
            System.out.println("7 - Conta de Energia");
            System.out.println("8 - Média Escolar");
            System.out.println("9 - Idade");
            System.out.println("10 - Produto Parcelado");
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
                case 10:
                    ex10(sc);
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

    public static void ex1(Scanner sc){
        System.out.println("Digite o valor do produto.");
        double valor =sc.nextDouble();
        double desc = valor * 0.05;
        double vt = valor - desc;

        System.out.printf("O valor do produto com desconto é: %.2f%n", vt);
    }

    public static void ex2(Scanner sc){
        System.out.println("Digite o valor em reais");
        double real = sc.nextDouble();
        System.out.println("Informe a cotação do dólar");
        double cot = sc.nextDouble();

        double vd = real * cot;
        System.out.printf("O valor de %.2f em dólares é de: %.2f%n", real, vd);
    }

    public static void ex3(Scanner sc){
        System.out.println("Digite o preço da gasolina");
        double pg = sc.nextDouble();
        System.out.println("Informe o valor a ser abastecido");
        double pt = sc.nextDouble();

        double ql = pt / pg;
        System.out.printf("A quantidade de litros abastecida é de: %.2f%n", ql);
    }

    public static void ex4(Scanner sc){
        System.out.println("Informe a quantidade de dias trabalhados");
        double dt = sc.nextDouble();

        double s = dt * 150;
        double inss = s * 0.07;
        double ir = s * 0.15;
        double st = s - (ir + inss);

        System.out.printf("O valor de seu salário após descontos será de: %.2f%n", st);
    }

    public static void ex5(Scanner sc){
        System.out.println("Informe o valor do produto");
        double vp = sc.nextDouble();

        double a = vp * 0.08;
        double tt = vp + a;

        System.out.printf("Com um acréscimmo de 8%,o produto saíra por: %.2f%n", tt);
    }

    public static void ex6(Scanner sc){
        System.out.println("Digite o valor em reais");
        double real = sc.nextDouble();
        System.out.println("Informe a cotação do euro");
        double cot = sc.nextDouble();

        double ve = real * cot;
        System.out.printf("O valor de %.2f em euros é de: %.2f%n", real, ve);
    }

    public static void ex7(Scanner sc){
        System.out.println("Digite o consumo de kWh");
        double k = sc.nextDouble();
        System.out.println("Informe o valor por kWh");
        double p = sc.nextDouble();

        double vc = k * p;
        System.out.printf("Total da conta de energia sera: %.2f%n", vc);
    }

    public static void ex8(Scanner sc){
        System.out.println("Digite o valor da P1");
        double p1 = sc.nextDouble();
        System.out.println("Digite o valor da P2");
        double p2 = sc.nextDouble();
        System.out.println("Digite o valor da P3");
        double p3 = sc.nextDouble();

        double n1 = p1 * 0.2;
        double n2 = p2 * 0.2;
        double n3 = p3 * 0.6;
        double m = n1 + n2 + n3;

        System.out.printf("P1: %.2f\n", n1);
        System.out.printf("P2: %.2f\n", n2);
        System.out.printf("P3: %.2f\n", n3);
        System.out.printf("Média Final: %.2f\n", m);
    }

    public static void ex9(Scanner sc){
        System.out.println("Digite sua idade");
        int i = sc.nextInt();

        int id = i * 365;

        System.out.printf("Sua idade, em dias, é de: %d%n", id);
    }

    public static void ex10(Scanner sc){
        System.out.println("Digite o valor do produto");
        double v = sc.nextDouble();
        System.out.println("Informe o total de parcelas");
        int qp = sc.nextInt();

        double j = 0.02;
        double vt = v * Math.pow((j + 1), qp);

        System.out.printf("Valor a prazo do produto: %.2f%n", vt);

        
    }
}
