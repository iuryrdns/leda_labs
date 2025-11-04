package roteiro.hash.iuryhub;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class App {
    public static void main(String[] args) {
        System.out.println("TESTE PELO METODO DA MULTIPLICAÇÃO");
        Hash hash = new Hash();
        StringBuilder resultado = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String entrada = reader.readLine();

            while (entrada != null && !entrada.trim().isEmpty()) {
                int valor = Integer.parseInt(entrada.trim());
                hash.put(valor, valor);
                entrada = reader.readLine();
            }
            
            for(int i = 0; i < 53; i ++) {
                resultado.append(String.format("%d, %s\n", i, hash.get(i)));
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler a entrada: " + e.getMessage());
        }

        System.out.println(resultado);
        System.out.println(hash.NumeroColisao());
    }
}