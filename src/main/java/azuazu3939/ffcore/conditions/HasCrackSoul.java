package azuazu3939.ffcore.conditions;

import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.MythicUtils;
import io.lumine.mythic.api.adapters.AbstractEntity;
import io.lumine.mythic.api.config.MythicLineConfig;
import io.lumine.mythic.api.skills.conditions.IEntityCondition;
import io.lumine.mythic.bukkit.BukkitAdapter;
import io.lumine.mythic.core.skills.SkillCondition;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

import java.util.HashSet;
import java.util.Set;

public class HasCrackSoul extends SkillCondition implements IEntityCondition {

    private final FFCore plugin;
    private final NamespacedKey crackSoulKey;
    private final Set<Player> cooldownPlayers = new HashSet<>();

    public HasCrackSoul(FFCore plugin, @NotNull MythicLineConfig config) {
        super(config.getLine());
        this.plugin = plugin;
        this.crackSoulKey = new NamespacedKey(plugin, "crack_soul");
    }

    @Override
    public boolean check(AbstractEntity abstractEntity) {
        Entity entity = BukkitAdapter.adapt(abstractEntity);
        if (!(entity instanceof Player player)) {
            return false;
        }

        if (this.cooldownPlayers.contains(player)) {
            return true;
        }

        ItemStack mainHand = player.getInventory().getItemInMainHand();
        if (!MythicUtils.isMythicId(mainHand, "FFGGR_Under_Boss_1_LootWeapon2")) {
            return false;
        }

        ItemMeta meta = mainHand.getItemMeta();
        if (meta == null) {
            return false;
        }

        PersistentDataContainer container = meta.getPersistentDataContainer();
        String rawCount = container.get(this.crackSoulKey, PersistentDataType.STRING);
        if (rawCount == null) {
            return false;
        }

        try {
            double count = Double.parseDouble(rawCount);
            if (count >= 1.0) {
                count -= 1.0;
                container.set(this.crackSoulKey, PersistentDataType.STRING, String.valueOf(count));
                mainHand.setItemMeta(meta);

                this.cooldownPlayers.add(player);
                Bukkit.getScheduler().runTaskLaterAsynchronously(this.plugin, () -> this.cooldownPlayers.remove(player), 2L);
                return true;
            }
        } catch (NumberFormatException ignored) {
        }
        return false;
    }
}