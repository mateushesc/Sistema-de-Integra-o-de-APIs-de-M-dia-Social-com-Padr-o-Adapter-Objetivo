package adapters;

import adapters.api.LinkedInAPI;
import core.PlataformaSocial;
import model.Estatisticas;
import model.Publicacao;
import strategy.FormatacaoStrategy;
import strategy.LinkedInFormatacaoStrategy;

// O Adapter
public class LinkedInAdapter implements PlataformaSocial {

    private LinkedInAPI linkedInAPI; // A API externa (Adaptee)
    private FormatacaoStrategy strategy;

    public LinkedInAdapter() {
        this.linkedInAPI = new LinkedInAPI();
        this.strategy = new LinkedInFormatacaoStrategy();
    }

    @Override
    public void publicar(Publicacao publicacao) {
        if (!strategy.validar(publicacao)) {
            System.out.println("Publicação [LinkedIn] pulada: Inválida (ex: texto vazio).");
            return;
        }

        // "Traduz" a chamada: nossa Publicacao vira um postText
        String textoCorporativo = strategy.formatarTexto(publicacao);
        this.linkedInAPI.postText(textoCorporativo);
    }

    @Override
    public Estatisticas getEstatisticas(String publicacaoId) {
        // "Traduz" a resposta da API para o nosso modelo unificado
        int engajamento = this.linkedInAPI.getEngajamento(publicacaoId);
        
        // Simulação: consideramos "engajamento" como curtidas + compartilhamentos
        int curtidasSimuladas = (int)(engajamento * 0.7);
        int compartilhamentosSimulados = (int)(engajamento * 0.3);
        
        return new Estatisticas(curtidasSimuladas, compartilhamentosSimulados, 0);
    }
}