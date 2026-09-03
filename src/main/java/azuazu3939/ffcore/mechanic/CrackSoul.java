package azuazu3939.ffcore.mechanic;

import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.MythicUtils;
import io.lumine.mythic.api.adapters.AbstractEntity;
import io.lumine.mythic.api.config.MythicLineConfig;
import io.lumine.mythic.api.skills.ITargetedEntitySkill;
import io.lumine.mythic.api.skills.SkillMetadata;
import io.lumine.mythic.api.skills.SkillResult;
import io.lumine.mythic.bukkit.BukkitAdapter;
import io.lumine.mythic.core.skills.SkillExecutor;
import io.lumine.mythic.core.skills.SkillMechanic;
import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;
import org.jetbrains.annotations.NotNull;

public class CrackSoul extends SkillMechanic implements ITargetedEntitySkill {

    private final FFCore plugin;
    private final NamespacedKey crackSoulKey;

    public CrackSoul(SkillExecutor manager, FFCore plugin, @NotNull MythicLineConfig config) {
        super(manager, null, config.getLine(), config);
        this.plugin = plugin;
        this.crackSoulKey = new NamespacedKey(plugin, "crack_soul");
    }

    @Override
    public SkillResult castAtEntity(SkillMetadata skillMetadata, AbstractEntity target) {
        if (target == null) {
            this.plugin.getLogger().warning("Caster is null。need reload MythicMobs");
            return SkillResult.INVALID_TARGET;
        }

        Entity entity = BukkitAdapter.adapt(target);
        if (!(entity instanceof Player player)) {
            return SkillResult.INVALID_TARGET;
        }

        ItemStack mainHand = player.getInventory().getItemInMainHand();
        ItemStack offHand = player.getInventory().getItemInOffHand();
        if (!MythicUtils.isMythicId(mainHand, "FFGGR_Under_クラック") || !MythicUtils.isMythicId(offHand, "FFGGR_Under_Boss_1_LootWeapon2")) {
            return SkillResult.CONDITION_FAILED;
        }

        ItemMeta meta = offHand.getItemMeta();
        if (meta == null) {
            return SkillResult.CONDITION_FAILED;
        }

        PersistentDataContainer container = meta.getPersistentDataContainer();
        double count = mainHand.getAmount() * 20.0;
        player.sendMessage(Component.text("+" + count + "回の攻撃をスタックしました。"));

        String stored = container.get(this.crackSoulKey, PersistentDataType.STRING);
        if (stored != null) {
            count += Double.parseDouble(stored);
        }

        player.sendMessage(Component.text("合計 " + count + "回分"));
        container.set(this.crackSoulKey, PersistentDataType.STRING, String.valueOf(count));
        offHand.setItemMeta(meta);
        return SkillResult.SUCCESS;
    }
}