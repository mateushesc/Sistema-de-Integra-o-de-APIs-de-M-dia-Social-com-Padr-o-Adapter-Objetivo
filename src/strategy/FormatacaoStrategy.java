package strategy;

import model.Publicacao;

// Interface do padrão Strategy
public interface FormatacaoStrategy {
    
    /** Valida se a publicação é adequada para a plataforma */
    boolean validar(Publicacao publicacao);
    
    /** Formata o texto de acordo com as regras da plataforma */
    String formatarTexto(Publicacao publicacao);
}