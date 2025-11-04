import java.io.*;
import java.util.*;

public class Exemplo {

    public static void main(String[] args) {

        // lendo da entrada padrão
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String line = "";
            // Cabeçalho
            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split(" ");
               
                // medindo tempo de execução 
                long media = 0;
                for(int i = 0; i < 30; i++) {
                  long start = System.nanoTime();
                  // TODO incluir aqui chamada para o método sob análise
                  DuplicadosOtimizado(tokens);
                  long end = System.nanoTime();
                  media += end - start;
                }
                
                // saída padrão: método tempo tamanho_da_entrada
                System.out.println("DuplicadosOtimizado " + (media/30) + " " + tokens.length);

            }
        } catch (IOException ioe) {}

    }

    public static boolean Duplicados(String[] tokens) {
      for(int i = 0; i < tokens.length; i ++) {
        for(int j = i + 1; j < tokens.length; j ++) {
          if(tokens[i].equals(tokens[j])) return true;
        }
      }
      return false;
    }

    public static boolean DuplicadosOtimizado(String[] tokens) {
      HashSet<String> lista = new HashSet<>();
      for(String s : tokens) {
        if(lista.contains(s)) return true;
        else lista.add(s);
      }
      return false;
    }
}

