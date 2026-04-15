package azuazu3939.ffcore.mechanic;

import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.MythicUtils;
import io.lumine.xikage.mythicmobs.adapters.AbstractEntity;
import io.lumine.xikage.mythicmobs.adapters.bukkit.BukkitAdapter;
import io.lumine.xikage.mythicmobs.io.MythicLineConfig;
import io.lumine.xikage.mythicmobs.skills.ITargetedEntitySkill;
import io.lumine.xikage.mythicmobs.skills.SkillMechanic;
import io.lumine.xikage.mythicmobs.skills.SkillMetadata;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class CrackSoul extends SkillMechanic implements ITargetedEntitySkill {

    private final FFCore core;

    public CrackSoul(FFCore core, MythicLineConfig mlc) {
        super(mlc.getLine(), mlc);
        this.core = core;
    }

    public boolean castAtEntity(SkillMetadata skillMetadata, AbstractEntity abstractEntity) {
        if (abstractEntity == null) {
            Bukkit.getLogger().warning("Caster is null。need reload MythicMobs");
            return false;
        } else {
            Entity entity = BukkitAdapter.adapt(abstractEntity);
            if (entity == null) {
                return false;
            } else if (entity instanceof Player) {
                Player p = (Player)entity;
                ItemStack main = p.getInventory().getItemInMainHand();
                ItemStack off = p.getInventory().getItemInOffHand();
                if (MythicUtils.isMythicItem(main) && MythicUtils.getMythicID(main).equalsIgnoreCase("FFGGR_Under_クラック")) {
                    if (MythicUtils.isMythicItem(off) && MythicUtils.getMythicID(off).equalsIgnoreCase("FFGGR_Under_Boss_1_LootWeapon2")) {
                        ItemMeta meta = off.getItemMeta();
                        PersistentDataContainer pc = meta.getPersistentDataContainer();
                        NamespacedKey key = new NamespacedKey(this.core, "crack_soul");
                        double count = main.getAmount() * 20;
                        p.sendMessage("+" + count + "回の攻撃をスタックしました。");
                        if (pc.has(key, PersistentDataType.STRING)) {
                            String s = pc.get(key, PersistentDataType.STRING);
                            if (s == null) {
                                return false;
                            }
                            count += Double.parseDouble(s);
                        }
                        p.sendMessage("合計 " + count + "回分");
                        pc.set(key, PersistentDataType.STRING, String.valueOf(count));
                        off.setItemMeta(meta);
                        return true;
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
    }
}