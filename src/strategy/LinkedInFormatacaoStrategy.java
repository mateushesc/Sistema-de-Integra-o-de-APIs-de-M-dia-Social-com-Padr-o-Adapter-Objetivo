package strategy;

import model.Publicacao;

// Estratégia concreta para o LinkedIn
public class LinkedInFormatacaoStrategy implements FormatacaoStrategy {

    // LinkedIn permite posts bem longos
    private static final int MAX_CHARS = 3000; 

    @Override
    public boolean validar(Publicacao publicacao) {
        // LinkedIn pode postar apenas texto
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
        