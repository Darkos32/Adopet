package br.com.alura.domain;

public class Abrigo {
    public final String nome, telefone, email;
    private long id;
    private Pet[] pets;

    public Abrigo(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }
    
    public long getId() {
        return this.id;
    }

    public Pet[] getPets() {
        return pets;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setPets(Pet[] pets) {
        this.pets = pets;
    }

}
