package adapters;

import adapters.api.TikTokAPI;
import core.PlataformaSocial;
import model.Estatisticas;
import model.Publicacao;
import strategy.FormatacaoStrategy;
import strategy.TikTokFormatacaoStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// O Adapter
public class TikTokAdapter implements PlataformaSocial {

    private TikTokAPI tikTokAPI; // Adaptee
    private FormatacaoStrategy strategy;
    private Pattern hashtagPattern = Pattern.compile("#(\\w+)");

    public TikTokAdapter() {
        this.tikTokAPI = new TikTokAPI();
        this.strategy = new TikTokFormatacaoStrategy();
    }

    @Override
    public void publicar(Publicacao publicacao) {
        if (!strategy.validar(publicacao)) {
            System.out.println("Publicação [TikTok] pulada: Requer um vídeo.");
            return;
        }
        
        String descricao = strategy.formatarTexto(publicacao);
        
        // Lógica extra do Adapter: A API do TikTok pede hashtags separadas
        String[] hashtags = extrairHashtags(descricao);

        // "Traduz" a chamada
        this.tikTokAPI.uploadVideo(publicacao.getMidia(), descricao, hashtags);
    }

    /**
     * Método auxiliar privado para extrair hashtags do texto da descrição.
     */
    private String[] extrairHashtags(String texto) {
        List<String> tags = new ArrayList<>();
        Matcher matcher = hashtagPattern.matcher(texto);
        while (matcher.find()) {
            tags.add(matcher.group(1)); // Adiciona a palavra sem o '#'
        }
        return tags.toArray(new String[0]);
    }

    @Override
    public Estatisticas getEstatisticas(String publicacaoId) {
        // "Traduz" a resposta da API
        int views = this.tikTokAPI.getViews(publicacaoId);
        // TikTok foca em visualizações
        return new Estatisticas(0, 0, views); 
    }
}