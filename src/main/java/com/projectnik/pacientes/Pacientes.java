package com.projectnik.pacientes;
import java.util.UUID;

public class Pacientes extends Pessoas{
    private final String numeroProntuario;
    public Pacientes (String nome, int idade){
        super(nome,idade);
        this.numeroProntuario = UUID.randomUUID().toString().substring(0,8).toUpperCase();
    }
    public void exibirInfo(){
        System.out.printf("""
                Nome: %s
                Idade: %d
                Prontuário: %s
                """, getNome(), getIdade(), numeroProntuario);
    }

    public String getNumeroProntuario() {
        return numeroProntuario;
    }
}
