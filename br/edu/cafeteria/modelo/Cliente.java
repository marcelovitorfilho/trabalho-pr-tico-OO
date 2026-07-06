package br.edu.cafeteria.modelo;

import br.edu.cafeteria.excecao.PontosInsuficientesException;

public abstract class Cliente {
    private String nome;
    private String cpf;
    private int saldoXP;
    private static final int TAXA_CONVERSAO_XP = 10;

    public Cliente(String nome, String cpf, int saldoXP) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do cliente não pode ser vazio.");
        }

        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("O CPF do cliente não pode ser vazio.");
        }

        if (saldoXP < 0) {
            throw new IllegalArgumentException("O saldo de XP não pode ser negativo.");
        }

        this.nome = nome;
        this.cpf = cpf;
        this.saldoXP = saldoXP;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public int getSaldoXP() {
        return saldoXP;
    }

    public abstract int calcularPontosXP(double valorCompra);

    public void adicionarXP(int pontos) {
        if (pontos < 0) {
            throw new IllegalArgumentException("A quantidade de pontos não pode ser negativa.");
        }

        this.saldoXP += pontos;
    }

    public void calcularEAdicionarXP(double valorCompra) {
        int pontos = calcularPontosXP(valorCompra);
        adicionarXP(pontos);
    }

    public void pagarComXp(double valorCompra) throws PontosInsuficientesException {
        throw new PontosInsuficientesException("Apenas clientes VIP podem pagar pedidos com XP.");
    }

    protected int calcularPontosNecessariosParaPagamento(double valorCompra) {
        if (valorCompra < 0) {
            throw new IllegalArgumentException("O valor da compra não pode ser negativo.");
        }

        return (int) Math.ceil(valorCompra * TAXA_CONVERSAO_XP);
    }

    protected void debitarXP(int pontos) throws PontosInsuficientesException {
        if (pontos < 0) {
            throw new IllegalArgumentException("A quantidade de pontos não pode ser negativa.");
        }

        if (saldoXP < pontos) {
            throw new PontosInsuficientesException("XP insuficiente para pagar o pedido.");
        }

        saldoXP -= pontos;
    }
}