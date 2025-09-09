
import java.util.Scanner;

    public class atividade9 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String[] carros = new String[5];
            double[] consumo = new double[5];


            for (int i = 0; i < 5; i++) {
                System.out.print("Digite o modelo do carro " + (i + 1) + ": ");
                carros[i] = sc.nextLine();

                System.out.print("Digite o consumo (km/l) do " + carros[i] + ": ");
                consumo[i] = sc.nextDouble();
                sc.nextLine();
            }


            double maisEconomico = consumo[0];
            int indiceEconomico = 0;
            for (int i = 1; i < 5; i++) {
                if (consumo[i] > maisEconomico) {
                    maisEconomico = consumo[i];
                    indiceEconomico = i;
                }
            }

            System.out.println("\n(a) O carro mais econômico é o "
                    + carros[indiceEconomico] + " (" + maisEconomico + " km/l).");


            System.out.println("\n(b) Consumo de combustível para percorrer 1000 km:");
            for (int i = 0; i < 5; i++) {
                double litros = 1000 / consumo[i];
                System.out.printf("%s: %.2f litros%n", carros[i], litros);
            }

            sc.close();
        }
    }


