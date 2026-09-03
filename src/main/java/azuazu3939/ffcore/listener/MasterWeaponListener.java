package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.MythicUtils;
import io.lumine.mythic.bukkit.events.MythicMobDeathEvent;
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

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class MasterWeaponListener implements Listener {

    private final FFCore plugin;
    private static final Set<UUID> COOLDOWN_PLAYERS = new HashSet<>();
    private static final Map<UUID, Integer> POWER_MAP = new HashMap<>();
    private static final String MASTER_WEAPON_ID = "変幻始動す原初の剣斧";

    public MasterWeaponListener(FFCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onSwingMove(@NotNull PlayerAnimationEvent event) {
        if (event.getAnimationType() != PlayerAnimationType.ARM_SWING) {
            return;
        }

        Player player = event.getPlayer();
        if (player.isSneaking()) {
            return;
        }

        UUID uuid = player.getUniqueId();
        if (COOLDOWN_PLAYERS.contains(uuid)) {
            return;
        }

        ItemStack item = player.getInventory().getItemInMainHand();
        if (!MythicUtils.isMythicId(item, MASTER_WEAPON_ID)) {
            return;
        }

        COOLDOWN_PLAYERS.add(uuid);
        Bukkit.getScheduler().runTaskLaterAsynchronously(this.plugin, () -> COOLDOWN_PLAYERS.remove(uuid), 10L);

        Location startLoc = player.getLocation();
        double initialY = player.getVelocity().getY();

        Bukkit.getScheduler().runTaskLaterAsynchronously(this.plugin, () -> {
            Location endLoc = player.getLocation();
            Vector delta = endLoc.toVector().subtract(startLoc.toVector()).multiply(3.0);
            int loop = 0;

            if (Math.abs(delta.getX()) > Math.abs(delta.getZ())) {
                while (delta.getX() > 2.0) {
                    delta.setX(delta.getX() * 0.95);
                    loop++;
                }
                while (delta.getX() < -2.0) {
                    delta.setX(delta.getX() * 0.95);
                    loop++;
                }
                while (loop > 0) {
                    delta.setZ(delta.getZ() * 0.95);
                    loop--;
                }
            } else {
                while (delta.getZ() > 2.0) {
                    delta.setZ(delta.getZ() * 0.95);
                    loop++;
                }
                while (delta.getZ() < -2.0) {
                    delta.setZ(delta.getZ() * 0.95);
                    loop++;
                }
                while (loop > 0) {
                    delta.setX(delta.getX() * 0.95);
                    loop--;
                }
            }

            delta.setY(initialY);
            Bukkit.getScheduler().runTask(this.plugin, () -> player.setVelocity(delta));
        }, 2L);
    }

    @EventHandler
    public void onKill(@NotNull MythicMobDeathEvent event) {
        if (!(event.getKiller() instanceof Player player)) {
            return;
        }

        ItemStack item = player.getInventory().getItemInMainHand();
        if (!MythicUtils.isMythicId(item, MASTER_WEAPON_ID)) {
            return;
        }

        UUID uuid = player.getUniqueId();
        int count = POWER_MAP.getOrDefault(uuid, 0);
        if (count < 1000) {
            POWER_MAP.put(uuid, count + 1);
        }
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onDamaged(@NotNull EntityDamageByEntityEvent event) {
        if (event.isCancelled() || !(event.getDamager() instanceof Player player) || !(event.getEntity() instanceof LivingEntity)) {
            return;
        }

        ItemStack item = player.getInventory().getItemInMainHand();
        if (!MythicUtils.isMythicId(item, MASTER_WEAPON_ID)) {
            return;
        }

        int count = POWER_MAP.getOrDefault(player.getUniqueId(), 0);
        double power = 1.0 + count * 0.00025;
        event.setDamage(event.getFinalDamage() * power);
    }
}