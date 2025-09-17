package org.model;

public class Estoque {
    // Atributos privados
    private String produto;
    private int[] quantidades;

    // Construtor sem parâmetros
    public Estoque() {
        this.produto = "Produto Desconhecido";
        this.quantidades = new int[5];
    }

    // Construtor com parâmetros
    public Estoque(String produto, int q1, int q2, int q3, int q4, int q5) {
        this.produto = produto;
        this.quantidades = new int[5];
        this.quantidades[0] = q1;
        this.quantidades[1] = q2;
        this.quantidades[2] = q3;
        this.quantidades[3] = q4;
        this.quantidades[4] = q5;
    }

    // Método para imprimir informações do estoque
    public void imprimirEstoque() {
        System.out.println("Produto: " + produto);
        System.out.println("Quantidades por lote:");
        for (int i = 0; i < quantidades.length; i++) {
            System.out.println("Lote " + (i + 1) + ": " + quantidades[i]);
        }
    }

    // Método sem parâmetros que calcula o total de itens em estoque
    public int calcularTotalEstoque() {
        int total = 0;
        for (int quantidade : quantidades) {
            total += quantidade;
        }
        return total;
    }

    // Método com parâmetro que verifica se existe algum lote com itens acima de um valor
    public boolean verificarDisponibilidade(int minimo) {
        for (int quantidade : quantidades) {
            if (quantidade > minimo) {
                return true;
            }
        }
        return false;
    }
}

