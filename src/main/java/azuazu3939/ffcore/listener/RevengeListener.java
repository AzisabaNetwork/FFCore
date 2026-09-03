package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.MythicUtils;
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
    public void onDamaged(@NotNull EntityDamageEvent event) {
        if (event.isCancelled() || !(event.getEntity() instanceof Player player)) {
            return;
        }

        AttributeInstance healthAttr = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (healthAttr == null) {
            return;
        }

        double currentHealth = player.getHealth();
        double maxHealth = healthAttr.getValue();
        ItemStack offHand = player.getInventory().getItemInOffHand();

        if (MythicUtils.isMythicId(offHand, "FFGGR_Under_Boss_1_LootWeapon3") && (currentHealth / maxHealth) > 0.5) {
            event.setDamage(event.getDamage() * 0.9);
        } else if (MythicUtils.isMythicId(offHand, "FFGGR_Under_Boss_1_LootWeapon4")) {
            event.setDamage(event.getDamage() * 0.7);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onDamaged(@NotNull EntityDamageByEntityEvent event) {
        if (event.isCancelled() || event.getEntity() instanceof Player || !(event.getEntity() instanceof LivingEntity) || !(event.getDamager() instanceof Player player)) {
            return;
        }

        AttributeInstance healthAttr = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (healthAttr == null) {
            return;
        }

        double currentHealth = player.getHealth();
        double maxHealth = healthAttr.getValue();
        if ((currentHealth / maxHealth) > 0.5) {
            return;
        }

        ItemStack offHand = player.getInventory().getItemInOffHand();
        if (MythicUtils.isMythicId(offHand, "FFGGR_Under_Boss_1_LootWeapon3")) {
            event.setDamage(event.getDamage() * 1.05);
        }
    }
}