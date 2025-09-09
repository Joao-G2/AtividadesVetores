public class atividade3 {

    public static void main(String[] args) {

        int[] cabuloso = {5, 10};

        System.out.println("Antes das trocas os valores são: " + cabuloso[0] + cabuloso[1]);

        int temp = cabuloso[0];
        cabuloso[0] = cabuloso[1];
        cabuloso[1] = temp;

        System.out.println("Após a mudança fica: vetor [0]" + cabuloso[0]+ ". E o vetor[1] fica " + cabuloso[1] );

    }
}
