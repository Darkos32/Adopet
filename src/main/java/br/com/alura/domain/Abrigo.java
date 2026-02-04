package br.com.alura.domain;

public class Abrigo {
    public final long id;
    public final String nome, telefone, endereco;

    public Abrigo(long id, String nome, String telefone, String endereco) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
    }

}
