package azuazu3939.ffcore.mechanic;

import io.lumine.xikage.mythicmobs.MythicMobs;
import io.lumine.xikage.mythicmobs.util.jnbt.CompoundTag;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.AttributeModifier.Operation;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

public class FFMythicItems {

    public void ripperC(@NotNull Player player) {
        if (player.getInventory().getChestplate() != null && player.getInventory().getChestplate().hasItemMeta()) {
            ItemStack item = player.getInventory().getChestplate();
            CompoundTag tag = MythicMobs.inst().getVolatileCodeHandler().getItemHandler().getNBTData(item);
            if (tag != null && tag.containsKey("MYTHIC_TYPE")) {
                String string = tag.getString("MYTHIC_TYPE");
                if (string.equals("ripperC")) {
                    AttributeInstance attr = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS);
                    if (attr == null) {
                        return;
                    }
                    for(AttributeModifier modifier : attr.getModifiers()) {
                        if (modifier.getName().equals("ripperC.ArmorToughness")) {
                            attr.removeModifier(modifier);
                        }
                    }
                    attr.addModifier(new AttributeModifier("ripperC.ArmorToughness", (double)40.0F, Operation.ADD_NUMBER));
                }

                if (string.equals("ripperC1")) {
                    AttributeInstance attr = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS);
                    if (attr == null) {
                        return;
                    }
                    for(AttributeModifier modifier : attr.getModifiers()) {
                        if (modifier.getName().equals("ripperC1.ArmorToughness")) {
                            attr.removeModifier(modifier);
                        }
                    }
                    attr.addModifier(new AttributeModifier("ripperC1.ArmorToughness", (double)80.0F, Operation.ADD_NUMBER));
                }

                if (string.equals("ripperC2")) {
                    AttributeInstance attr = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS);
                    if (attr == null) {
                        return;
                    }
                    for(AttributeModifier modifier : attr.getModifiers()) {
                        if (modifier.getName().equals("ripperC2.ArmorToughness")) {
                            attr.removeModifier(modifier);
                        }
                    }
                    attr.addModifier(new AttributeModifier("ripperC2.ArmorToughness", (double)160.0F, Operation.ADD_NUMBER));
                }

                if (string.equals("ripperC3")) {
                    AttributeInstance attr = player.getAttribute(Attribute.GENERIC_ARMOR_TOUGHNESS);
                    if (attr == null) {
                        return;
                    }
                    for(AttributeModifier modifier : attr.getModifiers()) {
                        if (modifier.getName().equals("ripperC3.ArmorToughness")) {
                            attr.removeModifier(modifier);
                        }
                    }
                    attr.addModifier(new AttributeModifier("ripperC3.ArmorToughness", (double)300.0F, Operation.ADD_NUMBER));
                }
            }
        }
    }
}