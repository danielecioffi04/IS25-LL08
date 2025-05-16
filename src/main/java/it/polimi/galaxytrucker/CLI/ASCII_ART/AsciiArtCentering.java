package it.polimi.galaxytrucker.CLI.ASCII_ART;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class AsciiArtCentering {
    public void drawAscii(String ASCII_ART) {
        int[] terminalSize = getTerminalSize(); // [righe, colonne]
        int terminalRows = terminalSize[0];
        int terminalCols = terminalSize[1];

        if (terminalRows == -1 || terminalCols == -1) {
            System.err.println("Impossibile ottenere le dimensioni del terminale. Stampo l'arte senza centratura.");
            System.out.println(ASCII_ART);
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

        // Opzionale: Pulisci il terminale (non sempre desiderato, ma comune per l'arte)
        // System.out.print("\033[H\033[2J");
        // System.out.flush();
        try {
            new ProcessBuilder("clear").inheritIO().start().waitFor();
        } catch (IOException | InterruptedException e) {
            // Ignora l'errore, la pulizia è opzionale
        }


        // Stampa il padding verticale superiore
        for (int i = 0; i < verticalPadding; i++) {
            System.out.println();
        }

        // Stampa l'arte riga per riga con il padding orizzontale
        String horizontalPaddingString = " ".repeat(horizontalPadding); // Usa repeat() da Java 11
        // Alternativa per versioni precedenti:
        // StringBuilder sb = new StringBuilder();
        // for(int i=0; i<horizontalPadding; i++) sb.append(" ");
        // String horizontalPaddingString = sb.toString();


        for (String line : artLines) {
            System.out.print(horizontalPaddingString);
            System.out.println(line);
        }

        // Stampa il padding verticale inferiore
        for (int i = 0; i < remainingVerticalPadding; i++) {
            System.out.println();
        }

        // Opzionale: Posiziona il cursore alla fine dell'output
        // Questo evita che il prompt si sovrapponga all'arte se l'arte riempie quasi tutto lo schermo
        // System.out.print("\033[" + (terminalRows) + ";0H");
        // System.out.flush();
    }

    /**
     * Ottiene le dimensioni del terminale eseguendo il comando 'stty size'.
     * Funziona su sistemi Unix-like.
     * Restituisce un array {righe, colonne} o {-1, -1} in caso di errore.
     */
    private static int[] getTerminalSize() {
        try {
            // Esegui il comando stty size
            Process process = new ProcessBuilder("bash", "-c", "stty size < /dev/tty").start();
            // < /dev/tty reindirizza l'input standard a /dev/tty per garantire che stty
            // interroghi il terminale corrente anche se l'input è reindirizzato (es. tramite pipe)
            // Potrebbe funzionare anche solo "stty size" in molti casi.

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
            // e.printStackTrace(); // Utile per debug
        }
        // Fallimento nell'ottenere le dimensioni
        return new int[]{-1, -1};
    }

    /**
     * Divide la stringa dell'arte in righe.
     */
    private static List<String> getArtLines(String art) {
        List<String> lines = new ArrayList<>();
        if (art != null && !art.isEmpty()) {
            // Usa split con un pattern che gestisce sia \r\n che \n
            String[] splitLines = art.split("\\r?\\n");
            for (String line : splitLines) {
                // Aggiunge le righe, potrebbe essere necessario rimuovere spazi finali se non voluti
                // lines.add(line.stripTrailing()); // stripTrailing() da Java 11
                lines.add(line);
            }
        }
        return lines;
    }

    /**
     * Calcola la larghezza massima dell'arte (lunghezza della riga più lunga).
     */
    private static int getMaxArtWidth(List<String> artLines) {
        int maxWidth = 0;
        for (String line : artLines) {
            maxWidth = Math.max(maxWidth, line.length());
        }
        return maxWidth;
    }
}
