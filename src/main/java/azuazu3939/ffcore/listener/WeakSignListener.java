package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.mechanic.WeakSign;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.jetbrains.annotations.NotNull;

public class WeakSignListener implements Listener {

    @EventHandler
    public void onMark(@NotNull EntityDamageByEntityEvent e) {
        if (!e.isCancelled()) {
            if (!(e.getEntity() instanceof Player) && e.getDamager() instanceof Player) {
                Entity entity = e.getEntity();
                if (WeakSign.mark.contains(entity)) {
                    e.setDamage(e.getDamage() * 1.2);
                }
            }
        }
    }
}