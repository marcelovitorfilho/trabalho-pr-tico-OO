package br.edu.cafeteria.modelo;

import br.edu.cafeteria.excecao.EstoqueInsuficienteException;

public class Produto {
    private String codigo;
    private String nome;
    private double precoBase;
    private int quantidadeEstoque;

    public Produto(String codigo, String nome, double precoBase, int quantidadeEstoque) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("O código do produto não pode ser vazio.");
        }

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto não pode ser vazio.");
        }

        if (precoBase < 0) {
            throw new IllegalArgumentException("O preço do produto não pode ser negativo.");
        }

        if (quantidadeEstoque < 0) {
            throw new IllegalArgumentException("A quantidade em estoque não pode ser negativa.");
        }

        this.codigo = codigo;
        this.nome = nome;
        this.precoBase = precoBase;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public void baixarEstoque(int quantidade) throws EstoqueInsuficienteException{
        if (this.quantidadeEstoque < quantidade){
            throw new EstoqueInsuficienteException("Estoque se encontra insuficiente para: " + nome);
        }

        this.quantidadeEstoque -= quantidade;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
    if (quantidadeEstoque < 0) {
        throw new IllegalArgumentException("A quantidade em estoque não pode ser negativa.");
    }

    this.quantidadeEstoque = quantidadeEstoque;
}
}