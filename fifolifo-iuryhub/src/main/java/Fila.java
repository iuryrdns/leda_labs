import java.io.EOFException;
import java.util.Arrays;

public class Fila {
    
    private int[] fila;
    private int head;
    private int tail;
    private int size;

    // sua fila deve seguir a abordagem circular que vimos em sala de aula.
    // isso implica em dizer quer adições e remoções são O(1).
    public Fila(int capacidade) {
        this.fila = new int[capacidade];
        this.head = -1;
        this.tail = -1;
        this.size = 0;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isFull() {
        return this.size >= this.fila.length;
    }

    // deve lançar exceção caso a fila esteja cheia.
    public void addLast(int valor) throws IllegalStateException{
        if (isFull()) {
            throw new IllegalStateException("Fila cheia");
        }

        if(isEmpty()) {
            this.head = 0;
        }


        this.tail = (this.tail + 1) % this.fila.length;
        this.fila[this.tail] = valor;
        this.size ++;
        
    }

    // deve lançar exceção caso a fila esteja vazia.
    public int removeFirst() throws IllegalStateException{
        if(isEmpty()) {
            throw new IllegalStateException("Fila vazia");
        }
        int valor = this.fila[this.head];
        this.size --;
        if (isEmpty()) {
            this.head = -1;
            this.tail = -1;
        } else {
            this.head = (this.head + 1) % this.fila.length;
        }
        return valor;

    }

    // deve lançar exceção caso a fila esteja vazia. apenas retorna o primeiro da fila, sem
    // remover;
    public int getFirst() throws IllegalStateException{
        if(isEmpty()) {
            throw new IllegalStateException("Fila vazia");
        }
        return this.fila[this.head];
    }

    // deve lançar exceção caso a fila esteja vazia. apenas retorna o último da fila, sem
    // remover;
    public int getLast() throws IllegalStateException{
        if(isEmpty()) {
            throw new IllegalStateException("Fila vazia");
        }
        return this.fila[this.tail];
    }

    // deve retornar uma string representando a fila. 
    public String toString() {
        if(isEmpty()) {
            return "";
        }
        String result = "";
        for(int i = 0; i < this.size; i ++) {
            result += this.fila[(head + i) % this.fila.length];
            if(i < this.size - 1) {
                result += ", ";
            }
        }
        return result;
    }
    
    // Deve retornar a posição da primeira ocorrência do elemento passado como parâmetro. 
    public int indexOf(int valor) {
        if(isEmpty()) {
            return -1;
        }
        int pointer = this.head;
        for(int i = 0; i < this.size; i ++) {
            if(this.fila[pointer] == valor) {
                return i;
            }
            pointer = (pointer + 1) % this.fila.length;
        }
        return -1;
    }

    // Deve retornar a posição da última ocorrência do elemento passado como parâmetro. 
    public int lastIndexOf(int valor) {
        if(isEmpty()) {
            return -1;
        }
        int lastFound = -1;
        int pointer = this.head;
        for(int i = 0; i < this.size; i ++) {
            if(this.fila[pointer] == valor) {
                lastFound = i;
            }
            pointer = (pointer + 1) % this.fila.length;
        }
        return lastFound;
    }
    
    public int size() {
        return this.size;
    }

}
