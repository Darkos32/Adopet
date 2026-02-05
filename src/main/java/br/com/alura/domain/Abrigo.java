package br.com.alura.domain;

public class Abrigo {
    private String nome, telefone, email;
    private long id;
    private Pet[] pets;

    public Abrigo() {
        
    }
    public Abrigo(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public long getId() {
        return this.id;
    }

    public String getNome() {
        return nome;
    }

    public Pet[] getPets() {
        return pets;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPets(Pet[] pets) {
        this.pets = pets;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "\"nome\":\""+this.nome+"\",\"telefone\":\""+this.telefone+"\",\"email\":\""+this.email+"\"";
    }

}
