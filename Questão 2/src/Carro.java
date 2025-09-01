public class Carro {
    private String Marca;
    private int Ano;

    public String getMarca() {
        return this.Marca;
    }

    public int getAno() {
        return this.Ano;
    }

    public Carro(String Marca, int Ano) {
        this.Marca = Marca;
        this.Ano = Ano;
    }
}