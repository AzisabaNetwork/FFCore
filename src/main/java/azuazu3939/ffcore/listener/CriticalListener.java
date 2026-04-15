package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.MythicUtils;
import azuazu3939.ffcore.mechanic.Critical;
import java.util.Random;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class CriticalListener implements Listener {

    public static final Random ran = new Random();

    @EventHandler(priority = EventPriority.HIGH)
    public void onAttack(@NotNull EntityDamageByEntityEvent e) {
        if (!e.isCancelled()) {
            if (!(e.getEntity() instanceof Player) && e.getEntity() instanceof LivingEntity && e.getDamager() instanceof Player) {
                Player p = (Player)e.getDamager();
                ItemStack h = p.getInventory().getHelmet();
                ItemStack c = p.getInventory().getChestplate();
                ItemStack l = p.getInventory().getLeggings();
                ItemStack b = p.getInventory().getBoots();
                ItemStack main = p.getInventory().getItemInMainHand();
                int chance = 0;
                if (MythicUtils.isMythicItem(h) && MythicUtils.getMythicID(h).equalsIgnoreCase("FFGGR_Under_ラッキーH")) {
                    chance += 5;
                }

                if (MythicUtils.isMythicItem(c) && MythicUtils.getMythicID(c).equalsIgnoreCase("FFGGR_Under_ラッキーC")) {
                    chance += 5;
                }

                if (MythicUtils.isMythicItem(l) && MythicUtils.getMythicID(l).equalsIgnoreCase("FFGGR_Under_ラッキーL")) {
                    chance += 5;
                }

                if (MythicUtils.isMythicItem(b) && MythicUtils.getMythicID(b).equalsIgnoreCase("FFGGR_Under_ラッキーB")) {
                    chance += 5;
                }

                if (MythicUtils.isMythicItem(main) && MythicUtils.getMythicID(main).equalsIgnoreCase("FFGGR_Under_Boss_1_LootWeapon5")) {
                    LivingEntity entity = (LivingEntity)e.getEntity();
                    if (!entity.isOnGround()) {
                        chance += 15;
                    }
                }

                if (Critical.critical.contains(p)) {
                    chance += 50;
                }

                int i = ran.nextInt(100) + 1;
                if (i <= chance) {
                    e.setDamage(e.getDamage() * (double)1.5F);
                }
            }

        }
    }
}