package org.model;

public class Turma {
    // Atributos privados
    private String nomeTurma;
    private String[] alunos;

    // Construtor sem parâmetros
    public Turma() {
        this.nomeTurma = "Sem Nome";
        this.alunos = new String[5];
    }

    // Construtor com parâmetros
    public Turma(String nomeTurma, String[] alunos) {
        this.nomeTurma = nomeTurma;
        this.alunos = alunos;
    }

    // Método para imprimir informações da turma
    public void imprimirTurma() {
        System.out.println("Turma: " + nomeTurma);
        System.out.println("Alunos:");
        for (String aluno : alunos) {
            if (aluno != null) {
                System.out.println("- " + aluno);
            }
        }
    }

    // Método que conta quantos alunos estão cadastrados
    public int quantidadeAlunos() {
        int contador = 0;
        for (String aluno : alunos) {
            if (aluno != null) {
                contador++;
            }
        }
        return contador;
    }

    // Método que busca um aluno pelo nome
    public boolean buscarAluno(String nome) {
        for (String aluno : alunos) {
            if (nome.equals(aluno)) {
                return true;
            }
        }
        return false;
    }
}

