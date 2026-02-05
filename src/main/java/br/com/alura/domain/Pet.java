package br.com.alura.domain;

public class Pet {

    private String nome, tipo, raca, cor;
    private int idade;
    private float peso;
    private long id;

    public Pet() {
        
    }

    public Pet(String nome, String tipo, String raca, int idade, String cor, float peso) {

        this.nome = nome;
        this.tipo = tipo;
        this.raca = raca;
        this.idade = idade;
        this.cor = cor;
        this.peso = peso;
    }

    public String getCor() {
        return cor;
    }

    public long getId() {
        return this.id;
    }

    public int getIdade() {
        return idade;
    }

    public String getNome() {
        return nome;
    }

    public float getPeso() {
        return peso;
    }

    public String getRaca() {
        return raca;
    }

    public String getTipo() {
        return tipo;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
