public class App {
    public static void main(String[] args) throws Exception {
        Pessoa p1 = new Pessoa("João", 20, new Endereço("Rua 1", 123));
        p1.Mostrardados();
        Pessoa p2 = new Pessoa("Maria", 25, new Endereço("Rua 2", 456));
        p2.Mostrardados();
    }
}
