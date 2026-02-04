package br.com.alura.domain;

public class Pet {
    
    public final String nome, tipo, raca;
    public final int idade;

    public Pet( String nome, String tipo, String raca, int idade) {
        
        this.nome = nome;
        this.tipo = tipo;
        this.raca = raca;
        this.idade = idade;
    }
}
