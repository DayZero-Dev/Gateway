package cc.dayzero.gateway;

import cc.dayzero.gateway.command.GatewayCommand;
import cc.dayzero.gateway.command.IncognitoCommand;
import cc.dayzero.gateway.command.ReloadCommand;
import cc.dayzero.gateway.listener.PlayerConnectionListener;
import cc.dayzero.gateway.manager.IncognitoManager;
import cc.dayzero.gateway.manager.MessageManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class Gateway extends JavaPlugin {

    private IncognitoManager incognitoManager;
    private MessageManager messageManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        messageManager = new MessageManager(this);
        incognitoManager = new IncognitoManager(this);

        getServer().getPluginManager().registerEvents(new PlayerConnectionListener(this), this);
        
        var gatewayCommand = new GatewayCommand(messageManager);
        gatewayCommand.registerSubCommand("reload", new ReloadCommand(this, messageManager));
        gatewayCommand.registerSubCommand("incognito", new IncognitoCommand(messageManager, incognitoManager));
        
        getCommand("gateway").setExecutor(gatewayCommand);
        getCommand("gateway").setTabCompleter(gatewayCommand);
        
        getCommand("incognito").setExecutor(new IncognitoCommand(messageManager, incognitoManager));
    }

    @Override
    public void onDisable() {
    }

    public IncognitoManager getIncognitoManager() {
        return incognitoManager;
    }

    public MessageManager getMessageManager() {
        return messageManager;
    }
}
