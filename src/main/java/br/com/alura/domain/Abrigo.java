package br.com.alura.domain;

public class Abrigo {
    public final String nome, telefone, endereco;
    private long id;

    public Abrigo(String nome, String telefone, String endereco) {
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
    }
    
    public long getId() {
        return this.id;
    }

    public void setId(long id) {
        this.id = id;
    }

}
