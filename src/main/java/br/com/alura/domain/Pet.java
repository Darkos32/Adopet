package br.com.alura.domain;

public class Pet {
    public final long id;
    public final String nome, tipo, raca;
    public final int idade;

    public Pet(long id, String nome, String tipo, String raca, int idade) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.raca = raca;
        this.idade = idade;
    }
}
