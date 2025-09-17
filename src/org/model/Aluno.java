package org.model;

public class Aluno {

    private String nome;         // Nome do aluno
    private double[] notas;      // Vetor de notas (4 posições)

    // Construtor sem parâmetros
    public Aluno() {
        this.nome = "Desconhecido";
        this.notas = new double[4];
    }

    // Construtor com parâmetros
    public Aluno(String nome, double n1, double n2, double n3, double n4) {
        this.nome = nome;
        this.notas = new double[4];
        this.notas[0] = n1;
        this.notas[1] = n2;
        this.notas[2] = n3;
        this.notas[3] = n4;
    }

    // Método para imprimir informações do aluno
    public void imprimirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.print("Notas: ");
        for (double nota : notas) {
            System.out.print(nota + " ");
        }
        System.out.println();
    }

    // Método sem parâmetros que calcula a média
    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }

    // Método com parâmetro que verifica se todas as notas >= valor
    public boolean verificarNotaAprovacao(double valor) {
        for (double nota : notas) {
            if (nota < valor) {
                return false;
            }
        }
        return true;
    }
}
