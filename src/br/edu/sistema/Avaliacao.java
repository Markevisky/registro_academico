package br.edu.sistema;

public interface Avaliacao {
    void registrarNota(String matriculaAluno, double nota);
    double calcularMedia(String matriculaAluno);
    void relatorioMedias();
}
