public class Pessoa {
    private String nome;
    private int idade;
    private Endereço endereço;

    public Pessoa(String nome, int idade, Endereço endereço) {
        this.nome = nome;
        this.idade = idade;
        this.endereço=endereço;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
    public void Mostrardados(){
        System.out.println("Nome: "+this.nome);
        System.out.println("idade: "+this.idade);
        System.out.println("Endereço: "+this.endereço.getRua());
        System.out.println("Numero: "+this.endereço.getNumero());
    }
}