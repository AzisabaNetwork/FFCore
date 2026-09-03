package azuazu3939.ffcore.mechanic;

import azuazu3939.ffcore.FFCore;
import io.lumine.mythic.api.adapters.AbstractEntity;
import io.lumine.mythic.api.config.MythicLineConfig;
import io.lumine.mythic.api.skills.ITargetedEntitySkill;
import io.lumine.mythic.api.skills.SkillMetadata;
import io.lumine.mythic.api.skills.SkillResult;
import io.lumine.mythic.bukkit.BukkitAdapter;
import io.lumine.mythic.core.skills.SkillExecutor;
import io.lumine.mythic.core.skills.SkillMechanic;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

public class WeakSign extends SkillMechanic implements ITargetedEntitySkill {

    private final FFCore plugin;
    private final NamespacedKey weakSignKey;
    public static final Set<Entity> MARKED_ENTITIES = new HashSet<>();

    public WeakSign(SkillExecutor manager, FFCore plugin, @NotNull MythicLineConfig config) {
        super(manager, null, config.getLine(), config);
        this.plugin = plugin;
        this.weakSignKey = new NamespacedKey(plugin, "weak_sign");
    }

    @Override
    public SkillResult castAtEntity(SkillMetadata skillMetadata, AbstractEntity target) {
        if (target == null) {
            this.plugin.getLogger().warning("Caster is null。need reload MythicMobs");
            return SkillResult.INVALID_TARGET;
        }

        Entity entity = BukkitAdapter.adapt(target);
        if (entity == null) {
            return SkillResult.INVALID_TARGET;
        }

        if (MARKED_ENTITIES.contains(entity)) {
            return SkillResult.SUCCESS;
        }

        PersistentDataContainer pdc = entity.getPersistentDataContainer();
        int currentCount = pdc.getOrDefault(this.weakSignKey, PersistentDataType.INTEGER, 0) + 1;

        if (currentCount >= 5) {
            pdc.remove(this.weakSignKey);
            MARKED_ENTITIES.add(entity);

            if (!entity.isGlowing()) {
                entity.setGlowing(true);
                Bukkit.getScheduler().runTaskLater(this.plugin, () -> entity.setGlowing(false), 200L);
            }

            Scoreboard scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
            Team team = scoreboard.getTeam("blueTeam");
            if (team == null) {
                team = scoreboard.registerNewTeam("blueTeam");
            }

            team.color(NamedTextColor.BLUE);
            String entry = entity.getUniqueId().toString();
            team.addEntry(entry);
            Team finalTeam = team;
            Bukkit.getScheduler().runTaskLaterAsynchronously(this.plugin, () -> {
                MARKED_ENTITIES.remove(entity);
                finalTeam.removeEntry(entry);
                finalTeam.unregister();
            }, 200L);
        } else {
            pdc.set(this.weakSignKey, PersistentDataType.INTEGER, currentCount);
        }

        return SkillResult.SUCCESS;
    }
}