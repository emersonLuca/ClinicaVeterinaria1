public class Consulta {
    private String data;
    private Pessoa veterinario;
    private Animal animal;

    public Consulta(String data, Pessoa veterinario, Animal animal) {
        this.data = data;
        this.veterinario = veterinario;
        this.animal = animal;
    }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    @Override
    public String toString() {
        return "Consulta em " + data +
                " | Vet: " + veterinario.getNome() +
                " | Animal: " + animal.getNome();
    }
}
