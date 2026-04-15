package azuazu3939.ffcore.mechanic;

import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.AttributeModifier.Operation;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class FFAttribute {

    private static final String MAX_HEALTH_MODIFIER = "free_field.MaxHealth";
    private static final String[] RIPPER_C_TOUGHNESS_MODIFIERS = new String[] {
            "ripperC.ArmorToughness",
            "ripperC1.ArmorToughness",
            "ripperC2.ArmorToughness",
            "ripperC3.ArmorToughness"
    };

    public void setAttribute(@NotNull Player player) {
        AttributeInstance attr = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (attr != null) {
            this.removeModifierByName(attr, MAX_HEALTH_MODIFIER);
            attr.addModifier(new AttributeModifier(MAX_HEALTH_MODIFIER, (double)3.0F, Operation.ADD_SCALAR));
        }
    }

    public void removeAttribute(@NotNull Player player) {
        AttributeInstance attr = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
        if (attr != null) {
            this.removeModifierByName(attr, MAX_HEALTH_MODIFIER);
            AttributeInstance attr1 = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS);
            if (attr1 != null) {
                this.removeRipperCArmorToughness(attr1);
            }
        }
    }

    public void removeArmor(@NotNull Player player) {
        AttributeInstance attr1 = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS);
        if (attr1 != null) {
            this.removeRipperCArmorToughness(attr1);
        }
    }

    private void removeRipperCArmorToughness(@NotNull AttributeInstance attribute) {
        for (String modifierName : RIPPER_C_TOUGHNESS_MODIFIERS) {
            this.removeModifierByName(attribute, modifierName);
        }
    }

    private void removeModifierByName(@NotNull AttributeInstance attribute, @NotNull String modifierName) {
        for (AttributeModifier modifier : attribute.getModifiers()) {
            if (modifierName.equals(modifier.getName())) {
                attribute.removeModifier(modifier);
            }
        }
    }
}
