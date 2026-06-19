package com.projectnik.pacientes;

public class Pessoas {
    private final String nome;
    private final int idade;

    public Pessoas(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }

    public void exibirInfo(){
        System.out.printf("""
                Nome: %s
                Idade: %d
                """, nome, idade);
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}
