package azuazu3939.ffcore.mechanic;

import azuazu3939.ffcore.FFCore;
import io.lumine.xikage.mythicmobs.adapters.AbstractEntity;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import io.lumine.xikage.mythicmobs.io.MythicLineConfig;
import io.lumine.xikage.mythicmobs.skills.ITargetedEntitySkill;
import io.lumine.xikage.mythicmobs.skills.SkillMechanic;
import io.lumine.xikage.mythicmobs.skills.SkillMetadata;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class NoHeal extends SkillMechanic implements ITargetedEntitySkill {

    private final FFCore core;
    private final Integer level;

    public NoHeal(FFCore core, MythicLineConfig mlc) {
        super(mlc.getLine(), mlc);
        this.core = core;
        this.level = mlc.getInteger(new String[]{"l", "level", "Level"}, 0);
    }

    public boolean castAtEntity(SkillMetadata skillMetadata, AbstractEntity abstractEntity) {
        if (abstractEntity == null) {
            Bukkit.getLogger().warning("Casterがnullです。MythicMobsをリロードしてください。");
            return false;
        } else {
            Entity entity = BukkitAdapter.adapt(abstractEntity);
            if (entity == null) {
                return false;
            } else {
                PersistentDataContainer pd = entity.getPersistentDataContainer();
                NamespacedKey key = new NamespacedKey(this.core, "no_heal");
                pd.set(key, PersistentDataType.STRING, String.valueOf(this.level));
                return true;
            }
        }
    }
}