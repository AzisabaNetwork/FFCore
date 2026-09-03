package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.AddTeam;
import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.conditions.HasCrackSoul;
import azuazu3939.ffcore.mechanic.CrackSoul;
import azuazu3939.ffcore.mechanic.Critical;
import azuazu3939.ffcore.mechanic.NoHeal;
import azuazu3939.ffcore.mechanic.WeakSign;
import io.lumine.mythic.api.skills.placeholders.PlaceholderManager;
import io.lumine.mythic.bukkit.BukkitAdapter;
import io.lumine.mythic.bukkit.MythicBukkit;
import io.lumine.mythic.bukkit.events.MythicConditionLoadEvent;
import io.lumine.mythic.bukkit.events.MythicMechanicLoadEvent;
import io.lumine.mythic.bukkit.events.MythicReloadedEvent;
import io.lumine.mythic.core.skills.placeholders.Placeholder;
import io.lumine.mythic.core.skills.SkillExecutor;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.jetbrains.annotations.NotNull;

public class MythicLoadListener implements Listener {

    private final FFCore plugin;

    public MythicLoadListener(FFCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onMechanicLoad(@NotNull MythicMechanicLoadEvent event) {
        String mechanicName = event.getMechanicName();
        SkillExecutor manager = event.getContainer().getManager();
        if (mechanicName.equalsIgnoreCase("addTeam")) {
            event.register(new AddTeam(manager, this.plugin, event.getConfig()));
        } else if (mechanicName.equalsIgnoreCase("noHeal")) {
            event.register(new NoHeal(manager, this.plugin, event.getConfig()));
        } else if (mechanicName.equalsIgnoreCase("weakSign")) {
            event.register(new WeakSign(manager, this.plugin, event.getConfig()));
        } else if (mechanicName.equalsIgnoreCase("critical")) {
            event.register(new Critical(manager, this.plugin, event.getConfig()));
        } else if (mechanicName.equalsIgnoreCase("cracksoul")) {
            event.register(new CrackSoul(manager, this.plugin, event.getConfig()));
        }
    }

    @EventHandler
    public void onConditionLoad(@NotNull MythicConditionLoadEvent event) {
        if (event.getConditionName().equalsIgnoreCase("hasCrackSoul")) {
            event.register(new HasCrackSoul(this.plugin, event.getConfig()));
        }
    }

    @EventHandler
    public void onMythicReload(MythicReloadedEvent event) {
        damageRegister();
    }

    @SuppressWarnings("removal")
    public static void damageRegister() {
        PlaceholderManager manager = MythicBukkit.inst().getPlaceholderManager();
        manager.register("caster.attr.damage", Placeholder.meta((placeholderMeta, s) -> {
            Entity entity = BukkitAdapter.adapt(placeholderMeta.getCaster().getEntity());
            if (entity instanceof LivingEntity living) {
                AttributeInstance attr = living.getAttribute(Attribute.GENERIC_ATTACK_DAMAGE);
                return attr == null ? "0.0" : String.valueOf((int)attr.getValue());
            } else {
                return "0.0";
            }
        }));
    }
}