package azuazu3939.ffcore.mechanic;

import azuazu3939.ffcore.FFCore;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.AttributeModifier.Operation;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class FFAttribute {

    private final NamespacedKey maxHealthKey;
    private final NamespacedKey ripperToughnessKey;

    public FFAttribute(@NotNull FFCore plugin) {
        this.maxHealthKey = new NamespacedKey(plugin, "free_field_max_health");
        this.ripperToughnessKey = new NamespacedKey(plugin, "ripper_armor_toughness");
    }

    public void setAttribute(@NotNull Player player) {
        AttributeInstance healthAttr = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (healthAttr != null) {
            healthAttr.removeModifier(this.maxHealthKey);
            healthAttr.addModifier(new AttributeModifier(this.maxHealthKey, 3.0, Operation.ADD_SCALAR));
        }
    }

    public void removeAttribute(@NotNull Player player) {
        AttributeInstance healthAttr = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (healthAttr != null) {
            healthAttr.removeModifier(this.maxHealthKey);
        }
        removeArmor(player);
    }

    public void removeArmor(@NotNull Player player) {
        AttributeInstance toughnessAttr = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS);
        if (toughnessAttr != null) {
            toughnessAttr.removeModifier(this.ripperToughnessKey);
        }
    }
}
