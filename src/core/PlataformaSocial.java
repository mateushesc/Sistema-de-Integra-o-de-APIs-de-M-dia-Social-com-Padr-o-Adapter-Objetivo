package core;

import model.Estatisticas;
import model.Publicacao;

/**
 * Interface Alvo (Target) do padrão Adapter.
 * Define a interface unificada que o Gerenciador usará
 * para interagir com todas as redes sociais.
 */
public interface PlataformaSocial {

    void publicar(Publicacao publicacao);

    Estatisticas getEstatisticas(String publicacaoId);
}