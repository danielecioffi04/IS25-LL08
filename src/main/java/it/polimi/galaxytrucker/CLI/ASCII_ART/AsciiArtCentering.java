package it.polimi.galaxytrucker.CLI.ASCII_ART;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class AsciiArtCentering {

    public void drawAscii(String ASCII_ART) {
        drawAscii(ASCII_ART, AnsiColors.RESET);
    }

    public void drawAscii(String ASCII_ART, String colorCode) {
        final String os = System.getProperty("os.name");

        if (os.contains("Windows")) {
            List<String> artLines = getArtLines(ASCII_ART);
            System.out.print(colorCode);
            for (String line : artLines) {
                System.out.println(line);
            }
            System.out.print(AnsiColors.RESET);
            return;
        }

        // --- Logica per Linux/macOS (centratura e pulizia) ---

        int[] terminalSize = getTerminalSize();
        int terminalRows = terminalSize[0];
        int terminalCols = terminalSize[1];

        if (terminalRows == -1 || terminalCols == -1) {
            // Se non riusciamo a ottenere le dimensioni del terminale (es. non è un tty, errore),
            // stampiamo l'arte ASCII con il colore senza centrarla, come fallback.
            List<String> artLines = getArtLines(ASCII_ART);
            System.out.print(colorCode);
            for (String line : artLines) {
                System.out.println(line);
            }
            System.out.print(AnsiColors.RESET);
            return;
        }

        List<String> artLines = getArtLines(ASCII_ART);
        int artHeight = artLines.size();
        int artWidth = getMaxArtWidth(artLines);

        // Calcola il padding
        int verticalPadding = Math.max(0, (terminalRows - artHeight) / 2);
        int horizontalPadding = Math.max(0, (terminalCols - artWidth) / 2);

        // Calcola il padding verticale rimanente per le altezze dispari
        int remainingVerticalPadding = Math.max(0, terminalRows - artHeight - verticalPadding);


        // --- Stampa l'arte centrata ---

        System.out.print(AnsiColors.ANSI_ESC + "H" + AnsiColors.ANSI_ESC + "2J"); // Move cursor home, clear screen
        System.out.flush();


        // Stampa il padding verticale superiore
        for (int i = 0; i < verticalPadding; i++) {
            System.out.println();
        }

        // Stampa l'arte riga per riga con il padding orizzontale
        String horizontalPaddingString = " ".repeat(horizontalPadding);

        for (String line : artLines) {
            System.out.print(colorCode); // Applica il colore all'inizio della riga
            System.out.print(horizontalPaddingString);
            System.out.print(line);
            System.out.println(AnsiColors.RESET); // Resetta il colore alla fine di ogni riga
        }

        // Stampa il padding verticale inferiore
        for (int i = 0; i < remainingVerticalPadding; i++) {
            System.out.println();
        }
    }

    private static int[] getTerminalSize() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                // Su Windows, il comando 'stty size' non esiste.
                // Restituiamo un valore che indica l'impossibilità di ottenere le dimensioni.
                return new int[]{-1, -1};
            }

            // Esegui il comando stty size solo su sistemi Unix/Linux
            Process process = new ProcessBuilder("bash", "-c", "stty size < /dev/tty").start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line = reader.readLine();

            process.waitFor(); // Attendere il termine del processo

            if (process.exitValue() == 0 && line != null && !line.trim().isEmpty()) {
                // Parsa l'output (formato atteso: "righe colonne")
                String[] parts = line.trim().split("\\s+");
                if (parts.length == 2) {
                    int rows = Integer.parseInt(parts[0]);
                    int cols = Integer.parseInt(parts[1]);
                    return new int[]{rows, cols};
                }
            }
        } catch (IOException | InterruptedException | NumberFormatException e) {
            // Errore nell'esecuzione del comando o nel parsing
            // e.printStackTrace(); // Utile per debug durante lo sviluppo
        }
        // Fallimento nell'ottenere le dimensioni
        return new int[]{-1, -1};
    }

    private static List<String> getArtLines(String art) {
        List<String> lines = new ArrayList<>();
        if (art != null && !art.isEmpty()) {
            // Usa split con un pattern che gestisce sia \r\n (Windows) che \n (Unix/Linux)
            String[] splitLines = art.split("\\r?\\n");
            for (String line : splitLines) {
                lines.add(line);
            }
        }
        return lines;
    }

    private static int getMaxArtWidth(List<String> artLines) {
        int maxWidth = 0;
        for (String line : artLines) {
            maxWidth = Math.max(maxWidth, line.length());
        }
        return maxWidth;
    }
}