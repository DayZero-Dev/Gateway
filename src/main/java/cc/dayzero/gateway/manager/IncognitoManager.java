package cc.dayzero.gateway.manager;

import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import org.bukkit.configuration.file.YamlConfiguration;

import cc.dayzero.gateway.Gateway;

public final class IncognitoManager {

    private final File dataFile;
    private final Set<UUID> incognitoPlayers = new HashSet<>();

    public IncognitoManager(Gateway plugin) {
        this.dataFile = new File(plugin.getDataFolder(), "incognito.yml");
        load();
    }

    public boolean isIncognito(UUID uuid) {
        return incognitoPlayers.contains(uuid);
    }

    public boolean toggle(UUID uuid) {
        if (incognitoPlayers.contains(uuid)) {
            incognitoPlayers.remove(uuid);
            save();
            return false;
        }

        incognitoPlayers.add(uuid);
        save();
        return true;
    }

    private void load() {
        if (!dataFile.exists()) return;

        var config = YamlConfiguration.loadConfiguration(dataFile);
        var list = config.getStringList("incognito");

        for (var uuidString : list) {
            try {
                incognitoPlayers.add(UUID.fromString(uuidString));
            } catch (IllegalArgumentException ignored) {
            }
        }
    }

    private void save() {
        var config = new YamlConfiguration();
        config.set("incognito", incognitoPlayers.stream().map(UUID::toString).toList());

        try {
            config.save(dataFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
