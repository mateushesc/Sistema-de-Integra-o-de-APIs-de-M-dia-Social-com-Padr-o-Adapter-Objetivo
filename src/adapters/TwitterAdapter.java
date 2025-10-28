package adapters;

import adapters.api.TwitterAPI;
import core.PlataformaSocial;
import model.Estatisticas;
import model.Publicacao;
import strategy.FormatacaoStrategy;
import strategy.TwitterFormatacaoStrategy;

// O Adapter
public class TwitterAdapter implements PlataformaSocial {

    private TwitterAPI twitterAPI; // A API externa (Adaptee)
    private FormatacaoStrategy strategy; // A Strategy de formatação

    public TwitterAdapter() {
        this.twitterAPI = new TwitterAPI();
        this.strategy = new TwitterFormatacaoStrategy();
    }

    @Override
    public void publicar(Publicacao publicacao) {
        // Usa a Strategy para validar
        if (!strategy.validar(publicacao)) {
            System.out.println("Publicação [Twitter] pulada: Inválida para esta plataforma.");
            return;
        }
        
        // Usa a Strategy para formatar e o Adapter para "traduzir" a chamada
        String textoFormatado = strategy.formatarTexto(publicacao);
        this.twitterAPI.tweet(textoFormatado); // Chama o método do Adaptee
    }

    @Override
    public Estatisticas getEstatisticas(String publicacaoId) {
        // "Traduz" a resposta da API para o nosso modelo unificado
        int retweets = this.twitterAPI.getRetweets(publicacaoId);
        return new Estatisticas(0, retweets, 0); // Simplificado
    }
}