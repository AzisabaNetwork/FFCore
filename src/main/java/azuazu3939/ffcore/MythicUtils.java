package azuazu3939.ffcore;

import io.lumine.xikage.mythicmobs.MythicMobs;
import io.lumine.xikage.mythicmobs.util.jnbt.CompoundTag;
import net.minecraft.server.v1_15_R1.NBTTagCompound;
import org.bukkit.craftbukkit.v1_15_R1.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MythicUtils {

    @Contract("null -> false")
    public static boolean isMythicItem(ItemStack item) {
        if (item != null && item.hasItemMeta() && item.getItemMeta() != null) {
            CompoundTag tag = MythicMobs.inst().getVolatileCodeHandler().getItemHandler().getNBTData(item);
            return tag != null && tag.containsKey("MYTHIC_TYPE");
        } else {
            return false;
        }
    }

    @Contract("null -> null")
    public static @Nullable ItemStack getMythicItem(String s) {
        return MythicMobs.inst().getItemManager().getItem(s).isPresent() ? MythicMobs.inst().getItemManager().getItemStack(s) : null;
    }

    @Contract("null, _ -> null")
    public static @Nullable String getStringTag(@Nullable ItemStack stack, @NotNull String key) {
        if (stack != null && !stack.getType().isAir()) {
            NBTTagCompound tag = CraftItemStack.asNMSCopy(stack).getTag();
            return tag == null ? null : tag.getString(key);
        } else {
            return null;
        }
    }

    @Contract("null -> null")
    public static String getMythicID(ItemStack item) {
        if (item != null && item.hasItemMeta() && item.getItemMeta() != null) {
            String s = getStringTag(item, "MYTHIC_TYPE");
            return s == null ? null : s;
        } else {
            return null;
        }
    }
}
