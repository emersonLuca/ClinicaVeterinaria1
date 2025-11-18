public class Gato extends Animal {

    public Gato(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + ": Miau!");
    }

    @Override
    public String toString() {
        return "Gato - " + super.toString();
    }
}


