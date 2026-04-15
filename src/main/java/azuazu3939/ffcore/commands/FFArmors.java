package azuazu3939.ffcore.commands;

import org.bukkit.ChatColor;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class FFArmors implements CommandExecutor {

    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        try {
            if (sender instanceof Player) {
                Player player = (Player)sender;
                int armor = 0;
                int toughness = 0;
                AttributeInstance attr1 = player.getAttribute(Attribute.GENERIC_ARMOR);
                if (attr1 != null) {
                    armor = (int)attr1.getValue();
                }
                AttributeInstance attr2 = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS);
                if (attr2 != null) {
                    toughness = (int)attr2.getValue();
                }
                player.sendMessage(ChatColor.translateAlternateColorCodes('&', "&fアーマー値: &b" + armor + " &fタフネス値: &b" + toughness));
            } else {
                sender.sendMessage(ChatColor.RED + "このコマンドはプレイヤーのみ実行できます。");
            }
            return true;
        } catch (Exception var10) {
            sender.sendMessage(ChatColor.RED + "エラーが発生しました。");
            return true;
        }
    }
}