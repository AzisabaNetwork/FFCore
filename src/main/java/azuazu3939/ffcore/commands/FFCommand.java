package azuazu3939.ffcore.commands;

import azuazu3939.ffcore.mechanic.FFHealthScale;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class FFCommand implements CommandExecutor {

    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        try {
            if (sender instanceof Player) {
                Player player = (Player)sender;
                (new FFHealthScale()).setScale(player);
            } else {
                sender.sendMessage(ChatColor.RED + "このコマンドはプレイヤーのみ実行できます。");
            }
            return true;
        } catch (Exception var6) {
            sender.sendMessage(ChatColor.RED + "エラーが発生しました。");
            return true;
        }
    }
}
