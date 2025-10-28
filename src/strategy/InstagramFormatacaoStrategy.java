package strategy;

import model.Publicacao;
import model.TipoMidia;

// Estratégia concreta para o Instagram
public class InstagramFormatacaoStrategy implements FormatacaoStrategy {
    
    private static final int MAX_CHARS = 2200;

    @Override
    public boolean validar(Publicacao publicacao) {
        // Instagram REQUER mídia
        return publicacao.getMidia() != null && 
               (publicacao.getTipo() == TipoMidia.IMAGEM || publicacao.getTipo() == TipoMidia.VIDEO);
    }

    @Override
    public String formatarTexto(Publicacao publicacao) {
        String texto = publicacao.getTexto();
        if (texto.length() > MAX_CHARS) {
            return texto.substring(0, MAX_CHARS);
        }
        return texto;
    }
}