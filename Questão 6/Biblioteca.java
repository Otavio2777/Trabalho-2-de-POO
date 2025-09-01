import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    Livro[] livros;

    int contador;

    public Biblioteca(int capacidade) {
        this.livros = new Livro[capacidade];
    }
    public void adicionarLivro(Livro livro) {
        this.livros[this.contador] = livro;
        this.contador++;
    }
    public void emprestarlivro(String titulo) {
        for (int i = 0; i < this.contador; i++) {
            if (this.livros[i].getTitulo().equals(titulo)) {
                this.livros[i].emprestar();
            }
        }
    }
    public void devolverlivro(String titulo) {
        for (int i = 0; i < this.contador; i++) {
            if (this.livros[i].getTitulo().equals(titulo)) {
                this.livros[i].devolver();
            }
        }
    }
    public void mostrarlivros() {
        for (int i = 0; i < this.contador; i++) {
            System.out.println(this.livros[i].getTitulo());
            if (this.livros[i].isDisponivel()) {
                System.out.println("Disponivel");
            }else {
                System.out.println("Emprestado");
            }
                
            
            
        }
    }
}

