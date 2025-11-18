public class Cachorro extends Animal {

    public Cachorro(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public void emitirSom() {
        System.out.println(getNome() + ": Au Au!");
    }

    @Override
    public String toString() {
        return "Cachorro - " + super.toString();
    }
}

