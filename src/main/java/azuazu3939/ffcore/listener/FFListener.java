package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.mechanic.FFAttribute;
import azuazu3939.ffcore.mechanic.FFHealthScale;
import azuazu3939.ffcore.mechanic.FFMythicItems;
import com.destroystokyo.paper.event.player.PlayerArmorChangeEvent;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.Objective;
import org.jetbrains.annotations.NotNull;

public class FFListener implements Listener {

    private static final String FREE_FIELD_WORLD = "free_field";
    private final FFCore plugin;
    private final FFAttribute attribute;
    private final FFHealthScale healthScale;
    private final FFMythicItems mythicItems;

    public FFListener(FFCore plugin) {
        this.plugin = plugin;
        this.attribute = new FFAttribute(plugin);
        this.healthScale = new FFHealthScale();
        this.mythicItems = new FFMythicItems(plugin);
    }

    @EventHandler
    public void onJoin(@NotNull PlayerJoinEvent event) {
        Player player = event.getPlayer();
        Bukkit.getScheduler().runTaskLater(this.plugin, () -> this.refreshPlayerState(player), 40L);
    }

    @EventHandler
    public void onChangeWorld(@NotNull PlayerChangedWorldEvent event) {
        Player player = event.getPlayer();
        if (this.isInFreeField(player)) {
            this.applyFreeFieldState(player);
            Bukkit.getScheduler().runTaskLater(this.plugin, () -> {
                if (!this.isInFreeField(player)) {
                    return;
                }

                AttributeInstance attr = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
                if (attr != null) {
                    player.setHealth(attr.getValue());
                }
            }, 30L);
        } else if (this.isFreeFieldWorld(event.getFrom())) {
            this.removeFreeFieldState(player);
        }
    }

    public void setActionBar(@NotNull Player player) {
        new BukkitRunnable() {
            @Override
            public void run() {
                if (!player.isOnline() || !isInFreeField(player)) {
                    cancel();
                    return;
                }

                AttributeInstance healthAttr = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
                if (healthAttr == null) {
                    return;
                }

                int maxHealth = (int) healthAttr.getValue();
                int currentHealth = (int) player.getHealth();
                int mana = 0;

                Objective manaObjective = player.getScoreboard().getObjective("mana");
                if (manaObjective != null) {
                    mana = manaObjective.getScore(player.getName()).getScore();
                }

                player.sendActionBar(LegacyComponentSerializer.legacyAmpersand().deserialize("&a体力&f " + currentHealth + "/" + maxHealth + " &bMana&f " + mana));
            }
        }.runTaskTimer(this.plugin, 20L, 40L);
    }

    @EventHandler
    public void onQuit(@NotNull PlayerQuitEvent event) {
        this.removeFreeFieldState(event.getPlayer());
    }

    @EventHandler
    public void onArmorChange(@NotNull PlayerArmorChangeEvent event) {
        Player player = event.getPlayer();
        if (this.isInFreeField(player)) {
            this.attribute.removeArmor(player);
            this.mythicItems.ripperC(player);
        }

    }

    private void refreshPlayerState(@NotNull Player player) {
        if (!player.isOnline()) {
            return;
        }

        if (this.isInFreeField(player)) {
            this.applyFreeFieldState(player);
            return;
        }

        this.removeFreeFieldState(player);
    }

    private void applyFreeFieldState(@NotNull Player player) {
        this.attribute.setAttribute(player);
        this.healthScale.setScale(player);
        this.mythicItems.ripperC(player);
        this.setActionBar(player);
    }

    private void removeFreeFieldState(@NotNull Player player) {
        this.healthScale.removeScale(player);
        this.attribute.removeAttribute(player);
    }

    private boolean isInFreeField(@NotNull Player player) {
        return this.isFreeFieldWorld(player.getWorld());
    }

    private boolean isFreeFieldWorld(@NotNull World world) {
        return FREE_FIELD_WORLD.equalsIgnoreCase(world.getName());
    }
}
