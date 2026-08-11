package site.zvolcan.countrytags.manager;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.kyori.adventure.key.Key;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import site.zvolcan.countrytags.data.PlayerData;

public class PlaceholdersManager extends PlaceholderExpansion {

    private final JavaPlugin plugin;
    private final PlayerManager playerManager;
    private final ConfigManager configManager;

    public PlaceholdersManager(JavaPlugin plugin, PlayerManager playerManager, ConfigManager configManager) {
        this.plugin = plugin;
        this.playerManager = playerManager;
        this.configManager = configManager;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "countrytags";
    }

    @Override
    public @NotNull String getAuthor() {
        return String.join(", ", plugin.getPluginMeta().getAuthors());
    }

    @Override
    public @NotNull String getVersion() {
        return plugin.getPluginMeta().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public @Nullable String onRequest(OfflinePlayer player, @NotNull String params) {
        if (player == null || !canShowTag(player)) {
            return "";
        }

        PlayerData playerData = playerManager.getPlayer(player.getUniqueId()).orElse(null);

        return switch (params.toLowerCase()) {
            case "tag" -> resolveTag(playerData);
            case "head" -> resolveHead(player, playerData);
            default -> null;
        };
    }

    private boolean canShowTag(OfflinePlayer player) {
        if (!configManager.isPermissionEnabled()) {
            return true;
        }
        Player online = player.getPlayer();
        return online != null && online.hasPermission(configManager.getPermissionNode());
    }

    private String resolveTag(PlayerData playerData) {
        if (playerData == null) {
            return "";
        }
        if (playerData.hasTag()) {
            return playerData.getTag();
        }
        if (playerData.hasCountry()) {
            return playerData.getCountry().getTag();
        }
        return "";
    }

    private String resolveHead(OfflinePlayer player, PlayerData playerData) {
        String argument = resolveHeadArgument(player, playerData);
        if (configManager.isHeadHatEnabled()) {
            return "<head:" + argument + ">";
        }
        return "<head:" + argument + ":false>";
    }

    private String resolveHeadArgument(OfflinePlayer player, PlayerData playerData) {
        if (playerData != null && playerData.hasCountry()) {
            String skin = playerData.getCountry().getSkinUrl();
            if (isTexturePath(skin)) {
                return skin;
            }
        }
        return player.getUniqueId().toString();
    }

    // The head tag's texture argument is a namespaced key resolved against the resource pack's
    // textures folder (e.g. "entity/player/wide/steve"), not an arbitrary URL. Country skin
    // values that are full texture URLs (e.g. "http://textures.minecraft.net/...") cannot be
    // rendered this way, so they are rejected here and the player's own head is used instead.
    private boolean isTexturePath(String skin) {
        return !skin.isEmpty() && !skin.contains("://") && Key.parseable(skin);
    }

}
