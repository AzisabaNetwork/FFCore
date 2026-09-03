package azuazu3939.ffcore.mechanic;

import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class FFHealthScale {

    public void setScale(@NotNull Player player) {
        player.setHealthScaled(true);
        AttributeInstance attr = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (attr != null) {
            player.setHealthScale(attr.getValue() / 4.0);
        }
    }

    public void removeScale(@NotNull Player player) {
        player.setHealthScaled(false);
    }
}