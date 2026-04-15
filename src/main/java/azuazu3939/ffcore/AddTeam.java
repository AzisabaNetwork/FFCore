package azuazu3939.ffcore;

import io.lumine.xikage.mythicmobs.adapters.AbstractEntity;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import io.lumine.xikage.mythicmobs.io.MythicLineConfig;
import io.lumine.xikage.mythicmobs.skills.ITargetedEntitySkill;
import io.lumine.xikage.mythicmobs.skills.SkillMechanic;
import io.lumine.xikage.mythicmobs.skills.SkillMetadata;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

public class AddTeam extends SkillMechanic implements ITargetedEntitySkill {

    private final FFCore core;
    private final String get;
    private final String drop;

    public AddTeam(FFCore core, @NotNull MythicLineConfig mlc) {
        super(mlc.getLine(), mlc);
        this.core = core;
        this.get = mlc.getString(new String[]{"a", "v", "amount", "value"}, "400000", new String[0]);
        this.drop = mlc.getString(new String[]{"d", "drop", "t", "type"}, "ffooban", new String[0]);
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
                String s = entity.getUniqueId().toString().substring(0, 10);
                NamespacedKey key = new NamespacedKey(this.core, "team");
                entity.getPersistentDataContainer().set(key, PersistentDataType.STRING, s);
                NamespacedKey key2 = new NamespacedKey(this.core, "drop_per");
                entity.getPersistentDataContainer().set(key2, PersistentDataType.STRING, this.get);
                NamespacedKey key3 = new NamespacedKey(this.core, "drop");
                entity.getPersistentDataContainer().set(key3, PersistentDataType.STRING, this.drop);
                return true;
            }
        }
    }
}
