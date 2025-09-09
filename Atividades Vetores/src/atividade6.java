import java.util.Scanner;

public class atividade6 {
    public static void main(String[] args){

        Scanner peido = new Scanner(System.in);
        int[] vetro = new int[10];

        System.out.println("Digite 10 números inteiros:  ");
        for(int i  = 0; i < vetro.length; i++) {
            vetro[i] = peido.nextInt();
        }

        System.out.println("Números pares digitados: ");
        for( int i = 0; i < vetro.length; i++){
            if (vetro[i] % 2 == 0){
                System.out.println(vetro[i]);
            }
        }

    }

}