package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.FFCore;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.entity.Zombie;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class NoHealthListener implements Listener {

    private final FFCore plugin;
    private final NamespacedKey noHealKey;
    private final Map<Player, Integer> noHealBuffMap = new HashMap<>();

    public NoHealthListener(FFCore plugin) {
        this.plugin = plugin;
        this.noHealKey = new NamespacedKey(plugin, "no_heal");
    }

    @EventHandler
    public void onJoin(@NotNull PlayerJoinEvent event) {
        this.noHealBuffMap.remove(event.getPlayer());
    }

    @EventHandler
    public void onDeath(@NotNull PlayerDeathEvent event) {
        this.noHealBuffMap.remove(event.getEntity());
    }

    @EventHandler
    public void onChangeWorld(@NotNull PlayerChangedWorldEvent event) {
        this.noHealBuffMap.remove(event.getPlayer());
    }

    @EventHandler
    public void onHeal(@NotNull EntityRegainHealthEvent event) {
        if (event.isCancelled() || !(event.getEntity() instanceof Player player)) {
            return;
        }

        Integer divider = this.noHealBuffMap.get(player);
        if (divider != null && divider != 0) {
            event.setAmount(event.getAmount() / (double) divider);
        }
    }

    @EventHandler
    public void onDamaged(@NotNull EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player player) || !(event.getDamager() instanceof Zombie zombie)) {
            return;
        }

        String rawLevel = zombie.getPersistentDataContainer().get(this.noHealKey, PersistentDataType.STRING);
        if (rawLevel == null) {
            return;
        }

        try {
            int level = Integer.parseInt(rawLevel);
            this.noHealBuffMap.put(player, level);
            Bukkit.getScheduler().runTaskLaterAsynchronously(this.plugin, () -> this.noHealBuffMap.remove(player), 100L);
        } catch (NumberFormatException ignored) {
        }
    }
}