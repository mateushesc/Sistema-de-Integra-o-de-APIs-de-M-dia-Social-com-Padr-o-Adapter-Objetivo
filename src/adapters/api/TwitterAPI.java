package adapters.api;

// SIMULAÇÃO de uma API externa (Adaptee)
public class TwitterAPI {
    public void tweet(String texto) {
        System.out.println("[Twitter API] Tweet enviado: " + texto);
    }
    public int getRetweets(String tweetId) {
        return 150;
    }
}