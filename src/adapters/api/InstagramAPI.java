package adapters.api;

// SIMULAÇÃO de uma API externa (Adaptee)
public class InstagramAPI {
    public void postMedia(byte[] midia, String legenda) {
        System.out.println("[Instagram API] Post de mídia (" + midia.length + " bytes) com legenda: " + legenda);
    }
    public int getLikes(String postId) {
        return 1200;
    }
}