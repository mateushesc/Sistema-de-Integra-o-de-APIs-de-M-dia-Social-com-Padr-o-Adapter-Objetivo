package strategy;

import model.Publicacao;

// Estratégia concreta para o Twitter
public class TwitterFormatacaoStrategy implements FormatacaoStrategy {
    
    private static final int MAX_CHARS = 280;

    @Override
    public boolean validar(Publicacao publicacao) {
        // Twitter aceita posts sem mídia
        return publicacao.getTexto() != null && !publicacao.getTexto().isEmpty();
    }

    @Override
    public String formatarTexto(Publicacao publicacao) {
        String texto = publicacao.getTexto();
        if (texto.length() > MAX_CHARS) {
            return texto.substring(0, MAX_CHARS - 3) + "...";
        }
        return texto;
    }
}