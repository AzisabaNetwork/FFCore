package azuazu3939.ffcore.commands;

import azuazu3939.ffcore.mechanic.FFHealthScale;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class FFCommand implements CommandExecutor {

    private final FFHealthScale healthScale = new FFHealthScale();

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        try {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(Component.text("このコマンドはプレイヤーのみ実行できます。", NamedTextColor.RED));
                return true;
            }

            this.healthScale.setScale(player);
            return true;
        } catch (Exception e) {
            sender.sendMessage(Component.text("エラーが発生しました。", NamedTextColor.RED));
            return true;
        }
    }
}
