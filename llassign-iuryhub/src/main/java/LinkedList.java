public class LinkedList {
    
    private Node head;
    private Node tail;
    private int size;

    
    public LinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
   
    public boolean isEmpty() {
        return this.size == 0;
    }

    public void addFirst(int valor) {
        Node novoNode = new Node(valor);
        if(isEmpty()) {
            this.head = novoNode;
            this.tail = novoNode;
        }
        else {
            novoNode.next = this.head;
            this.head.prev = novoNode;
            this.head = novoNode;
        }
        this.size ++;
    }

    public void addLast(int valor) {
        Node novoNode = new Node(valor);
        if(isEmpty()) {
            this.head = novoNode;
            this.tail = novoNode;
        }
        else {
            novoNode.prev = this.tail;
            this.tail.next = novoNode;
            this.tail = novoNode;
        }
        this.size ++;
    }

    // adiciona um valor na posição passada como parâmetro
    public void add(int index, int valor) {
        if(isEmpty()) {
            throw new IndexOutOfBoundsException();
        }
        if(index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException();
        }
        if(index == 0) {
            addFirst(valor);
        }
        else if(index == this.size - 1) {
            addLast(valor);
        }
        else{
          Node novoNode = new Node(valor);
          Node aux = this.head;
          for(int i = 0; i < index; i ++) {
              aux = aux.next;
          }
          novoNode.next = aux;
          novoNode.prev = aux.prev;
          aux.prev = novoNode;
          novoNode.prev.next = novoNode;
          this.size ++;
      }
    }

    public int getFirst() {
        if(isEmpty()) {
            throw new IndexOutOfBoundsException();
        }
        return this.head.value;
    }

    public int getLast() {
        if(isEmpty()) {
            throw new IndexOutOfBoundsException();
        }
        return this.tail.value;
    }

    // retorna o elemento na posição  passada como parâmetro
    // deve lançar IndexOutOfBoundsException se o índice não for válido.
    public int get(int index) {
        if(index < 0 || index >= this.size){
            throw new IndexOutOfBoundsException();
        }
        Node aux = this.head;
        for(int i = 0; i < index; i ++) {
            aux = aux.next;
        }
        return aux.value;
    }

    // deve lançar exceção caso a fila esteja vazia.
    public int removeFirst() {
        if(isEmpty()) {
            throw new IndexOutOfBoundsException();
        }
        Node removido = this.head;
        if(this.size == 1) {
            this.head = null;
            this.tail = null;
        } else {
            this.head = this.head.next;
            this.head.prev = null;
        }
        this.size --;
        return removido.value;
    }

    // deve lançar exceção caso a fila esteja vazia.
    public int removeLast() {
        if(isEmpty()) {
            throw new IndexOutOfBoundsException();
        }
        Node removido = this.tail;
        this.tail = this.tail.prev;
        this.size --;
        return removido.value;
    }

    // remove o valor no índice passado como parâmetro. retorna o valor removido.
    // lançar exceção se o índice não for válido.
    public int remove(int index) {
        if(index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException();
        }
        Node aux = this.head;
        if(index == 0) {
            return removeFirst();
        }
        if(index == this.size - 1) {
            return removeLast();
        }
        for(int i = 0; i < index; i ++) {
            aux = aux.next;
        }
        aux.prev.next = aux.next;
        aux.next.prev = aux.prev;
        this.size --;
        return aux.value;
    }

    // remove a primeira ocorrência do elemento cujo valor foi passado como parâmetro.
    // se não encontrar, não faça nada. true se remover, false se não remover.
    public boolean removeByValue(int value) {
        if(isEmpty()) {
            return false;
        }
        Node aux = this.head;
        for(int i = 0; i < this.size; i ++) {
            if(aux.value == value) {
                remove(i);
                return true;
            }
            aux = aux.next;
        }
        return false;
    }

    // retorna a posição da primeira ocorrência do valor passado como parâmetro.
    public int indexOf(int value) {
        Node aux = this.head;
        for(int i = 0; i < this.size; i ++) {
            if(aux.value == value) {
                return i;
            }
            aux = aux.next;
        }
        return -1;
    }

    public boolean contain(int v) {
        return false;
    }
   
    // Deve retornar a posição da última ocorrência do elemento passado como parâmetro. 
    public int lastIndexOf(int valor) {
        Node aux = this.head;
        int idNode = -1;
        for(int i = 0; i < this.size; i ++) {
            if(aux.value == valor) {
                idNode = i;
            }
            aux = aux.next;
        }
        return idNode;
    }
    
    // deve retornar uma string representando a lista. 
    public String toString() {
        if (isEmpty()) return "";

        Node aux = this.head;
        String out = "";
        while (aux != null) {
            out += aux.value + ", ";
            aux = aux.next;
        }
        return out.substring(0, out.length() - 2);
    }
    
    public int size() {
        return this.size;
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.add(0,12);
        System.out.println(list.size());
        System.out.println(list.toString());
        System.out.println(list.removeByValue(2));
        System.out.println(list.size());
        System.out.println(list.removeByValue(3));
        System.out.println(list.size());
    }
}

class Node {

    int value;
    Node prev;
    Node next;

    Node(int v) {
        this.value = v;
    }

}
