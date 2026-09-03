package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.MythicUtils;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class CrackSoulListener implements Listener {

    private final NamespacedKey crackSoulKey;

    public CrackSoulListener(FFCore plugin) {
        this.crackSoulKey = new NamespacedKey(plugin, "crack_soul");
    }

    @EventHandler
    public void onClick(@NotNull InventoryClickEvent event) {
        if (event.isCancelled()) {
            return;
        }

        ItemStack currentItem = event.getCurrentItem();
        ItemStack cursorItem = event.getCursor();

        if (currentItem != null && currentItem.hasItemMeta()) {
            updateLore(currentItem);
        }
        if (cursorItem != null && cursorItem.hasItemMeta()) {
            updateLore(cursorItem);
        }
    }

    public void updateLore(@NotNull ItemStack item) {
        if (!MythicUtils.isMythicId(item, "FFGGR_Under_Boss_1_LootWeapon2")) {
            return;
        }

        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return;
        }

        PersistentDataContainer container = meta.getPersistentDataContainer();
        String rawCount = container.get(this.crackSoulKey, PersistentDataType.STRING);
        if (rawCount == null) {
            return;
        }

        try {
            double count = Double.parseDouble(rawCount);
            List<Component> lore = meta.lore() == null ? new ArrayList<>() : new ArrayList<>(meta.lore());
            lore.removeIf(component -> PlainTextComponentSerializer.plainText().serialize(component).contains("攻撃可能回数: "));
            lore.add(Component.text("攻撃可能回数: ", NamedTextColor.WHITE)
                    .append(Component.text(String.valueOf(count), NamedTextColor.AQUA, TextDecoration.BOLD)));
            meta.lore(lore);
            item.setItemMeta(meta);
        } catch (NumberFormatException ignored) {
        }
    }
}