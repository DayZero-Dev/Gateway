package cc.dayzero.gateway.command;

import cc.dayzero.gateway.Gateway;
import cc.dayzero.gateway.manager.MessageManager;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;

public final class ReloadCommand implements SubCommand {

    private final Gateway plugin;
    private final MessageManager messageManager;
    private final MiniMessage miniMessage = MiniMessage.miniMessage();

    public ReloadCommand(Gateway plugin, MessageManager messageManager) {
        this.plugin = plugin;
        this.messageManager = messageManager;
    }

    @Override
    public boolean execute(CommandSender sender, String[] args) {
        if (!sender.hasPermission(getPermission())) {
            sender.sendMessage(miniMessage.deserialize(messageManager.getMessage("error.no-permission")));
            return true;
        }

        plugin.reloadConfig();
        messageManager.reloadMessages();
        sender.sendMessage(miniMessage.deserialize(messageManager.getMessage("command.reload.success")));
        return true;
    }

    @Override
    public String getPermission() {
        return "gateway.reload";
    }
}