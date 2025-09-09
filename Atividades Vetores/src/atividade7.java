import java.util.Scanner;

public class atividade7 {

    public static void main(String[] args){

        Scanner leitura = new Scanner(System.in);

        String[] nomes = new String[15];

        System.out.println("Digite 15 nomes: ");
        for (int i = 0; i < nomes.length; i++){
            nomes[i] = leitura.next();
        }

        System.out.println("Os nomes escritos de maneira que a lista fique de trÃ¡s pra frente fica: ");
        for (int i = nomes.length - 1; i >= 0; i--){
            System.out.println(nomes[i]);
        }
    }
}