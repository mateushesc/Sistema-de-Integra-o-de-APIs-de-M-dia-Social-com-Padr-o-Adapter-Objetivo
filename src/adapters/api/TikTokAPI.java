package adapters.api;

// SIMULAÇÃO de uma API externa (Adaptee)
public class TikTokAPI {
    public void uploadVideo(byte[] video, String descricao, String[] hashtags) {
        System.out.println("[TikTok API] Upload de vídeo (" + video.length + " bytes). Desc: " + descricao);
    }
    public int getViews(String videoId) {
        return 50000;
    }
}