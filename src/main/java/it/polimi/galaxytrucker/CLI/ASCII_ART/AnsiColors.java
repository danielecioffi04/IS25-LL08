package it.polimi.galaxytrucker.CLI.ASCII_ART;

public class AnsiColors {
    // Codice di escape ANSI di base
    public static final String ANSI_ESC = "\u001b[";

    // Reset di tutti gli attributi
    public static final String RESET = ANSI_ESC + "0m";

    // Colori del testo (foreground)
    public static final String BLACK = ANSI_ESC + "30m";
    public static final String RED = ANSI_ESC + "31m";
    public static final String GREEN = ANSI_ESC + "32m";
    public static final String YELLOW = ANSI_ESC + "33m";
    public static final String BLUE = ANSI_ESC + "34m";
    public static final String MAGENTA = ANSI_ESC + "35m";
    public static final String CYAN = ANSI_ESC + "36m";
    public static final String WHITE = ANSI_ESC + "37m";

    // Colori brillanti del testo (foreground) - non tutti i terminali li supportano
    public static final String BRIGHT_BLACK = ANSI_ESC + "90m";
    public static final String BRIGHT_RED = ANSI_ESC + "91m";
    public static final String BRIGHT_GREEN = ANSI_ESC + "92m";
    public static final String BRIGHT_YELLOW = ANSI_ESC + "93m";
    public static final String BRIGHT_BLUE = ANSI_ESC + "94m";
    public static final String BRIGHT_MAGENTA = ANSI_ESC + "95m";
    public static final String BRIGHT_CYAN = ANSI_ESC + "96m";
    public static final String BRIGHT_WHITE = ANSI_ESC + "97m";

    // Colori dello sfondo (background)
    public static final String BLACK_BACKGROUND = ANSI_ESC + "40m";
    public static final String RED_BACKGROUND = ANSI_ESC + "41m";
    public static final String GREEN_BACKGROUND = ANSI_ESC + "42m";
    public static final String YELLOW_BACKGROUND = ANSI_ESC + "43m";
    public static final String BLUE_BACKGROUND = ANSI_ESC + "44m";
    public static final String MAGENTA_BACKGROUND = ANSI_ESC + "45m";
    public static final String CYAN_BACKGROUND = ANSI_ESC + "46m";
    public static final String WHITE_BACKGROUND = ANSI_ESC + "47m";

    // Stili
    public static final String BOLD = ANSI_ESC + "1m";
    public static final String UNDERLINE = ANSI_ESC + "4m";
    public static final String BLINK = ANSI_ESC + "5m"; // Raramente supportato o desiderato
    public static final String INVERT = ANSI_ESC + "7m"; // Inverte foreground e background

    /**
     * Applica un colore e resetta alla fine della stringa.
     * Utile se vuoi colorare solo una parte del testo.
     */
    public static String colorize(String text, String colorCode) {
        return colorCode + text + RESET;
    }

    /**
     * Combina più codici ANSI. Es: AnsiColors.combine(AnsiColors.BOLD, AnsiColors.RED)
     */
    public static String combine(String... codes) {
        StringBuilder sb = new StringBuilder();
        for (String code : codes) {
            // Rimuovi l'ESC iniziale e la 'm' finale, poi aggiungi il parametro
            if (code.startsWith(ANSI_ESC) && code.endsWith("m")) {
                sb.append(code.substring(ANSI_ESC.length(), code.length() - 1)).append(";");
            } else {
                // Gestisci casi in cui un codice non è un formato standard (es. RESET)
                sb.append(code);
            }
        }
        // Rimuovi l'ultimo ; e aggiungi ESC[ e m
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ';') {
            sb.setLength(sb.length() - 1);
        }
        return ANSI_ESC + sb.toString() + "m";
    }
}
