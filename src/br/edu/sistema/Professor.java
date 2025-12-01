package br.edu.sistema;

import java.time.LocalDate;

public class Professor extends Pessoa {
    private String departamento;
    private String area;

    public Professor(String nome, String CPF, LocalDate dataNascimento, String departamento, String area) {
        super(nome, CPF, dataNascimento);
        this.departamento = departamento;
        this.area = area;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    @Override
    public void imprimirInformacoes() {
        System.out.println("=== INFORMAÇÕES DO PROFESSOR ===");
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Data de Nascimento: " + getDataNascimentoFormatada());
        System.out.println("Departamento: " + departamento);
        System.out.println("Área de Atuação: " + area);
        System.out.println("================================");
    }
}
