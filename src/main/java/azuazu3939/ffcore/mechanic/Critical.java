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
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;

public class Critical extends SkillMechanic implements ITargetedEntitySkill {

    private final FFCore core;
    public static final Set<LivingEntity> critical = new HashSet();

    public Critical(FFCore core, MythicLineConfig mlc) {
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
            } else if (entity instanceof LivingEntity) {
                LivingEntity living = (LivingEntity)entity;
                if (critical.contains(living)) {
                    return true;
                } else {
                    critical.add(living);
                    Bukkit.getScheduler().runTaskLaterAsynchronously(this.core, () -> critical.remove(living), 1200L);
                    return true;
                }
            } else {
                return false;
            }
        }
    }
}