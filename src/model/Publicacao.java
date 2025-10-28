package model;

// Nosso modelo de dados unificado para uma publicação
public class Publicacao {

    private String texto;
    private byte[] midia; // Simula um arquivo de imagem ou vídeo
    private TipoMidia tipo;

    public Publicacao(String texto, byte[] midia, TipoMidia tipo) {
        this.texto = texto;
        this.midia = midia;
        this.tipo = tipo;
    }

    // Getters
    public String getTexto() { return texto; }
    public byte[] getMidia() { return midia; }
    public TipoMidia getTipo() { return tipo; }
}