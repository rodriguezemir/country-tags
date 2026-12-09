package site.zvolcan.countrytags.util;

import java.util.Locale;
import java.util.Optional;

/**
 * Maps two-letter country codes to private-use characters so a flag head can travel
 * through plain-text placeholders (PlaceholderAPI, LuckPerms prefixes, ...).
 *
 * <p>The character range is {@code U+E200..U+E4A3}, reserved for this plugin.</p>
 */
public final class FlagGlyph {

    public static final char BASE = '\uE200';
    private static final int ALPHABET = 26;

    private FlagGlyph() {
    }

    public static Optional<Character> encode(String countryCode) {
        if (countryCode == null || countryCode.length() != 2) {
            return Optional.empty();
        }
        String code = countryCode.toUpperCase(Locale.ROOT);
        int first = code.charAt(0) - 'A';
        int second = code.charAt(1) - 'A';
        if (first < 0 || first >= ALPHABET || second < 0 || second >= ALPHABET) {
            return Optional.empty();
        }
        return Optional.of((char) (BASE + ALPHABET * first + second));
    }

    public static Optional<String> decode(char glyph) {
        int offset = glyph - BASE;
        if (offset < 0 || offset >= ALPHABET * ALPHABET) {
            return Optional.empty();
        }
        return Optional.of("" + (char) ('A' + offset / ALPHABET) + (char) ('A' + offset % ALPHABET));
    }

    public static boolean isFlagGlyph(char glyph) {
        int offset = glyph - BASE;
        return offset >= 0 && offset < ALPHABET * ALPHABET;
    }

}
