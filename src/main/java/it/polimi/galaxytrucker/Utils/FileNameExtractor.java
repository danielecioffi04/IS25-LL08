package it.polimi.galaxytrucker.Utils;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public class FileNameExtractor {
    public static String parseFileName(String url){
        // Estrai solo il nome del file
        String path = url.substring(url.lastIndexOf('/') + 1);  // GT-new_tiles_16_for%20web.jpg

        // Decodifica i %20 in spazi
        String decoded = URLDecoder.decode(path, StandardCharsets.UTF_8);  // GT-new_tiles_16_for web.jpg

        // Rimuovi l'estensione
        String fileNameWithoutExt = decoded.replaceFirst("[.][^.]+$", ""); // GT-new_tiles_16_for web

        return fileNameWithoutExt;
    }
}
