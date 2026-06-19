package com.projectnik.pacientes;

public class PacienteAmbulatorial extends Pacientes{
    private final String especialidade;
    private final String proximaConsulta;

    public PacienteAmbulatorial(String nome, int idade, String especialidade, String proximaConsulta){
        super(nome, idade);
        this.especialidade = especialidade;
        this.proximaConsulta = proximaConsulta;
    }

    public void exibirInfo(){
        System.out.printf("""
                Nome: %s
                Idade: %d
                Prontuário: %s
                Especialidade: %s
                Proxima Consulta: %s
                """, getNome(), getIdade(), getNumeroProntuario(), especialidade, proximaConsulta);
    }
}
