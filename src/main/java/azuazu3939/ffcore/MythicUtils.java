package azuazu3939.ffcore;

import io.lumine.mythic.bukkit.MythicBukkit;
import io.lumine.mythic.core.items.MythicItem;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class MythicUtils {

    @Contract("null -> false")
    public static boolean isMythicItem(@Nullable ItemStack item) {
        if (item == null || item.getType().isAir()) {
            return false;
        }
        return MythicBukkit.inst().getItemManager().isMythicItem(item);
    }

    public static Optional<MythicItem> getMythicItem(@Nullable String mmid) {
        if (mmid == null || mmid.isEmpty()) {
            return Optional.empty();
        }
        try {
            MythicBukkit inst = MythicBukkit.inst();
            if (inst == null) {
                return Optional.empty();
            }
            return inst.getItemManager().getItem(mmid);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Contract("null -> null")
    public static @Nullable String getMythicID(@Nullable ItemStack item) {
        if (item == null || item.getType().isAir()) {
            return null;
        }
        return MythicBukkit.inst().getItemManager().getMythicTypeFromItem(item);
    }

    @Contract("null, _ -> false")
    public static boolean isMythicId(@Nullable ItemStack item, @Nullable String mythicId) {
        if (mythicId == null || item == null || item.getType().isAir()) {
            return false;
        }
        return mythicId.equalsIgnoreCase(getMythicID(item));
    }
}