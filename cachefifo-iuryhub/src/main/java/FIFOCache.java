import java.util.NoSuchElementException;

public class FIFOCache {
	
	private int head;
	private int tail;
	private int size;
	private String[] lista;
	
    // sua fila deve seguir a abordagem circular que vimos em sala de aula.
    // isso implica em dizer quer adições e remoções são O(1).
    public FIFOCache(int capacidade) {
        this.size = 0;
        this.head = -1;
        this.tail = -1;
        this.lista = new String[capacidade];
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isFull() {
        return this.size == this.lista.length;
    }

    // deve sobrescerver o mais antigo caso a fila esteja cheia.
    public void addLast(String chave) {
    if (isEmpty()) {
        this.head = 0;
        this.tail = 0;
        this.lista[tail] = chave;
        this.size++;
    } else if (isFull()) {
        this.head = (this.head + 1) % this.lista.length;
        this.tail = (this.tail + 1) % this.lista.length;
        this.lista[tail] = chave;
    } else {
        this.tail = (this.tail + 1) % this.lista.length;
        this.lista[tail] = chave;
        this.size++;
    }
}

    // deve lançar exceção caso a fila esteja vazia.
    public String removeFirst() {
        if(isEmpty()) {
        	throw new NoSuchElementException();
        }
        String ele = getFirst();
        this.head = (this.head + 1) % this.lista.length;
        return ele;
    }

    // deve lançar exceção caso a fila esteja vazia. apenas retorna o primeiro da fila, sem
    // remover;
    public String getFirst() {
    	if(isEmpty()) {
        	throw new NoSuchElementException();
        }
    	return this.lista[this.head];
    }

    // deve lançar exceção caso a fila esteja vazia. apenas retorna o último da fila, sem
    // remover;
    public String getLast() {
    	if(isEmpty()) {
        	throw new NoSuchElementException();
        }
    	return this.lista[this.tail];
    }

    // deve retornar uma string representando a fila. 
    public String toString() {
        return "";
    }
    
    public int size() {
        return this.size;
    }

    public boolean contains(String chave) {
    if (isEmpty()) return false;
    
    int index = head;
    for (int i = 0; i < size; i++) {
        if (lista[index].equals(chave)) return true;
        index = (index + 1) % lista.length;
    }
    return false;
}

    

}
