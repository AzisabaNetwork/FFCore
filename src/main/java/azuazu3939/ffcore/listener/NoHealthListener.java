package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.FFCore;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.LivingEntity;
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

public class NoHealthListener implements Listener {

    private final FFCore core;
    private final Map<Player, Integer> NO_HEAL_BUFF = new HashMap();

    public NoHealthListener(FFCore core) {
        this.core = core;
    }

    @EventHandler
    public void onJoin(@NotNull PlayerJoinEvent e) {
        Player p = e.getPlayer();
        this.NO_HEAL_BUFF.remove(p);
    }

    @EventHandler
    public void onDeath(@NotNull PlayerDeathEvent e) {
        Player p = e.getEntity();
        this.NO_HEAL_BUFF.remove(p);
    }

    @EventHandler
    public void onChangeWorld(@NotNull PlayerChangedWorldEvent e) {
        Player p = e.getPlayer();
        this.NO_HEAL_BUFF.remove(p);
    }

    @EventHandler
    public void onHeal(@NotNull EntityRegainHealthEvent e) {
        if (e.getEntity() instanceof Player && !e.isCancelled()) {
            Player p = (Player)e.getEntity();
            if (this.NO_HEAL_BUFF.containsKey(p)) {
                double d = e.getAmount() / (double) this.NO_HEAL_BUFF.get(p);
                e.setAmount(d);
            }
        }
    }

    @EventHandler
    public void onDamaged(@NotNull EntityDamageByEntityEvent e) {
        if (e.getEntity() instanceof Player && e.getDamager() instanceof Zombie) {
            LivingEntity mob = (LivingEntity)e.getDamager();
            NamespacedKey key = new NamespacedKey(this.core, "no_heal");
            if (!mob.getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
                return;
            }

            String s = mob.getPersistentDataContainer().get(key, PersistentDataType.STRING);
            if (s == null) {
                return;
            }

            int i;
            try {
                i = Integer.getInteger(s);
            } catch (Exception ex) {
                ex.printStackTrace();
                return;
            }

            Player p = (Player)e.getEntity();
            this.NO_HEAL_BUFF.put(p, i);
            Bukkit.getScheduler().runTaskLaterAsynchronously(this.core, () -> this.NO_HEAL_BUFF.remove(p), 100L);
        }

    }
}