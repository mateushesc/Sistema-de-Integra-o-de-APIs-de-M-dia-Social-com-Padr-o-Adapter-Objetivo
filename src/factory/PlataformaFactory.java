package factory;

import adapters.InstagramAdapter;
import adapters.TwitterAdapter;
// Importar outros adapters...
import core.PlataformaSocial;

// Padrão Factory Method (simplificado)
public class PlataformaFactory {

    public static PlataformaSocial criarPlataforma(TipoPlataforma tipo) {
        switch (tipo) {
            case TWITTER:
                return new TwitterAdapter();
            case INSTAGRAM:
                return new InstagramAdapter();
            // case LINKEDIN:
            //    return new LinkedInAdapter();
            // case TIKTOK:
            //    return new TikTokAdapter();
            default:
                throw new IllegalArgumentException("Tipo de plataforma não suportado: " + tipo);
        }
    }
}