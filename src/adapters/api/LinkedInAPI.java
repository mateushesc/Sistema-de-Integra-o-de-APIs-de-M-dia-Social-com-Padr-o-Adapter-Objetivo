package adapters.api;

// SIMULAÇÃO de uma API externa (Adaptee)
public class LinkedInAPI {
    public void shareArticle(String titulo, String url) {
        System.out.println("[LinkedIn API] Artigo compartilhado: " + titulo + " (" + url + ")");
    }
    public void postText(String textoCorporativo) {
         System.out.println("[LinkedIn API] Post de texto: " + textoCorporativo);
    }
    public int getEngajamento(String postId) {
        return 80;
    }
}