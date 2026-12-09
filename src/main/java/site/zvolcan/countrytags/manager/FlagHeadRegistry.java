package site.zvolcan.countrytags.manager;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.object.ObjectContents;
import net.kyori.adventure.text.object.PlayerHeadObjectContents;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Loads the country flag skins bundled in {@code flag-heads.properties}.
 *
 * <p>Each value is the hash at the end of {@code http://textures.minecraft.net/texture/<hash>}.
 * The hash is turned into the {@code textures} profile property of a player-head text object,
 * so the client can download the skin without any resource pack.</p>
 */
public class FlagHeadRegistry {

    private static final String RESOURCE = "flag-heads.properties";
    private static final String TEXTURES = "textures";
    private static final String TEXTURE_URL = "http://textures.minecraft.net/texture/";

    private final Map<String, String> hashes;
    private final Map<String, Component> heads = new ConcurrentHashMap<>();
    private final boolean hat;

    public FlagHeadRegistry(JavaPlugin plugin, boolean hat) {
        this.hat = hat;
        this.hashes = load(plugin);
    }

    private Map<String, String> load(JavaPlugin plugin) {
        try (InputStream in = plugin.getResource(RESOURCE)) {
            if (in == null) {
                plugin.getLogger().warning("Missing " + RESOURCE + " in the plugin jar.");
                return Map.of();
            }

            Properties properties = new Properties();
            properties.load(in);

            Map<String, String> result = new HashMap<>();
            for (String code : properties.stringPropertyNames()) {
                String hash = properties.getProperty(code, "").trim().toLowerCase(Locale.ROOT);
                if (isTextureHash(hash)) {
                    result.put(code.toUpperCase(Locale.ROOT), hash);
                } else {
                    plugin.getLogger().warning("Invalid texture hash for " + code + ": " + hash);
                }
            }
            return Map.copyOf(result);
        } catch (IOException exception) {
            plugin.getLogger().warning("Could not read " + RESOURCE + ": " + exception.getMessage());
            return Map.of();
        }
    }

    private static boolean isTextureHash(String hash) {
        // Mojang texture IDs are usually 64 hex characters, but some older ones are shorter.
        return hash.matches("[0-9a-f]{32,64}");
    }

    public boolean hasHead(String countryCode) {
        return getHash(countryCode).isPresent();
    }

    public Optional<String> getHash(String countryCode) {
        if (countryCode == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(hashes.get(countryCode.toUpperCase(Locale.ROOT)));
    }

    public Optional<Component> getHead(String countryCode) {
        return getHash(countryCode).map(hash -> heads.computeIfAbsent(hash, this::buildHead));
    }

    private Component buildHead(String hash) {
        String json = "{\"textures\":{\"SKIN\":{\"url\":\"" + TEXTURE_URL + hash + "\"}}}";
        String value = Base64.getEncoder().encodeToString(json.getBytes(StandardCharsets.UTF_8));

        return Component.object(ObjectContents.playerHead()
                .profileProperty(PlayerHeadObjectContents.property(TEXTURES, value))
                .hat(hat)
                .build());
    }

}
