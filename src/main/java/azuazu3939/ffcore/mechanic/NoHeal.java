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
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.NotNull;

public class NoHeal extends SkillMechanic implements ITargetedEntitySkill {

    private final FFCore plugin;
    private final int level;
    private final NamespacedKey noHealKey;

    public NoHeal(SkillExecutor manager, FFCore plugin, @NotNull MythicLineConfig config) {
        super(manager, null, config.getLine(), config);
        this.plugin = plugin;
        this.level = config.getInteger(new String[]{"l", "level", "Level"}, 0);
        this.noHealKey = new NamespacedKey(plugin, "no_heal");
    }

    @Override
    public SkillResult castAtEntity(SkillMetadata skillMetadata, AbstractEntity target) {
        if (target == null) {
            this.plugin.getLogger().warning("Casterがnullです。MythicMobsをリロードしてください。");
            return SkillResult.INVALID_TARGET;
        }

        Entity entity = BukkitAdapter.adapt(target);
        if (entity == null) {
            return SkillResult.INVALID_TARGET;
        }

        entity.getPersistentDataContainer().set(this.noHealKey, org.bukkit.persistence.PersistentDataType.STRING, String.valueOf(this.level));
        return SkillResult.SUCCESS;
    }
}