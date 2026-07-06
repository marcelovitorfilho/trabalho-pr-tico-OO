package br.edu.cafeteria.modelo;

import br.edu.cafeteria.excecao.PontosInsuficientesException;

public abstract class Cliente {
    private String nome;
    private String cpf;
    private int saldoXP;
    private static final int TAXA_CONVERSAO_XP = 10;
    
    public Cliente(String nome, String cpf, int saldoXP) {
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
        this.saldoXP += pontos;
    }

    public void calcularEAdicionarXP(double valorCompra) {
        int pontos = calcularPontosXP(valorCompra);
        adicionarXP(pontos);
    }

    public void pagarComXp(double valorCompra) throws PontosInsuficientesException {
        int pontosNecessarios = (int) Math.ceil(valorCompra * TAXA_CONVERSAO_XP);

        if (saldoXP < pontosNecessarios) {
            throw new PontosInsuficientesException("XP insuficiente para pagar o pedido.");
        }

        saldoXP -= pontosNecessarios;
    }
}