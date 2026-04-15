package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.MythicUtils;
import java.util.Objects;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class RevengeListener implements Listener {

    @EventHandler(priority = EventPriority.LOW)
    public void onDamaged(@NotNull EntityDamageEvent e) {
        if (e.getEntity() instanceof Player) {
            Player p = (Player)e.getEntity();
            double now = p.getHealth();
            double max = Objects.requireNonNull(p.getAttribute(Attribute.GENERIC_MAX_HEALTH)).getValue();
            ItemStack item = p.getInventory().getItemInOffHand();
            if (MythicUtils.isMythicItem(item)) {
                if (MythicUtils.getMythicID(item).equalsIgnoreCase("FFGGR_Under_Boss_1_LootWeapon3") && now / max > (double)0.5F) {
                    e.setDamage(e.getDamage() * 0.9);
                } else if (MythicUtils.getMythicID(item).equalsIgnoreCase("FFGGR_Under_Boss_1_LootWeapon4")) {
                    e.setDamage(e.getDamage() * 0.7);
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onDamaged(@NotNull EntityDamageByEntityEvent e) {
        if (!(e.getEntity() instanceof Player) && e.getEntity() instanceof LivingEntity && e.getDamager() instanceof Player) {
            Player p = (Player)e.getDamager();
            double now = p.getHealth();
            double max = Objects.requireNonNull(p.getAttribute(Attribute.GENERIC_MAX_HEALTH)).getValue();
            if (now / max > (double)0.5F) {
                return;
            }

            ItemStack item = p.getInventory().getItemInOffHand();
            if (!MythicUtils.isMythicItem(item) || !MythicUtils.getMythicID(item).equalsIgnoreCase("FFGGR_Under_Boss_1_LootWeapon3")) {
                return;
            }
            e.setDamage(e.getDamage() * 1.05);
        }
    }
}