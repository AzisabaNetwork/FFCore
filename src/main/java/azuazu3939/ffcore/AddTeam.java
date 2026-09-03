package azuazu3939.ffcore;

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
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

public class AddTeam extends SkillMechanic implements ITargetedEntitySkill {

    private final FFCore plugin;
    private final String dropPer;
    private final String dropType;
    private final NamespacedKey teamKey;
    private final NamespacedKey dropPerKey;
    private final NamespacedKey dropKey;

    public AddTeam(SkillExecutor manager, FFCore plugin, @NotNull MythicLineConfig config) {
        super(manager, null, config.getLine(), config);
        this.plugin = plugin;
        this.dropPer = config.getString(new String[]{"a", "v", "amount", "value"}, "400000");
        this.dropType = config.getString(new String[]{"d", "drop", "t", "type"}, "ffooban");
        this.teamKey = new NamespacedKey(plugin, "team");
        this.dropPerKey = new NamespacedKey(plugin, "drop_per");
        this.dropKey = new NamespacedKey(plugin, "drop");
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

        String teamId = entity.getUniqueId().toString().substring(0, 10);
        PersistentDataContainer container = entity.getPersistentDataContainer();
        container.set(this.teamKey, PersistentDataType.STRING, teamId);
        container.set(this.dropPerKey, PersistentDataType.STRING, this.dropPer);
        container.set(this.dropKey, PersistentDataType.STRING, this.dropType);
        return SkillResult.SUCCESS;
    }
}
