package br.edu.cafeteria.modelo;

public class Comida extends Produto {
    private int tempoPreparoMinutos;
    private boolean vegano;
    private boolean semGluten;

    public Comida(String codigo, String nome, double precoBase, int quantidadeEstoque, int tempoPreparoMinutos, boolean vegano, boolean semGluten) {
        super(codigo, nome, precoBase, quantidadeEstoque);

        if (tempoPreparoMinutos < 0) {
            throw new IllegalArgumentException("O tempo de preparo não pode ser negativo.");
        }

        this.tempoPreparoMinutos = tempoPreparoMinutos;
        this.vegano = vegano;
        this.semGluten = semGluten;
    }

    public int getTempoPreparoMinutos(){
        return tempoPreparoMinutos;
    }

    public boolean isVegano(){
        return vegano;
    }
    public boolean isSemGluten(){
        return semGluten;
    }

}