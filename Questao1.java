import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] notas = new double[8];
        
        System.out.println("=== Sistema Escolar ===");
        // Entrada das 8 notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º bimestre: ");
            notas[i] = input.nextDouble();
        }

        // Cálculo das médias semestrais
        double media1Semestre = (notas[0] + notas[1]) / 2;
        double media2Semestre = (notas[2] + notas[3]) / 2;
        double media3Semestre = (notas[4] + notas[5]) / 2;
        double media4Semestre = (notas[6] + notas[7]) / 2;

        // Cálculo da média final
        double mediaFinal = (media1Semestre + media2Semestre + media3Semestre + media4Semestre) / 4;

        // Exibição dos resultados
        System.out.println("\n===== Resultados =====");
        for (int i = 0; i < 8; i++) {
            System.out.printf("%dº Bimestre: %.1f\n", (i + 1), notas[i]);
            if ((i + 1) % 2 == 0) {
                double mediaSemestre = (notas[i - 1] + notas[i]) / 2;
                System.out.printf("%dº Semestre: %.1f\n", (i / 2), mediaSemestre);
                System.out.println("-----------------------------");
            }
        }
        System.out.printf("Média Final: %.1f\n", mediaFinal);

        input.close();
    }
}
