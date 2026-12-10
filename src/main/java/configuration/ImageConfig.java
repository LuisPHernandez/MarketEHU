package configuration;

import java.nio.file.Paths;

/** Carpeta donde se guardan las fotos de las ofertas. */
public final class ImageConfig {

    private ImageConfig() {
    }

    public static String getImagesPath() {
        return Paths.get(System.getProperty("user.home"), "MarketDB", "images").toString();
    }
}
