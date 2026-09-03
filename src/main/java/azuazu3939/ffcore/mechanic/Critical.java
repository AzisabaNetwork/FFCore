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
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

public class Critical extends SkillMechanic implements ITargetedEntitySkill {

    private final FFCore plugin;
    public static final Set<LivingEntity> CRITICAL_ENTITIES = new HashSet<>();

    public Critical(SkillExecutor manager, FFCore plugin, @NotNull MythicLineConfig config) {
        super(manager, null, config.getLine(), config);
        this.plugin = plugin;
    }

    @Override
    public SkillResult castAtEntity(SkillMetadata skillMetadata, AbstractEntity target) {
        if (target == null) {
            this.plugin.getLogger().warning("CasterがnullのためMythicMobsのリロードが必要です。");
            return SkillResult.INVALID_TARGET;
        }

        Entity entity = BukkitAdapter.adapt(target);
        if (!(entity instanceof LivingEntity living)) {
            return SkillResult.INVALID_TARGET;
        }

        if (CRITICAL_ENTITIES.add(living)) {
            Bukkit.getScheduler().runTaskLaterAsynchronously(this.plugin, () -> CRITICAL_ENTITIES.remove(living), 1200L);
        }
        return SkillResult.SUCCESS;
    }
}