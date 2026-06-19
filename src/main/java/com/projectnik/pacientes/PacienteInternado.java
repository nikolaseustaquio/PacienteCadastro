package com.projectnik.pacientes;

public class PacienteInternado extends Pacientes{
    private final int quarto;
    private final int diasInternados;

    public PacienteInternado(String nome, int idade, int quarto, int diasInternados){
        super(nome, idade);
        this.quarto = quarto;
        this.diasInternados = diasInternados;
    }

    public void exibirInfo(){
        System.out.printf("""
                Nome: %s
                Idade: %d
                Prontuário: %s
                Quarto: %d
                Dias internados: %d
                """, getNome(), getIdade(), getNumeroProntuario(), quarto, diasInternados);
    }

}
