import java.util.Scanner;

public class atividade8 {
    public static void main(String[] args){

        Scanner num = new Scanner(System.in);
        int[] numeros = new int[8];
        int[] numeorosX3 = new int[8];

        System.out.println("Digite 8 números e uma tabela multiplicará eles por 3.");
        for (int i = 0; i < numeros.length; i++){
            numeros[i] = num.nextInt();
        }

        System.out.println("Esses são os números: ");
        for (int i = 0; i < numeorosX3.length; i++){
            System.out.println(numeros[i] * 3);
        }




    }
}