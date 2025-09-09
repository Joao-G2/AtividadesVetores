import java.util.Scanner;

public class atividade5 {

    public static void main(String[] args){

        Scanner nomes = new Scanner(System.in);


        System.out.println("Escreva três nomes, somente o primeiro nome: ");

        String nome1 = nomes.nextLine();
        String nome2 = nomes.nextLine();
        String nome3 = nomes.nextLine();


        String[] sabonete = {nome1, nome2, nome3};


        System.out.println("Os nomes são: " + sabonete[0] + ", " + sabonete[1] +  " e " + sabonete[2]);







    }
}