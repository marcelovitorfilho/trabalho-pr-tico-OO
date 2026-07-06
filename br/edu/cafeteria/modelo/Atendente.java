package br.edu.cafeteria.modelo;

public class Atendente {
    private String nome;
    private int registroFuncionario;

    public Atendente(String nome, int registroFuncionario) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do atendente não pode ser vazio.");
        }

        if (registroFuncionario <= 0) {
            throw new IllegalArgumentException("O registro do funcionário deve ser positivo.");
        }

        this.nome = nome;
        this.registroFuncionario = registroFuncionario;
    }

    public String getNome() {
        return nome;
    }

    public int getRegistroFuncionario() {
        return registroFuncionario;
    }
}