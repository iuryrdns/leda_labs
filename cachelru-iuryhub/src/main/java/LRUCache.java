import linkedlist.LinkedList;

public class LRUCache {

    private LinkedList list;
    private final int TAMANHO_FIXO;

    // o tamanho da sua linkedlist não pode passar de `capacidade`.
    public LRUCache(int capacidade) {
        this.list = new LinkedList();
        this.TAMANHO_FIXO = capacidade;
    }

    public boolean isEmpty() {
        return this.list.isEmpty();
    }

    public boolean isFull() {
        return this.list.size() == TAMANHO_FIXO;
    }

    // deve ser O(1)
    public void addLast(String chave) {
        if(!isFull()) {
            this.list.addLast(chave);
        }
    }

    // deve ser O(n)
    // retorna o próprio valor se encontrar ou null.
    // Encontrando ou não, o elemento deve ser movido para o final da lista
    public String get(String value) {
        if(this.list.contain(value)) {
        	this.list.moveToTail(value);
        	return value;
        }
        if(!isFull()) this.list.moveToTail(value);
        else {
        	this.list.removeFirst();
        	this.list.moveToTail(value);
        }
        return null;
    }

    // O(1)
    public String getFirst() {
        return this.list.getFirst();
    }

    // O(1)
    public String getLast() {
        return this.list.getLast();
    }

    // deve retornar uma string representando a fila. 
    public String toString() {
        return this.list.toString();
    }
    
    public int size() {
        return this.list.size();
    }
}
