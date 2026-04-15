package azuazu3939.ffcore.conditions;

import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.MythicUtils;
import io.lumine.xikage.mythicmobs.adapters.AbstractEntity;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import io.lumine.xikage.mythicmobs.io.MythicLineConfig;
import io.lumine.xikage.mythicmobs.skills.SkillCondition;
import io.lumine.xikage.mythicmobs.skills.conditions.IEntityCondition;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

public class HasCrackSoul extends SkillCondition implements IEntityCondition {

    private final FFCore core;
    private final Set<Player> ctSet = new HashSet();

    public HasCrackSoul(FFCore core, @NotNull MythicLineConfig mlc) {
        super(mlc.getLine());
        this.core = core;
    }

    public boolean check(AbstractEntity abstractEntity) {
        if (BukkitAdapter.adapt(abstractEntity) instanceof Player) {
            Player p = (Player)BukkitAdapter.adapt(abstractEntity);
            if (this.ctSet.contains(p)) {
                return true;
            }

            ItemStack item = p.getInventory().getItemInMainHand();
            if (!MythicUtils.isMythicItem(item) || !MythicUtils.getMythicID(item).equalsIgnoreCase("FFGGR_Under_Boss_1_LootWeapon2")) {
                return false;
            }

            ItemMeta meta = item.getItemMeta();
            PersistentDataContainer pc = meta.getPersistentDataContainer();
            NamespacedKey key = new NamespacedKey(this.core, "crack_soul");
            if (!pc.has(key, PersistentDataType.STRING)) {
                return false;
            }

            String s = pc.get(key, PersistentDataType.STRING);
            if (s == null) {
                return false;
            }

            double count = Double.parseDouble(s);
            if (count >= (double)1.0F) {
                --count;
                pc.set(key, PersistentDataType.STRING, String.valueOf(count));
                item.setItemMeta(meta);
                this.ctSet.add(p);
                Bukkit.getScheduler().runTaskLaterAsynchronously(this.core, () -> this.ctSet.remove(p), 2L);
                return true;
            }
        }
        return false;
    }
}