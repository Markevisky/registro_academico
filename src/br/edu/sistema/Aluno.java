package br.edu.sistema;

import java.time.LocalDate;

public class Aluno extends Pessoa {
    private String matricula;
    private String cursoAtual;

    public Aluno(String nome, String CPF, LocalDate dataNascimento, String matricula, String cursoAtual) {
        super(nome, CPF, dataNascimento);
        this.matricula = matricula;
        this.cursoAtual = cursoAtual;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCursoAtual() {
        return cursoAtual;
    }

    public void setCursoAtual(String cursoAtual) {
        this.cursoAtual = cursoAtual;
    }

    @Override
    public void imprimirInformacoes() {
        System.out.println("=== INFORMAÇÕES DO ALUNO ===");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Data de Nascimento: " + getDataNascimentoFormatada());
        System.out.println("Matrícula: " + matricula);
        System.out.println("Curso Atual: " + cursoAtual);
        System.out.println("============================");
    }
}
