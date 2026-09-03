package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.MythicUtils;
import azuazu3939.ffcore.mechanic.Critical;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.ThreadLocalRandom;

public class CriticalListener implements Listener {

    @EventHandler(priority = EventPriority.HIGH)
    public void onAttack(@NotNull EntityDamageByEntityEvent event) {
        if (event.isCancelled()) {
            return;
        }

        if (event.getEntity() instanceof Player || !(event.getEntity() instanceof LivingEntity victim) || !(event.getDamager() instanceof Player attacker)) {
            return;
        }

        PlayerInventory inventory = attacker.getInventory();
        ItemStack helmet = inventory.getHelmet();
        ItemStack chestplate = inventory.getChestplate();
        ItemStack leggings = inventory.getLeggings();
        ItemStack boots = inventory.getBoots();
        ItemStack mainHand = inventory.getItemInMainHand();

        int chance = 0;
        if (MythicUtils.isMythicId(helmet, "FFGGR_Under_ラッキーH")) {
            chance += 5;
        }
        if (MythicUtils.isMythicId(chestplate, "FFGGR_Under_ラッキーC")) {
            chance += 5;
        }
        if (MythicUtils.isMythicId(leggings, "FFGGR_Under_ラッキーL")) {
            chance += 5;
        }
        if (MythicUtils.isMythicId(boots, "FFGGR_Under_ラッキーB")) {
            chance += 5;
        }
        if (MythicUtils.isMythicId(mainHand, "FFGGR_Under_Boss_1_LootWeapon5") && !victim.isOnGround()) {
            chance += 15;
        }
        if (Critical.CRITICAL_ENTITIES.contains(attacker)) {
            chance += 50;
        }

        int roll = ThreadLocalRandom.current().nextInt(100) + 1;
        if (roll <= chance) {
            event.setDamage(event.getDamage() * 1.5);
        }
    }
}