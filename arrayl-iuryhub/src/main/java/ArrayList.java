public class ArrayList {

  private int[] array;
  private int tamanho;

  public ArrayList(int capacidadeInicial) {
    this.array = new int[capacidadeInicial];
    this.tamanho = 0;
  }

  public boolean isEmpty() {
    return this.tamanho == 0;
  }

  public void addFirst(int valor) {
    assegureCapacidade(this.tamanho + 1);
    shiftToRight(0);
    this.array[0] = valor;
    this.tamanho++;
  }

  public void addLast(int valor) {
    assegureCapacidade(this.tamanho + 1);
    this.array[this.tamanho] = valor;
    this.tamanho++;
  }

  public void add(int index, int valor) {
    if(index < 0 || index > this.tamanho) {
      throw new IndexOutOfBoundsException();
    }
    assegureCapacidade(this.tamanho + 1);
    shiftToRight(index);
    this.array[index] = valor;
    this.tamanho++;
  }

  private void resize(int novaCapacidade) {
    int[] novoArray = new int[novaCapacidade];
    for(int i = 0; i < this.tamanho; i++) {
      novoArray[i] = this.array[i];
    }
    this.array = novoArray;
  }

  public void assegureCapacidade(int capacidadePretendida) {
    if(capacidadePretendida > this.array.length) {
      resize(Math.max(this.array.length * 2, capacidadePretendida));
    }
  }

  public void shiftToLeft(int index) {
    for(int i = index; i < this.tamanho - 1; i++) {
      this.array[i] = this.array[i + 1];
    }
  }

  public void shiftToRight(int index) {
    for(int i = this.tamanho; i > index; i--) {
      this.array[i] = this.array[i - 1];
    }
  }

  public int getFirst() {
    if (this.isEmpty()) throw new IndexOutOfBoundsException();
    return this.array[0];
  }

  public int getLast() {
    if (this.isEmpty()) throw new IndexOutOfBoundsException();
    return this.array[this.tamanho - 1];
  }

  public int get(int index) {
    if(index < 0 || index >= this.tamanho) {
      throw new IndexOutOfBoundsException();
    }
    return this.array[index];
  }

  public int removeFirst() {
    if(this.isEmpty()) {
      throw new IndexOutOfBoundsException();
    }
    int valorRemovido = this.array[0];
    shiftToLeft(0);
    this.tamanho--;
    return valorRemovido;
  }

  public void removeLast() {
    if(this.isEmpty()) {
      throw new IndexOutOfBoundsException();
    }
    this.tamanho--;
  }

  public void remove(int index) {
    if(index < 0 || index >= this.tamanho) {
      throw new IndexOutOfBoundsException();
    }
    shiftToLeft(index);
    this.tamanho--;
  }

  public void removeByValue(int value) {
    for(int i = 0; i < this.tamanho; i++) {
      if(this.array[i] == value) {
        remove(i);
        return;
      }
    }
  }

  public int indexOf(int value) {
    for(int i = 0; i < this.tamanho; i++) {
      if(this.array[i] == value) {
        return i;
      }
    }
    return -1;
  }

  public int lastIndexOf(int valor) {
    for(int i = this.tamanho - 1; i >= 0; i--) {
      if(this.array[i] == valor) {
        return i;
      }
    }
    return -1;
  }

  public String toString() {
    StringBuilder sb = new StringBuilder();
    for(int i = 0; i < this.tamanho; i++) {
      sb.append(this.array[i]);
      if(i < this.tamanho - 1) {
        sb.append(", ");
      }
    }
    return sb.toString();
  }

  public int size() {
    return this.tamanho;
  }
}
