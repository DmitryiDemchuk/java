package texteditor;

import java.util.Locale;
import java.util.Properties;

class SpellChecker {
    // решил сделать так а не использовать посторонние api
    private final Properties corrections;

    SpellChecker(Properties corrections) {
        this.corrections = corrections;
    }

    String correctionFor(String word) {
        String lower = word.toLowerCase(Locale.ROOT);
        String correction = corrections.getProperty(lower, "").strip();
        if (correction.isEmpty() || correction.equals(lower)) {
            return null;
        }
        if (word.equals(lower)) {
            return correction;
        }
        if (word.equals(lower.toUpperCase(Locale.ROOT))) {
            return correction.toUpperCase(Locale.ROOT);
        }
        String capitalized = lower.substring(0, 1).toUpperCase(Locale.ROOT) + lower.substring(1);
        if (word.equals(capitalized)) {
            return correction.substring(0, 1).toUpperCase(Locale.ROOT) + correction.substring(1);
        }
        return null;
    }
}
