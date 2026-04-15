package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.AddTeam;
import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.conditions.HasCrackSoul;
import azuazu3939.ffcore.mechanic.CrackSoul;
import azuazu3939.ffcore.mechanic.Critical;
import azuazu3939.ffcore.mechanic.NoHeal;
import azuazu3939.ffcore.mechanic.WeakSign;
import io.lumine.xikage.mythicmobs.MythicMobs;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import io.lumine.xikage.mythicmobs.api.bukkit.events.MythicConditionLoadEvent;
import io.lumine.xikage.mythicmobs.api.bukkit.events.MythicMechanicLoadEvent;
import io.lumine.xikage.mythicmobs.api.bukkit.events.MythicReloadedEvent;
import io.lumine.xikage.mythicmobs.skills.placeholders.Placeholder;
import io.lumine.xikage.mythicmobs.skills.placeholders.PlaceholderManager;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.jetbrains.annotations.NotNull;

public class MythicLoadListener implements Listener {

    private final FFCore core;

    public MythicLoadListener(FFCore core) {
        this.core = core;
    }

    @EventHandler
    public void onLoad(@NotNull MythicMechanicLoadEvent event) {
        String s = event.getMechanicName();
        if (s.equalsIgnoreCase("addTeam")) {
            event.register(new AddTeam(this.core, event.getConfig()));
        } else if (s.equalsIgnoreCase("noHeal")) {
            event.register(new NoHeal(this.core, event.getConfig()));
        } else if (s.equalsIgnoreCase("weakSign")) {
            event.register(new WeakSign(this.core, event.getConfig()));
        } else if (s.equalsIgnoreCase("critical")) {
            event.register(new Critical(this.core, event.getConfig()));
        } else if (s.equalsIgnoreCase("cracksoul")) {
            event.register(new CrackSoul(this.core, event.getConfig()));
        }

    }

    @EventHandler
    public void onLoad(@NotNull MythicConditionLoadEvent e) {
        String s = e.getConditionName();
        if (s.equalsIgnoreCase("hasCrackSoul")) {
            e.register(new HasCrackSoul(this.core, e.getConfig()));
        }
    }

    @EventHandler
    public void onLoad(MythicReloadedEvent e) {
        damageRegister();
    }

    public static void damageRegister() {
        PlaceholderManager manager = MythicMobs.inst().getPlaceholderManager();
        manager.register("caster.attr.damage", Placeholder.meta((placeholderMeta, s) -> {
            Entity entity = BukkitAdapter.adapt(placeholderMeta.getCaster().getEntity());
            if (entity instanceof LivingEntity) {
                LivingEntity living = (LivingEntity)entity;
                AttributeInstance attr = living.getAttribute(Attribute.GENERIC_ATTACK_DAMAGE);
                return attr == null ? "0.0" : String.valueOf((int)attr.getValue());
            } else {
                return "0.0";
            }
        }));
    }
}