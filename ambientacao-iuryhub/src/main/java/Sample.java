import java.util.Random;

public class Sample {
    public static void main(String[] args) {
        int MAX_VALUE = 1000;
        int tamanhoArray = 10;
        Random rand = new Random();

        while (tamanhoArray <= MAX_VALUE) {
            String[] array = new String[tamanhoArray];

            for (int i = 0; i < array.length; i++) {
                int numeroAleatorio = rand.nextInt(100); // números entre 0 e 99
                array[i] = String.valueOf(numeroAleatorio);
            }

            // imprime o array como uma linha
            for (String s : array) {
                System.out.print(s + " ");
            }
            System.out.println();

            tamanhoArray += 10;
        }
    }
}

