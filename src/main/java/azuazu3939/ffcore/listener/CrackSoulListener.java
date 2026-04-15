package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.MythicUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

public class CrackSoulListener implements Listener {

    private final FFCore core;

    public CrackSoulListener(FFCore core) {
        this.core = core;
    }

    @EventHandler
    public void onClick(@NotNull InventoryClickEvent e) {
        if (!e.isCancelled()) {
            ItemStack item = e.getCurrentItem();
            ItemStack stack = e.getCursor();
            if (item != null && item.hasItemMeta()) {
                this.setLore(item);
            }

            if (stack != null && stack.hasItemMeta()) {
                this.setLore(stack);
            }

        }
    }

    public void setLore(@NotNull ItemStack item) {
        if (MythicUtils.isMythicItem(item) && MythicUtils.getMythicID(item).equalsIgnoreCase("FFGGR_Under_Boss_1_LootWeapon2")) {
            ItemMeta meta = item.getItemMeta();
            PersistentDataContainer pc = meta.getPersistentDataContainer();
            NamespacedKey key = new NamespacedKey(this.core, "crack_soul");
            if (pc.has(key, PersistentDataType.STRING)) {
                String s = pc.get(key, PersistentDataType.STRING);
                if (s != null) {
                    double d = Double.parseDouble(s);
                    List<String> list = new ArrayList<>();
                    if (meta.hasLore()) {
                        list = meta.getLore();
                    }

                    List<String> removeList = new ArrayList<>();

                    for(String string : Objects.requireNonNull(list)) {
                        if (string != null && string.contains("攻撃可能回数: ")) {
                            removeList.add(string);
                        }
                    }

                    list.removeAll(removeList);
                    list.add(list.size(), ChatColor.WHITE + "攻撃可能回数: " + ChatColor.AQUA + ChatColor.BOLD + d);
                    meta.setLore(list);
                    item.setItemMeta(meta);
                }
            }
        }
    }
}