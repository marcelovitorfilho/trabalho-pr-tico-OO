package br.edu.cafeteria.modelo;

import br.edu.cafeteria.excecao.PontosInsuficientesException;

public class ClienteVip extends Cliente {

    public ClienteVip(String nome, String cpf, int saldoXP) {
        super(nome, cpf, saldoXP);
    }

    @Override
    public int calcularPontosXP(double valorCompra) { // polimorfismo por sobrescrita
        return (int) (valorCompra * 2); // Clientes VIP ganham o dobro de pontos XP
    }

    @Override
    public void pagarComXp(double valorCompra) throws PontosInsuficientesException {
        int pontosNecessarios = calcularPontosNecessariosParaPagamento(valorCompra);
        debitarXP(pontosNecessarios);
    }
}