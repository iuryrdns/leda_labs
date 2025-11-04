package roteiro.hash.iuryhub;

import java.util.*;

public class Hash {
    static final int DEFAULT_SIZE = 53;
    private ArrayList<Integer>[] table;

    public Hash() {
        this.table = new ArrayList[DEFAULT_SIZE];
    }

    public void put(int key, int value) {
        int hashValue = hashMultiplicacao(key);
        
        if (this.table[hashValue] == null) {
        this.table[hashValue] = new ArrayList<>();
        }
        this.table[hashValue].add(value);

    }

    public String get(int key) {
        int hashValue = hashMultiplicacao(key);
        return this.table[hashValue].toString();

    }

    private static int hashMultiplicacao(int key) {
        return (int) (((key * 0.6180339887) % 1) * DEFAULT_SIZE);
    }

    private static int hashDivisao(int key) {
        return (int) (key % DEFAULT_SIZE);
    }
    
    public int NumeroColisao() {
    	int colisoes = 0;
    	for(int i = 0; i < this.table.length; i ++) {
    		colisoes += (this.table[i].size() - 1);
    	}
    	return colisoes;
    }
    
}