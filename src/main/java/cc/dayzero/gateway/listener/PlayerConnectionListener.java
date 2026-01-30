package cc.dayzero.gateway.listener;

import cc.dayzero.gateway.Gateway;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public final class PlayerConnectionListener implements Listener {

    private final Gateway plugin;
    private final MiniMessage miniMessage = MiniMessage.miniMessage();

    public PlayerConnectionListener(Gateway plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerJoin(PlayerJoinEvent event) {
        var player = event.getPlayer();
        var config = plugin.getConfig();

        if (plugin.getIncognitoManager().isIncognito(player.getUniqueId())) {
            event.joinMessage(null);
            return;
        }

        if (!player.hasPlayedBefore() && config.getBoolean("first-join.enabled", true)) {
            var message = config.getString("first-join.message", "");
            event.joinMessage(message.isEmpty() ? null : miniMessage.deserialize(replacePlaceholders(message, player.getName())));
            return;
        }

        if (config.getBoolean("join.enabled", true)) {
            var message = config.getString("join.message", "");
            event.joinMessage(message.isEmpty() ? null : miniMessage.deserialize(replacePlaceholders(message, player.getName())));
        } else {
            event.joinMessage(null);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerQuit(PlayerQuitEvent event) {
        var player = event.getPlayer();
        var config = plugin.getConfig();

        if (plugin.getIncognitoManager().isIncognito(player.getUniqueId())) {
            event.quitMessage(null);
            return;
        }

        if (config.getBoolean("leave.enabled", true)) {
            var message = config.getString("leave.message", "");
            event.quitMessage(message.isEmpty() ? null : miniMessage.deserialize(replacePlaceholders(message, player.getName())));
        } else {
            event.quitMessage(null);
        }
    }

    private String replacePlaceholders(String message, String playerName) {
        return message.replace("{player}", playerName);
    }
}
