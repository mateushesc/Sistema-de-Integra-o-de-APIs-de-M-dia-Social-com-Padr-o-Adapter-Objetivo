package model;

// Modelo unificado para estatísticas
public class Estatisticas {

    private int curtidas;
    private int compartilhamentos;
    private int visualizacoes;

    public Estatisticas(int curtidas, int compartilhamentos, int visualizacoes) {
        this.curtidas = curtidas;
        this.compartilhamentos = compartilhamentos;
        this.visualizacoes = visualizacoes;
    }

    @Override
    public String toString() {
        return "Estatisticas [curtidas=" + curtidas + ", compartilhamentos=" + compartilhamentos + ", visualizacoes=" + visualizacoes + "]";
    }
}