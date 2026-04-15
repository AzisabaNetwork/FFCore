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
    public void onRegen(@NotNull EntityRegainHealthEvent e) {
        if (!e.isCancelled()) {
            if (e.getEntity() instanceof Player) {
                Player p = (Player)e.getEntity();
                ItemStack item = p.getInventory().getLeggings();
                if (!MythicUtils.isMythicItem(item) || !MythicUtils.getMythicID(item).equalsIgnoreCase("FFGGR_Under_Boss_1_LootArmor1")) {
                    return;
                }

                if (e.getRegainReason().equals(RegainReason.REGEN) || e.getRegainReason().equals(RegainReason.MAGIC_REGEN)) {
                    e.setAmount(e.getAmount() * (double)1.5F);
                }

                if (e.getRegainReason().equals(RegainReason.EATING) || e.getRegainReason().equals(RegainReason.SATIATED)) {
                    e.setAmount(e.getAmount() * (double)2.0F);
                }
            }
        }
    }
}