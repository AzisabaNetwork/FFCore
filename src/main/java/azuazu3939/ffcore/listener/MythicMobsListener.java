package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.FFCore;
import io.lumine.mythic.bukkit.events.MythicMobDeathEvent;
import io.lumine.mythic.bukkit.events.MythicMobDespawnEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scoreboard.Criteria;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MythicMobsListener implements Listener {

    private final NamespacedKey teamKey;
    private final NamespacedKey dropKey;
    private final NamespacedKey dropPerKey;
    private static final Map<String, Objective> TEAM_OBJECTIVE_MAP = new HashMap<>();

    public MythicMobsListener(FFCore plugin) {
        this.teamKey = new NamespacedKey(plugin, "team");
        this.dropKey = new NamespacedKey(plugin, "drop");
        this.dropPerKey = new NamespacedKey(plugin, "drop_per");
    }

    @EventHandler
    public void onDamaged(@NotNull EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player player)) {
            return;
        }

        Entity mob = event.getEntity();
        String teamId = mob.getPersistentDataContainer().get(this.teamKey, PersistentDataType.STRING);
        if (teamId == null) {
            return;
        }

        Objective objective = TEAM_OBJECTIVE_MAP.computeIfAbsent(teamId, id -> {
            Scoreboard scoreboard = Bukkit.getScoreboardManager().getNewScoreboard();
            Component title = LegacyComponentSerializer.legacyAmpersand().deserialize("&4&l戦闘スコアポイント");
            return scoreboard.registerNewObjective(id, Criteria.DUMMY, title);
        });

        objective.setDisplaySlot(DisplaySlot.SIDEBAR);
        Scoreboard scoreboard = objective.getScoreboard();
        if (scoreboard != null) {
            Score score = objective.getScore(player.getName());
            int damage = (int) (score.getScore() + event.getFinalDamage());
            score.setScore(damage);
            player.setScoreboard(scoreboard);
        }
    }

    @EventHandler
    public void onDeath(@NotNull MythicMobDeathEvent event) {
        Entity entity = event.getEntity();
        String teamId = entity.getPersistentDataContainer().get(this.teamKey, PersistentDataType.STRING);
        if (teamId == null) {
            return;
        }

        double dropPer = getDropPer(entity);
        String rawDrops = getDrop(entity);
        List<String> drops = getDrops(rawDrops);

        for (Player player : Bukkit.getOnlinePlayers()) {
            Objective objective = player.getScoreboard().getObjective(DisplaySlot.SIDEBAR);
            if (objective != null) {
                Score score = objective.getScore(player.getName());
                for (String dropItem : drops) {
                    double loot = (double) score.getScore() / dropPer;
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "mlg " + player.getName() + " " + dropItem + " 1 " + loot);
                }
                player.getScoreboard().clearSlot(DisplaySlot.SIDEBAR);
            }
        }
        TEAM_OBJECTIVE_MAP.remove(teamId);
    }

    public List<String> getDrops(@NotNull String dropsString) {
        if (dropsString.isEmpty()) {
            return List.of();
        }
        return Arrays.asList(dropsString.split(","));
    }

    @EventHandler
    public void onDespawn(@NotNull MythicMobDespawnEvent event) {
        Entity entity = event.getEntity();
        String teamId = entity.getPersistentDataContainer().get(this.teamKey, PersistentDataType.STRING);
        if (teamId == null) {
            return;
        }

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.getScoreboard().clearSlot(DisplaySlot.SIDEBAR);
        }
        TEAM_OBJECTIVE_MAP.remove(teamId);
    }

    @EventHandler
    public void onPlayerDeath(@NotNull PlayerDeathEvent event) {
        event.getEntity().getScoreboard().clearSlot(DisplaySlot.SIDEBAR);
    }

    public String getDrop(@NotNull Entity entity) {
        String drop = entity.getPersistentDataContainer().get(this.dropKey, PersistentDataType.STRING);
        return drop != null ? drop : "ffooban";
    }

    public double getDropPer(@NotNull Entity entity) {
        String rawDropPer = entity.getPersistentDataContainer().get(this.dropPerKey, PersistentDataType.STRING);
        if (rawDropPer != null) {
            try {
                return Double.parseDouble(rawDropPer);
            } catch (NumberFormatException ignored) {
            }
        }
        return 1.0e10;
    }
}