package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.MythicUtils;
import io.lumine.xikage.mythicmobs.api.bukkit.events.MythicMobDeathEvent;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.player.PlayerAnimationType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;

public class MasterWeaponListener implements Listener {

    private final FFCore core;
    private static final Set<String> cooldownMove = new HashSet();
    private static final Map<String, Integer> powerMap = new HashMap();

    public MasterWeaponListener(FFCore core) {
        this.core = core;
    }

    @EventHandler
    public void onSwingMove(@NotNull PlayerAnimationEvent e) {
        Player p = e.getPlayer();
        if (e.getAnimationType().equals(PlayerAnimationType.ARM_SWING)) {
            if (!p.isSneaking()) {
                if (!cooldownMove.contains(p.getName())) {
                    ItemStack item = p.getInventory().getItemInMainHand();
                    if (MythicUtils.isMythicItem(item)) {
                        if (MythicUtils.getMythicID(item).equalsIgnoreCase("変幻始動す原初の剣斧")) {
                            cooldownMove.add(p.getName());
                            Bukkit.getScheduler().runTaskLaterAsynchronously(this.core, () -> cooldownMove.remove(p.getName()), 10L);
                            Location loc = p.getLocation();
                            double y = p.getVelocity().getY();
                            Bukkit.getScheduler().runTaskLaterAsynchronously(this.core, () -> {
                                Location loc2 = p.getLocation();
                                Vector vec1 = loc.toVector().clone();
                                Vector vec2 = loc2.toVector().clone();
                                Vector vec = vec2.subtract(vec1).multiply(3);
                                int loop = 0;
                                if (Math.abs(vec.getX()) > Math.abs(vec.getZ())) {
                                    while(vec.getX() > (double)2.0F) {
                                        vec.setX(vec.getX() * 0.95);
                                        ++loop;
                                    }

                                    while(vec.getX() < (double)-2.0F) {
                                        vec.setX(vec.getX() * 0.95);
                                        ++loop;
                                    }

                                    while(loop != 0) {
                                        vec.setZ(vec.getZ() * 0.95);
                                        --loop;
                                    }
                                } else {
                                    while(vec.getZ() > (double)2.0F) {
                                        vec.setZ(vec.getZ() * 0.95);
                                        ++loop;
                                    }

                                    while(vec.getZ() < (double)-2.0F) {
                                        vec.setZ(vec.getZ() * 0.95);
                                        ++loop;
                                    }

                                    while(loop != 0) {
                                        vec.setX(vec.getX() * 0.95);
                                        --loop;
                                    }
                                }
                                Bukkit.getScheduler().runTask(this.core, () -> p.setVelocity(vec.setY(y)));
                            }, 2L);
                        }
                    }
                }
            }
        }
    }

    @EventHandler
    public void onKill(@NotNull MythicMobDeathEvent e) {
        if (e.getKiller() instanceof Player) {
            Player p = (Player)e.getKiller();
            ItemStack item = p.getInventory().getItemInMainHand();
            if (!MythicUtils.isMythicItem(item)) {
                return;
            }

            if (!MythicUtils.getMythicID(item).equalsIgnoreCase("変幻始動す原初の剣斧")) {
                return;
            }

            int count = 0;
            if (powerMap.containsKey(p.getName())) {
                count = powerMap.get(p.getName());
            }

            if (count >= 1000) {
                powerMap.put(p.getName(), 1000);
                return;
            }

            powerMap.put(p.getName(), count + 1);
        }

    }

    @EventHandler(
            priority = EventPriority.HIGH
    )
    public void onDamaged(@NotNull EntityDamageByEntityEvent e) {
        if (e.getDamager() instanceof Player && e.getEntity() instanceof LivingEntity) {
            Player p = (Player)e.getDamager();
            ItemStack item = p.getInventory().getItemInMainHand();
            if (!MythicUtils.isMythicItem(item)) {
                return;
            }

            if (!MythicUtils.getMythicID(item).equalsIgnoreCase("変幻始動す原初の剣斧")) {
                return;
            }

            if (e.isCancelled()) {
                return;
            }

            int count = 0;
            if (powerMap.containsKey(p.getName())) {
                count = powerMap.get(p.getName());
            }

            double power = (double)1.0F + (double)count * 2.5E-4;
            e.setDamage(e.getFinalDamage() * power);
        }

    }
}