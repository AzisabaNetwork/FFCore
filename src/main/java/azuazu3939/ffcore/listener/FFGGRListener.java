package azuazu3939.ffcore.listener;

import io.lumine.xikage.mythicmobs.MythicMobs;
import io.lumine.xikage.mythicmobs.api.bukkit.events.MythicMobDeathEvent;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.RenderType;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

public class FFGGRListener implements Listener {

    @EventHandler
    public void onJoin(@NotNull PlayerJoinEvent e) {
        Player p = e.getPlayer();
        p.getScoreboard().clearSlot(DisplaySlot.SIDEBAR);
    }

    @EventHandler
    public void onMMDeath(@NotNull MythicMobDeathEvent e) {
        if (e.getMobType().getInternalName().toLowerCase().contains("ffggr") || e.getMobType().getInternalName().toLowerCase().contains("rapid")) {
            Scoreboard scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
            Objective obj = scoreboard.getObjective("ffggr_under");
            if (obj == null) {
                obj = scoreboard.registerNewObjective("ffggr_under", "count", "蓄積値", RenderType.INTEGER);
            }

            Score score = obj.getScore("レイド開催値は3000です");
            int count = 0;
            if (score.isScoreSet()) {
                count = score.getScore();
            }

            ++count;
            if (this.isFFGGRServer()) {
                ++count;
            }

            score.setScore(count);
            if (e.getKiller() instanceof Player) {
                if (obj.getScoreboard() == null) {
                    return;
                }

                obj.setDisplaySlot(DisplaySlot.SIDEBAR);
                Player p = (Player)e.getKiller();
                p.setScoreboard(obj.getScoreboard());
            }

            if (count >= 3000) {
                score.setScore(0);
                Bukkit.broadcastMessage("FFGGR拠点の門の中から、異音がする…！");
                World w = Bukkit.getWorld("free_field");
                if (w == null) {
                    return;
                }

                MythicMobs.inst().getMobManager().spawnMob("FFGGR_Under_Boss_1_Spawn", new Location(w, (double)-318.0F, (double)12.0F, (double)2668.0F));
            }
        }

    }

    public boolean isFFGGRServer() {
        Scoreboard scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
        Objective obj = scoreboard.getObjective("ffggr");
        if (obj == null) {
            return false;
        } else {
            Score score = obj.getScore("__GLOBAL__");
            if (!score.isScoreSet()) {
                return false;
            } else {
                return score.getScore() == 1;
            }
        }
    }
}