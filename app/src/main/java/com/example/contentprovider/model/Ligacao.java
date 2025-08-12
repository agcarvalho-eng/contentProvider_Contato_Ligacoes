package com.example.contentprovider.model;

public class Ligacao {
    private String nome;
    private String numero;
    private String duracao;

    public Ligacao(String nome, String numero, String duracao) {
        this.nome = nome;
        this.numero = numero;
        this.duracao = duracao;
    }

    public String getNome() {
        return nome;
    }

    public String getNumero() {
        return numero;
    }

    public String getDuracao() {
        return duracao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setDuracao(String duracao) {
        this.duracao = duracao;
    }
}
