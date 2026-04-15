package azuazu3939.ffcore.mechanic;

import azuazu3939.ffcore.FFCore;
import io.lumine.xikage.mythicmobs.adapters.AbstractEntity;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import io.lumine.xikage.mythicmobs.io.MythicLineConfig;
import io.lumine.xikage.mythicmobs.skills.ITargetedEntitySkill;
import io.lumine.xikage.mythicmobs.skills.SkillMechanic;
import io.lumine.xikage.mythicmobs.skills.SkillMetadata;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Entity;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class WeakSign extends SkillMechanic implements ITargetedEntitySkill {

    private final FFCore core;
    public static final Set<Entity> mark = new HashSet();

    public WeakSign(FFCore core, MythicLineConfig mlc) {
        super(mlc.getLine(), mlc);
        this.core = core;
    }

    public boolean castAtEntity(SkillMetadata skillMetadata, AbstractEntity abstractEntity) {
        if (abstractEntity == null) {
            Bukkit.getLogger().warning("Caster is null。need reload MythicMobs");
            return false;
        } else {
            Entity entity = BukkitAdapter.adapt(abstractEntity);
            if (entity == null) {
                return false;
            } else if (mark.contains(entity)) {
                return true;
            } else {
                if (entity.hasMetadata("weak_sign")) {
                    MetadataValue data = (MetadataValue)entity.getMetadata("weak_sign").get(0);
                    int get = data.asInt() + 1;
                    if (get >= 5) {
                        entity.removeMetadata("weak_sign", this.core);
                        mark.add(entity);
                        if (!entity.isGlowing()) {
                            entity.setGlowing(true);
                            Bukkit.getScheduler().runTaskLater(this.core, () -> entity.setGlowing(false), 200L);
                        }

                        Scoreboard scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
                        Team team = scoreboard.getTeam("blueTeam");
                        if (team == null) {
                            team = scoreboard.registerNewTeam("blueTeam");
                        }

                        team.setColor(ChatColor.BLUE);
                        team.addEntry(entity.getUniqueId().toString());
                        Team finalTeam = team;
                        Bukkit.getScheduler().runTaskLaterAsynchronously(this.core, () -> {
                            mark.remove(entity);
                            finalTeam.removeEntry(entity.getUniqueId().toString());
                            finalTeam.unregister();
                        }, 200L);
                    } else {
                        entity.setMetadata("weak_sign", new FixedMetadataValue(this.core, get));
                    }
                } else {
                    entity.setMetadata("weak_sign", new FixedMetadataValue(this.core, 1));
                }
                return true;
            }
        }
    }
}