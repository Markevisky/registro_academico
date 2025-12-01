package br.edu.sistema;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Curso implements Avaliacao {
    private String codigo;
    private String nome;
    private Professor professorResponsavel;
    private List<Aluno> alunos;
    private Map<String, List<Double>> notas;

    public Curso(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
        this.alunos = new ArrayList<>();
        this.notas = new HashMap<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Professor getProfessorResponsavel() {
        return professorResponsavel;
    }

    public void atribuirProfessor(Professor professor) {
        this.professorResponsavel = professor;
        System.out.println("Professor " + professor.getNome() + " atribuído ao curso " + nome);
    }

    public void adicionarAluno(Aluno aluno) {
        if (!alunos.contains(aluno)) {
            alunos.add(aluno);
            notas.put(aluno.getMatricula(), new ArrayList<>());
            System.out.println("Aluno " + aluno.getNome() + " matriculado no curso " + nome);
        } else {
            System.out.println("Aluno " + aluno.getNome() + " já está matriculado neste curso.");
        }
    }

    public void removerAluno(Aluno aluno) {
        if (alunos.remove(aluno)) {
            notas.remove(aluno.getMatricula());
            System.out.println("Aluno " + aluno.getNome() + " removido do curso " + nome);
        } else {
            System.out.println("Aluno " + aluno.getNome() + " não encontrado no curso.");
        }
    }

    public void listarAlunos() {
        System.out.println("\n=== ALUNOS MATRICULADOS NO CURSO " + nome.toUpperCase() + " ===");
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno matriculado.");
        } else {
            for (int i = 0; i < alunos.size(); i++) {
                Aluno aluno = alunos.get(i);
                System.out.println((i + 1) + ". " + aluno.getNome() + " (Matrícula: " + aluno.getMatricula() + ")");
            }
        }
        System.out.println("================================================\n");
    }

    public void imprimirDetalhes() {
        System.out.println("\n================================");
        System.out.println("        DETALHES DO CURSO");
        System.out.println("===================================");
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        if (professorResponsavel != null) {
            System.out.println("Professor Responsável: " + professorResponsavel.getNome());
            System.out.println("Departamento: " + professorResponsavel.getDepartamento());
        } else {
            System.out.println("Professor Responsável: Não atribuído");
        }
        System.out.println("Número de Alunos Matriculados: " + alunos.size());
        System.out.println("========================================\n");
    }

    @Override
    public void registrarNota(String matriculaAluno, double nota) {
        if (notas.containsKey(matriculaAluno)) {
            notas.get(matriculaAluno).add(nota);
            String nomeAluno = buscarNomeAluno(matriculaAluno);
            System.out.println("Nota " + nota + " registrada para o aluno " + nomeAluno);
        } else {
            System.out.println("Aluno com matrícula " + matriculaAluno + " não encontrado no curso.");
        }
    }

    @Override
    public double calcularMedia(String matriculaAluno) {
        if (notas.containsKey(matriculaAluno)) {
            List<Double> notasAluno = notas.get(matriculaAluno);
            if (notasAluno.isEmpty()) {
                return 0.0;
            }
            double soma = 0.0;
            for (Double nota : notasAluno) {
                soma += nota;
            }
            return soma / notasAluno.size();
        }
        return 0.0;
    }

    @Override
    public void relatorioMedias() {
        System.out.println("\n========================================");
        System.out.println("      RELATÓRIO DE MÉDIAS - " + nome.toUpperCase());
        System.out.println("========================================");
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno matriculado no curso.");
        } else {
            for (Aluno aluno : alunos) {
                double media = calcularMedia(aluno.getMatricula());
                String situacao = media >= 7.0 ? "APROVADO" : (media >= 5.0 ? "RECUPERAÇÃO" : "REPROVADO");
                System.out.printf("Aluno: %-20s | Matrícula: %-10s | Média: %.2f | Situação: %s%n",
                        aluno.getNome(), aluno.getMatricula(), media, situacao);
            }
        }
        System.out.println("========================================\n");
    }

    public void imprimirRelatorioAcademico() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              RELATÓRIO ACADÊMICO COMPLETO              ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        imprimirDetalhes();
        
        if (professorResponsavel != null) {
            System.out.println("--- DADOS DO PROFESSOR RESPONSÁVEL ---");
            professorResponsavel.imprimirInformacoes();
        }
        
        System.out.println("\n--- ALUNOS E NOTAS ---");
        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno matriculado.");
        } else {
            for (Aluno aluno : alunos) {
                System.out.println("\n" + aluno.getNome() + " (Matrícula: " + aluno.getMatricula() + ")");
                List<Double> notasAluno = notas.get(aluno.getMatricula());
                if (notasAluno != null && !notasAluno.isEmpty()) {
                    System.out.print("  Notas: ");
                    for (int i = 0; i < notasAluno.size(); i++) {
                        System.out.print(notasAluno.get(i));
                        if (i < notasAluno.size() - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.println();
                    System.out.printf("  Média: %.2f%n", calcularMedia(aluno.getMatricula()));
                } else {
                    System.out.println("  Nenhuma nota registrada.");
                }
            }
        }
        
        relatorioMedias();
        
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║              FIM DO RELATÓRIO              ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
    }

    private String buscarNomeAluno(String matricula) {
        for (Aluno aluno : alunos) {
            if (aluno.getMatricula().equals(matricula)) {
                return aluno.getNome();
            }
        }
        return "Desconhecido";
    }
}
