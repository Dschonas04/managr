// Autor: Dschonas04 (https://github.com/Dschonas04)

package io.github.dschonas04.managr;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;

import org.slf4j.Logger;

/** Reads the {@code key = value} files in {@code config/}; {@code #} starts a comment. */
public final class Eigenschaften {
    private Eigenschaften() {}

    /** Hands every setting to {@code je}, the key in lower case. */
    public static void lies(Path pfad, Logger log, BiConsumer<String, String> je) {
        try {
            for (String zeile : Files.readAllLines(pfad)) {
                int raute = zeile.indexOf('#');
                if (raute >= 0) {
                    zeile = zeile.substring(0, raute);
                }
                int gleich = zeile.indexOf('=');
                if (gleich >= 0) {
                    je.accept(zeile.substring(0, gleich).trim().toLowerCase(Locale.ROOT),
                            zeile.substring(gleich + 1).trim());
                }
            }
        } catch (IOException fehler) {
            log.error("could not read {}, using defaults: {}", pfad, fehler.getMessage());
        }
    }

    public static boolean ja(String wert) {
        return List.of("true", "yes", "1", "on").contains(wert.toLowerCase(Locale.ROOT));
    }
}
