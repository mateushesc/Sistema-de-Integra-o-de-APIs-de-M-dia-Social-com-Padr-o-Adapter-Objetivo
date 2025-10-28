package adapters;

import adapters.api.InstagramAPI;
import core.PlataformaSocial;
import model.Estatisticas;
import model.Publicacao;
import strategy.FormatacaoStrategy;
import strategy.InstagramFormatacaoStrategy;

// O Adapter
public class InstagramAdapter implements PlataformaSocial {

    private InstagramAPI instagramAPI; // Adaptee
    private FormatacaoStrategy strategy;

    public InstagramAdapter() {
        this.instagramAPI = new InstagramAPI();
        this.strategy = new InstagramFormatacaoStrategy();
    }

    @Override
    public void publicar(Publicacao publicacao) {
        if (!strategy.validar(publicacao)) {
            System.out.println("Publicação [Instagram] pulada: Requer imagem ou vídeo.");
            return;
        }
        
        String legenda = strategy.formatarTexto(publicacao);
        // "Traduz" a chamada
        this.instagramAPI.postMedia(publicacao.getMidia(), legenda);
    }

    @Override
    public Estatisticas getEstatisticas(String publicacaoId) {
        int likes = this.instagramAPI.getLikes(publicacaoId);
        return new Estatisticas(likes, 0, 0); // Simplificado
    }
}