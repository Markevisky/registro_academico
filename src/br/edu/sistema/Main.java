package br.edu.sistema;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════╗");
        System.out.println("║           SISTEMA ACADÊMICO - DEMONSTRAÇÃO            ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝\n");

        Professor prof1 = new Professor(
            "Dr. Carlos Alberto Silva",
            "306.509.790-79",
            LocalDate.of(1975, 3, 15),
            "Departamento de Computação",
            "Inteligência Artificial"
        );

        Professor prof2 = new Professor(
            "Dra. Maria Fernanda Costa",
            "736.893.720-46",
            LocalDate.of(1980, 7, 22),
            "Departamento de Matemática",
            "Álgebra Linear"
        );

        Aluno aluno1 = new Aluno(
            "João Pedro Santos",
            "823.975.320-50",
            LocalDate.of(2000, 5, 10),
            "2024001",
            "Ciência da Computação"
        );

        Aluno aluno2 = new Aluno(
            "Ana Carolina Oliveira",
            "328.139.270-90",
            LocalDate.of(2001, 8, 25),
            "2024002",
            "Ciência da Computação"
        );

        Aluno aluno3 = new Aluno(
            "Lucas Gabriel Ferreira",
            "666.211.010-82",
            LocalDate.of(1999, 12, 3),
            "2024003",
            "Ciência da Computação"
        );

        System.out.println("=== CRIANDO CURSO E ATRIBUINDO PROFESSOR ===\n");
        
        Curso cursoIA = new Curso("CC001", "Introdução à Inteligência Artificial");
        cursoIA.atribuirProfessor(prof1);
        
        System.out.println("\n=== MATRICULANDO ALUNOS ===\n");
        
        cursoIA.adicionarAluno(aluno1);
        cursoIA.adicionarAluno(aluno2);
        cursoIA.adicionarAluno(aluno3);
        
        System.out.println("\n=== REGISTRANDO NOTAS ===\n");
        
        cursoIA.registrarNota("2024001", 8.5);
        cursoIA.registrarNota("2024001", 7.0);
        cursoIA.registrarNota("2024001", 9.0);
        
        cursoIA.registrarNota("2024002", 9.5);
        cursoIA.registrarNota("2024002", 8.5);
        cursoIA.registrarNota("2024002", 10.0);
        
        cursoIA.registrarNota("2024003", 6.0);
        cursoIA.registrarNota("2024003", 5.5);
        cursoIA.registrarNota("2024003", 4.5);
        
        System.out.println("\n=== LISTANDO ALUNOS DO CURSO ===");
        cursoIA.listarAlunos();
        
        System.out.println("=== RELATÓRIO ACADÊMICO COMPLETO ===");
        cursoIA.imprimirRelatorioAcademico();
        
        System.out.println("╔════════════════════════════════════════════════╗");
        System.out.println("║          DEMONSTRAÇÃO DE POLIMORFISMO          ║");
        System.out.println("╚════════════════════════════════════════════════╝\n");
        
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(prof1);
        pessoas.add(prof2);
        pessoas.add(aluno1);
        pessoas.add(aluno2);
        pessoas.add(aluno3);
        
        System.out.println("Percorrendo lista de Pessoa e chamando imprimirInformacoes():\n");
        
        for (Pessoa pessoa : pessoas) {
            pessoa.imprimirInformacoes();
            System.out.println();
        }
        
        System.out.println("╔═══════════════════════════════════════════════╗");
        System.out.println("║              FIM DA DEMONSTRAÇÃO              ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
    }
}
