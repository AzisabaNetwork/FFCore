package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.mechanic.WeakSign;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.jetbrains.annotations.NotNull;

public class WeakSignListener implements Listener {

    @EventHandler
    public void onMark(@NotNull EntityDamageByEntityEvent event) {
        if (event.isCancelled() || event.getEntity() instanceof Player || !(event.getDamager() instanceof Player)) {
            return;
        }

        if (WeakSign.MARKED_ENTITIES.contains(event.getEntity())) {
            event.setDamage(event.getDamage() * 1.2);
        }
    }
}