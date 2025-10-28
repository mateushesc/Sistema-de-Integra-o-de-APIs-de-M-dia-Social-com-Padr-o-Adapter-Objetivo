import core.GerenciadorMidiaSocial;
import factory.PlataformaFactory;
import factory.TipoPlataforma;
import model.Publicacao;
import model.TipoMidia;

public class Main {

    public static void main(String[] args) {
        
        // 1. Inicia o gerenciador
        GerenciadorMidiaSocial gerenciador = new GerenciadorMidiaSocial();

        // 2. Adiciona as plataformas desejadas usando a Factory
        // O Gerenciador não sabe que está recebendo "Adapters",
        // ele só conhece a interface "PlataformaSocial".
        gerenciador.adicionarPlataforma(
            PlataformaFactory.criarPlataforma(TipoPlataforma.TWITTER)
        );
        gerenciador.adicionarPlataforma(
            PlataformaFactory.criarPlataforma(TipoPlataforma.INSTAGRAM)
        );
        // (Adicionar LinkedIn e TikTok aqui quando implementados)

        
        // 3. Cria publicações unificadas
        
        // Publicação A: Apenas texto
        Publicacao postTexto = new Publicacao(
            "Este é um post de exemplo para meu sistema unificado!", 
            null, 
            TipoMidia.TEXTO
        );

        // Publicação B: Com mídia (imagem)
        Publicacao postImagem = new Publicacao(
            "Olha que foto incrível que tirei hoje! #java #designpatterns",
            new byte[1024], // Simula 1KB de imagem
            TipoMidia.IMAGEM
        );


        // 4. Publica nos canais
        
        // O TwitterAdapter deve aceitar.
        // O InstagramAdapter deve REJEITAR (pois não tem mídia).
        gerenciador.publicarEmTodas(postTexto);

        // O TwitterAdapter deve aceitar (ele ignora a mídia).
        // O InstagramAdapter deve ACEITAR.
        gerenciador.publicarEmTodas(postImagem);

        
        // 5. Coleta estatísticas
        gerenciador.coletarEstatisticasDeTodas("post-id-123");
    }
}