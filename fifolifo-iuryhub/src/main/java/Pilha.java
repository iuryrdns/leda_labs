public class Pilha {
  
  private int topo;
  private int[] pilha;

  public Pilha(int capacidade) {
    this.topo = -1;
    this.pilha = new int[capacidade];
  }

  public boolean isEmpty() {
      return this.topo == -1;
  }

  public boolean isFull() {
      return this.topo + 1 == this.pilha.length;
  }

  // deve lançar exceção caso a pilha esteja cheia.
  public void push(int valor) {
    if(isFull()) {
      throw new RuntimeException("Pilha cheia");
    }
    this.pilha[++this.topo] = valor;
  }

  // deve lançar exceção caso a pilha esteja vazia.
  public int pop() {
    if(isEmpty()) {
      throw new RuntimeException("Pilha vazia");
    }
    return this.pilha[this.topo--];
  }

  // deve lançar exceção caso a pilha esteja vazia.
  public int peek() {
    if(isEmpty()) {
      throw new RuntimeException("Pilha vazia");
    }
    return this.pilha[this.topo];
  }


  // deve retornar uma string representando a pilha. Veja os testes para a especificação
  // detalhada. Não é permitido iterar diretamente sobre o array ou criar arrays. Crie outra pilha, se preciso. Use as operações push, pop,
  // isEmpty etc. 
  public String toString() {
    if(this.isEmpty()) {
      return "";
    }
    String retorno = "";
    Pilha pilhaAux = new Pilha(this.topo + 1);
    while (!this.isEmpty()) {
      int e = this.pop();
      pilhaAux.push(e);
      retorno += e;
      if(this.topo >= 0) {
        retorno += ", ";
      }
    }
    while(!pilhaAux.isEmpty()) {
      int e = pilhaAux.pop();
      this.push(e);
    }
    return retorno;
  }
  
  // Deve retornar a posição da primeira ocorrência do elemento passado como parâmetro. Note que
  // o topo sempre está na primeira posição (0), abaixo do topo é a posição 1 etc. Não confunda
  // com os índices do array. Interprete os testes para a especificação mais detalhada.
  // Não é permitido iterar diretamente sobre o array. Use as operações push, pop,
  // isEmpty etc.
  public int indexOf(int valor) {
    if(this.isEmpty()) {
      return -1;
    }
    Pilha pilhaAux = new Pilha(this.topo + 1);
    while (!this.isEmpty()) {
      int e = this.pop();
      pilhaAux.push(e);
      if(e == valor) {
        int retorno = pilhaAux.size() - 1;
        while(!pilhaAux.isEmpty()) {
          int aux = pilhaAux.pop();
          this.push(aux);
        }
        return retorno;
      }
    }
    return -1;
  }

  public int size() {
      return this.topo + 1;
  }
/*
  public static void main(String[] args) {
    Pilha p = new Pilha(5);
    p.push(1);
    p.push(2);
    String retorno = p.toString();
    System.out.println(retorno);
  }*/
}
