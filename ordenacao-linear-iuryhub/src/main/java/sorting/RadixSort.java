package sorting;

public class RadixSort {

    // Método principal do Radix Sort
    public int[] radixSort(int[] v) {
        if (v == null || v.length == 0) {
            return v;
        }

        // Encontra o maior número para saber o número de dígitos
        int max = v[0];
        for (int i = 1; i < v.length; i++) {
            if (v[i] > max) {
                max = v[i];
            }
        }

        // Faz o Counting Sort para cada dígito (exp = 1 para unidades, 10 para dezenas, etc.)
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(v, exp);
        }
        return v;
    }

    // Counting Sort modificado para ordenar por um dígito específico (exp)
    private void countingSortByDigit(int[] v, int exp) {
        int n = v.length;
        int[] output = new int[n]; // Array de saída
        int[] count = new int[10]; // Array de contagem para dígitos de 0 a 9

        // Inicializa o array de contagem com zeros
        for (int i = 0; i < 10; i++) {
            count[i] = 0;
        }

        // Armazena a contagem de ocorrências de cada dígito
        for (int i = 0; i < n; i++) {
            count[(v[i] / exp) % 10]++;
        }

        // Modifica o array de contagem para conter a posição real de cada dígito
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Constrói o array de saída
        // Percorre de trás para frente para garantir estabilidade
        for (int i = n - 1; i >= 0; i--) {
            int digit = (v[i] / exp) % 10;
            output[count[digit] - 1] = v[i];
            count[digit]--;
        }

        // Copia os elementos ordenados de volta para o array original
        for (int i = 0; i < n; i++) {
            v[i] = output[i];
        }
    }
}
