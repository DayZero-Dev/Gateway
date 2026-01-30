package cc.dayzero.gateway.manager;

import cc.dayzero.gateway.Gateway;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public final class MessageManager {

    private final Gateway plugin;
    private final MiniMessage miniMessage = MiniMessage.miniMessage();
    private final Map<String, String> messages = new HashMap<>();

    public MessageManager(Gateway plugin) {
        this.plugin = plugin;
        loadMessages();
    }

    public String getMessage(String key) {
        return messages.getOrDefault(key, "<red>Missing message: " + key);
    }

    public void reloadMessages() {
        messages.clear();
        loadMessages();
    }

    private void loadMessages() {
        var messagesFile = new File(plugin.getDataFolder(), "messages.yml");
        
        if (!messagesFile.exists()) {
            plugin.saveResource("messages.yml", false);
        }

        var config = YamlConfiguration.loadConfiguration(messagesFile);
        
        for (var key : config.getKeys(true)) {
            if (config.isString(key)) {
                messages.put(key, config.getString(key));
            }
        }
    }
}