package azuazu3939.ffcore.commands;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class FFArmors implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        try {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(Component.text("このコマンドはプレイヤーのみ実行できます。", NamedTextColor.RED));
                return true;
            }

            int armor = 0;
            int toughness = 0;

            AttributeInstance armorAttr = player.getAttribute(Attribute.GENERIC_ARMOR);
            if (armorAttr != null) {
                armor = (int) armorAttr.getValue();
            }

            AttributeInstance toughnessAttr = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS);
            if (toughnessAttr != null) {
                toughness = (int) toughnessAttr.getValue();
            }

            player.sendMessage(LegacyComponentSerializer.legacyAmpersand().deserialize("&fアーマー値: &b" + armor + " &fタフネス値: &b" + toughness));
            return true;
        } catch (Exception e) {
            sender.sendMessage(Component.text("エラーが発生しました。", NamedTextColor.RED));
            return true;
        }
    }
}