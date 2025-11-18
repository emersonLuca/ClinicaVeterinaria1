public class Pessoa {
    private String nome;
    private String telefone;
    private String tipo; // "dono" ou "veterinario"

    public Pessoa(String nome, String telefone, String tipo) {
        this.nome = nome;
        this.telefone = telefone;
        this.tipo = tipo;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getTipo() { return tipo; }

    @Override
    public String toString() {
        return nome + " | Tel: " + telefone + " | Tipo: " + tipo;
    }
}
