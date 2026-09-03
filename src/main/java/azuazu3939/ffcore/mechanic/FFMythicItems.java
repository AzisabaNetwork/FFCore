package azuazu3939.ffcore.mechanic;

import azuazu3939.ffcore.MythicUtils;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.AttributeModifier.Operation;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

public class FFMythicItems {

    private final NamespacedKey ripperToughnessKey;
    private static final Map<String, Double> RIPPER_MODIFIERS = Map.of(
            "ripperC", 40.0,
            "ripperC1", 80.0,
            "ripperC2", 160.0,
            "ripperC3", 300.0
    );

    public FFMythicItems(@NotNull Plugin plugin) {
        this.ripperToughnessKey = new NamespacedKey(plugin, "ripper_armor_toughness");
    }

    public void ripperC(@NotNull Player player) {
        ItemStack chestplate = player.getInventory().getChestplate();
        String mythicId = MythicUtils.getMythicID(chestplate);
        if (mythicId == null) {
            return;
        }

        Double toughnessValue = RIPPER_MODIFIERS.get(mythicId);
        if (toughnessValue == null) {
            return;
        }

        AttributeInstance attr = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS);
        if (attr == null) {
            return;
        }

        AttributeModifier existing = attr.getModifier(this.ripperToughnessKey);
        if (existing != null) {
            attr.removeModifier(existing);
        }

        AttributeModifier modifier = new AttributeModifier(
                this.ripperToughnessKey,
                toughnessValue,
                Operation.ADD_NUMBER,
                EquipmentSlotGroup.CHEST
        );
        attr.addModifier(modifier);
    }
}