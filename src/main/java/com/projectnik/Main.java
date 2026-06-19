package com.projectnik;

import com.projectnik.pacientes.PacienteAmbulatorial;
import com.projectnik.pacientes.PacienteInternado;
import com.projectnik.pacientes.Pessoas;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("""
                -----Sistema de Pacientes-----
                
                Nome;
                Idade;
                Numero do Pontuario;
                """);
        System.out.print("Nome Completo: ");
        String nome = sc.nextLine();
        System.out.print("Idade: ");
        int idade = sc.nextInt();
        System.out.print("É um paciente? [1] Sim | [2] Não\n->> ");
        int e = sc.nextInt();
        sc.nextLine();
        switch (e){
            case 1:
                System.out.print("""
                        
                        [1] Cadastrar Paciente Internado
                        [2] Cadastrar Paciente Ambulatorial
                        
                        ->>\s""");

                int c = sc.nextInt();
                sc.nextLine();
                switch (c){
                    case 1:
                        System.out.print("Quantos dias internados? ");
                        int diasInternados = sc.nextInt();
                        System.out.print("Qual o quarto? ");
                        int quarto = sc.nextInt();
                        PacienteInternado pacienteInternado = new PacienteInternado(nome, idade, quarto, diasInternados);
                        pacienteInternado.exibirInfo();
                        break;

                    case 2:
                        System.out.print("Especialidade: ");
                        String especialidade = sc.nextLine();
                        System.out.print("Proxima Consulta: ");
                        String proximaConsulta = sc.nextLine();
                        PacienteAmbulatorial pacienteAmbulatorial = new PacienteAmbulatorial(nome, idade, especialidade, proximaConsulta);
                        pacienteAmbulatorial.exibirInfo();
                        break;

                    default:
                        System.out.println("Opção de paciente inválida!");
                }
            break;

            case 2:
                Pessoas pessoas = new Pessoas(nome, idade);
                pessoas.exibirInfo();
                break;

            default:
                System.out.println("Opção Inválida!");
        }
    }
}
