import java.util.Scanner;

public class atividade4 {
    public static void main(String[] args){

        Scanner lenda = new Scanner(System.in);

        System.out.println("Insira três números inteiros:  ");
        int sapo = lenda.nextInt();
        int boi = lenda.nextByte();
        int babilonico = lenda.nextInt();


        int[] vetore ={sapo, boi, babilonico} ;

        int media = ((vetore[1] + vetore[2] + vetore[0])/3);


        System.out.println("Os números foram: " + vetore[0] + " " + vetore[1] + " " + vetore[2]);
        System.out.println("A média fica: " + media);




    }
}