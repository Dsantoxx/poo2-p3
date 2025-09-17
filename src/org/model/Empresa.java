package org.model;

public class Empresa {
    // Atributos privados
    private String nome;
    private String[] funcionarios;

    // Construtor sem parâmetros
    public Empresa() {
        this.nome = "Empresa Desconhecida";
        this.funcionarios = new String[8];
    }

    // Construtor com parâmetros
    public Empresa(String nome, String[] funcionarios) {
        this.nome = nome;
        this.funcionarios = funcionarios;
    }

    // Método para imprimir informações da empresa
    public void imprimirFuncionarios() {
        System.out.println("Empresa: " + nome);
        System.out.println("Funcionários:");
        for (String funcionario : funcionarios) {
            if (funcionario != null) {
                System.out.println("- " + funcionario);
            }
        }
    }

    // Método sem parâmetros que conta quantos funcionários existem
    public int contarFuncionarios() {
        int contador = 0;
        for (String funcionario : funcionarios) {
            if (funcionario != null) {
                contador++;
            }
        }
        return contador;
    }

    // Método com parâmetro que verifica se um funcionário está cadastrado
    public boolean verificarFuncionario(String nomeFuncionario) {
        for (String funcionario : funcionarios) {
            if (nomeFuncionario.equals(funcionario)) {
                return true;
            }
        }
        return false;
    }
}
