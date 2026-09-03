package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.MythicUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent.RegainReason;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class HealthRegenListener implements Listener {

    @EventHandler
    public void onRegen(@NotNull EntityRegainHealthEvent event) {
        if (event.isCancelled() || !(event.getEntity() instanceof Player player)) {
            return;
        }

        ItemStack leggings = player.getInventory().getLeggings();
        if (!MythicUtils.isMythicId(leggings, "FFGGR_Under_Boss_1_LootArmor1")) {
            return;
        }

        RegainReason reason = event.getRegainReason();
        if (reason == RegainReason.REGEN || reason == RegainReason.MAGIC_REGEN) {
            event.setAmount(event.getAmount() * 1.5);
        } else if (reason == RegainReason.EATING || reason == RegainReason.SATIATED) {
            event.setAmount(event.getAmount() * 2.0);
        }
    }
}