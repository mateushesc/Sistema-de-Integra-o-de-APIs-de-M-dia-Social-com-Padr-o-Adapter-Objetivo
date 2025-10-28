package core;

import model.Estatisticas;
import model.Publicacao;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe Cliente (Client) do padrão Adapter.
 * Ela utiliza a interface unificada (PlataformaSocial)
 * sem conhecer os detalhes de implementação de cada API.
 */
public class GerenciadorMidiaSocial {

    private List<PlataformaSocial> plataformasAtivas = new ArrayList<>();

    public void adicionarPlataforma(PlataformaSocial plataforma) {
        this.plataformasAtivas.add(plataforma);
        System.out.println("Plataforma " + plataforma.getClass().getSimpleName() + " adicionada.");
    }

    public void publicarEmTodas(Publicacao publicacao) {
        System.out.println("----------------------------------------------");
        System.out.println("Iniciando publicação unificada para: '" + publicacao.getTexto().substring(0, Math.min(20, publicacao.getTexto().length())) + "...'");
        
        for (PlataformaSocial plataforma : plataformasAtivas) {
            try {
                // O Gerenciador apenas chama o método unificado "publicar"
                plataforma.publicar(publicacao);
            } catch (Exception e) {
                System.err.println("Falha ao publicar em " + plataforma.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
        System.out.println("...Publicação em todas as plataformas concluída.");
        System.out.println("----------------------------------------------");
    }

    public void coletarEstatisticasDeTodas(String idGenerico) {
        // Simples demonstração. Na realidade, os IDs seriam mapeados.
        System.out.println("\nColetando estatísticas...");
        for (PlataformaSocial plataforma : plataformasAtivas) {
            Estatisticas stats = plataforma.getEstatisticas(idGenerico);
            System.out.println(" > " + plataforma.getClass().getSimpleName() + ": " + stats);
        }
    }
}