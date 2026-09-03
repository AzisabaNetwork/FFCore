package azuazu3939.ffcore.listener;

import io.lumine.mythic.bukkit.MythicBukkit;
import io.lumine.mythic.bukkit.events.MythicMobDeathEvent;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scoreboard.Criteria;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.RenderType;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

public class FFGGRListener implements Listener {

    @EventHandler
    public void onJoin(@NotNull PlayerJoinEvent event) {
        event.getPlayer().getScoreboard().clearSlot(DisplaySlot.SIDEBAR);
    }

    @EventHandler
    public void onMythicMobDeath(@NotNull MythicMobDeathEvent event) {
        String internalName = event.getMobType().getInternalName().toLowerCase();
        if (!internalName.contains("ffggr") && !internalName.contains("rapid")) {
            return;
        }

        Scoreboard scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
        Objective objective = scoreboard.getObjective("ffggr_under");
        if (objective == null) {
            objective = scoreboard.registerNewObjective("ffggr_under", Criteria.create("count"), Component.text("蓄積値"), RenderType.INTEGER);
        }

        Score score = objective.getScore("レイド開催値は3000です");
        int count = score.isScoreSet() ? score.getScore() : 0;
        count++;
        if (isFFGGRServer()) {
            count++;
        }
        score.setScore(count);

        if (event.getKiller() instanceof Player player) {
            objective.setDisplaySlot(DisplaySlot.SIDEBAR);
            player.setScoreboard(scoreboard);
        }

        if (count >= 3000) {
            score.setScore(0);
            Bukkit.broadcast(Component.text("FFGGR拠点の門の中から、異音がする…！"));
            World world = Bukkit.getWorld("free_field");
            if (world != null) {
                MythicBukkit.inst().getMobManager().spawnMob("FFGGR_Under_Boss_1_Spawn", new Location(world, -318.0, 12.0, 2668.0));
            }
        }
    }

    public boolean isFFGGRServer() {
        Scoreboard scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
        Objective objective = scoreboard.getObjective("ffggr");
        if (objective == null) {
            return false;
        }
        Score score = objective.getScore("__GLOBAL__");
        return score.isScoreSet() && score.getScore() == 1;
    }
}