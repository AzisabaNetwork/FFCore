package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.FFCore;
import io.lumine.xikage.mythicmobs.api.bukkit.events.MythicMobDeathEvent;
import io.lumine.xikage.mythicmobs.api.bukkit.events.MythicMobDespawnEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

public class MythicMobsListener implements Listener {

    private final FFCore core;
    static Map<String, Objective> map = new HashMap();

    public MythicMobsListener(FFCore core) {
        this.core = core;
    }

    @EventHandler
    public void onDamaged(@NotNull EntityDamageByEntityEvent e) {
        if (e.getDamager() instanceof Player) {
            Entity mob = e.getEntity();
            Player p = (Player)e.getDamager();
            NamespacedKey key = new NamespacedKey(this.core, "team");
            if (mob.getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
                String s = mob.getPersistentDataContainer().get(key, PersistentDataType.STRING);
                if (s != null) {
                    Objective obj;
                    if (!map.isEmpty() && map.containsKey(s)) {
                        obj = map.get(s);
                    } else {
                        Scoreboard scoreboard = Bukkit.getScoreboardManager().getNewScoreboard();
                        String comp = ChatColor.translateAlternateColorCodes('&', "&4&l戦闘スコアポイント");
                        obj = scoreboard.registerNewObjective(s, "battle_score", comp);
                        map.put(s, obj);
                    }

                    obj.setDisplaySlot(DisplaySlot.SIDEBAR);
                    if (obj.getScoreboard() != null) {
                        Score score = obj.getScore(p.getName());
                        int damage = (int)((double)score.getScore() + e.getFinalDamage());
                        score.setScore(damage);
                        p.setScoreboard(obj.getScoreboard());
                    }
                }
            }
        }
    }

    @EventHandler
    public void onDeath(@NotNull MythicMobDeathEvent e) {
        Entity entity = e.getEntity();
        NamespacedKey key = new NamespacedKey(this.core, "team");
        if (entity.getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
            String s = entity.getPersistentDataContainer().get(key, PersistentDataType.STRING);
            if (s != null) {
                double dropPer = this.getDropPer(entity);
                String string = this.getDrop(entity);
                List<String> s1 = this.getDrops(string);

                for(Player p : Bukkit.getOnlinePlayers()) {
                    Objective obj = p.getScoreboard().getObjective(DisplaySlot.SIDEBAR);
                    if (obj != null) {
                        Score score = obj.getScore(p.getName());

                        for(String s2 : s1) {
                            double loot = (double)score.getScore() / dropPer;
                            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mlg " + p.getName() + " " + s2 + " 1 " + loot);
                        }
                        p.getScoreboard().clearSlot(DisplaySlot.SIDEBAR);
                    }
                }
                map.remove(s);
            }
        }
    }

    public List<String> getDrops(@NotNull String s) {
        List<String> list;
        int i;
        for(list = new ArrayList<>(); s.contains(","); s = s.substring(i + 1)) {
            i = s.indexOf(",");
            String s1 = s.substring(0, i);
            list.add(s1);
        }
        list.add(s);
        return list;
    }

    @EventHandler
    public void onDes(@NotNull MythicMobDespawnEvent event) {
        Entity entity = event.getEntity();
        NamespacedKey key = new NamespacedKey(this.core, "team");
        if (entity.getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
            String s = entity.getPersistentDataContainer().get(key, PersistentDataType.STRING);
            if (s != null) {
                for(Player p : Bukkit.getOnlinePlayers()) {
                    p.getScoreboard().clearSlot(DisplaySlot.SIDEBAR);
                }
                map.remove(s);
            }
        }
    }

    @EventHandler
    public void onDeath(@NotNull PlayerDeathEvent event) {
        event.getEntity().getScoreboard().clearSlot(DisplaySlot.SIDEBAR);
    }

    public String getDrop(Entity entity) {
        try {
            NamespacedKey key = new NamespacedKey(this.core, "drop");
            if (entity.getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
                return entity.getPersistentDataContainer().get(key, PersistentDataType.STRING);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "ffooban";
    }

    public double getDropPer(@NotNull Entity entity) {
        try {
            NamespacedKey key = new NamespacedKey(this.core, "drop_per");
            if (entity.getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
                String integer = entity.getPersistentDataContainer().get(key, PersistentDataType.STRING);
                if (integer != null) {
                    return Double.parseDouble(integer);
                }
            }
            return 1.0E10F;
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 1.0E10F;
        }
    }
}