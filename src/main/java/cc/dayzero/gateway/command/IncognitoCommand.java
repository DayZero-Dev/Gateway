package cc.dayzero.gateway.command;

import cc.dayzero.gateway.manager.IncognitoManager;
import cc.dayzero.gateway.manager.MessageManager;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class IncognitoCommand implements CommandExecutor, SubCommand {

    private final MessageManager messageManager;
    private final IncognitoManager incognitoManager;
    private final MiniMessage miniMessage = MiniMessage.miniMessage();

    public IncognitoCommand(MessageManager messageManager, IncognitoManager incognitoManager) {
        this.messageManager = messageManager;
        this.incognitoManager = incognitoManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        return execute(sender, args);
    }

    @Override
    public boolean execute(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(miniMessage.deserialize(messageManager.getMessage("error.player-only")));
            return true;
        }

        if (!player.hasPermission(getPermission())) {
            player.sendMessage(miniMessage.deserialize(messageManager.getMessage("error.no-permission")));
            return true;
        }

        var enabled = incognitoManager.toggle(player.getUniqueId());
        var messageKey = enabled ? "command.incognito.enabled" : "command.incognito.disabled";
        player.sendMessage(miniMessage.deserialize(messageManager.getMessage(messageKey)));
        return true;
    }

    @Override
    public String getPermission() {
        return "gateway.incognito";
    }
}
