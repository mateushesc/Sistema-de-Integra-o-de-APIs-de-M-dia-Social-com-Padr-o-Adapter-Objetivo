package strategy;

import model.Publicacao;
import model.TipoMidia;

// Estratégia concreta para o TikTok
public class TikTokFormatacaoStrategy implements FormatacaoStrategy {

    // Limite de caracteres para a descrição
    private static final int MAX_CHARS = 2200; 

    @Override
    public boolean validar(Publicacao publicacao) {
        // TikTok EXIGE um vídeo
        return publicacao.getMidia() != null && 
               publicacao.getTipo() == TipoMidia.VIDEO;
    }

    @Override
    public String formatarTexto(Publicacao publicacao) {
        // A descrição do vídeo
        String texto = publicacao.getTexto();
        if (texto.length() > MAX_CHARS) {
            return texto.substring(0, MAX_CHARS);
        }
        return texto;
    }
}