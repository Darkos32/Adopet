package br.com.alura.domain;

public class Pet {
    
    public final String nome, tipo, raca,cor;
    public final int idade;
    public final float peso;

    public Pet( String nome, String tipo, String raca, int idade, String cor, float peso) {
        
        this.nome = nome;
        this.tipo = tipo;
        this.raca = raca;
        this.idade = idade;
        this.cor = cor;
        this.peso = peso;
    }
}
