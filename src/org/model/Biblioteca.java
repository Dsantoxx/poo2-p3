package org.model;

public class Biblioteca {
    // Atributos privados
    private String nome;
    private String[] livros;

    // Construtor sem parâmetros
    public Biblioteca() {
        this.nome = "Biblioteca Desconhecida";
        this.livros = new String[10];
    }

    // Construtor com parâmetros
    public Biblioteca(String nome, String[] livros) {
        this.nome = nome;
        this.livros = livros;
    }

    // Método para imprimir informações da biblioteca
    public void imprimirLivros() {
        System.out.println("Biblioteca: " + nome);
        System.out.println("Lista de livros:");
        for (String livro : livros) {
            if (livro != null) {
                System.out.println("- " + livro);
            }
        }
    }

    // Método sem parâmetros que conta quantos livros existem
    public int contarLivrosDisponiveis() {
        int contador = 0;
        for (String livro : livros) {
            if (livro != null) {
                contador++;
            }
        }
        return contador;
    }

    // Método que verifica se um livro existe na biblioteca
    public boolean verificarDisponibilidade(String nomeLivro) {
        for (String livro : livros) {
            if (nomeLivro.equals(livro)) {
                return true;
            }
        }
        return false;
    }
}

