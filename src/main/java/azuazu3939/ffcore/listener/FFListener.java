package azuazu3939.ffcore.listener;

import azuazu3939.ffcore.FFCore;
import azuazu3939.ffcore.mechanic.FFAttribute;
import azuazu3939.ffcore.mechanic.FFHealthScale;
import azuazu3939.ffcore.mechanic.FFMythicItems;
import com.destroystokyo.paper.event.player.PlayerArmorChangeEvent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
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
import org.bukkit.scoreboard.Scoreboard;
import org.jetbrains.annotations.NotNull;

public class FFListener implements Listener {

    private static final String FREE_FIELD_WORLD = "free_field";
    private final FFCore core;
    private final FFAttribute attribute = new FFAttribute();
    private final FFHealthScale healthScale = new FFHealthScale();
    private final FFMythicItems mythicItems = new FFMythicItems();

    public FFListener(FFCore core) {
        this.core = core;
    }

    @EventHandler
    public void onJoin(@NotNull PlayerJoinEvent event) {
        Player player = event.getPlayer();
        Bukkit.getScheduler().runTaskLater(this.core, () -> this.refreshPlayerState(player), 40L);
    }

    @EventHandler
    public void onChangeWorld(@NotNull PlayerChangedWorldEvent event) {
        Player player = event.getPlayer();
        if (this.isInFreeField(player)) {
            this.applyFreeFieldState(player);
            Bukkit.getScheduler().runTaskLater(this.core, () -> {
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

    public void setActionBar(final @NotNull Player player) {
        (new BukkitRunnable() {
            public void run() {
                if (player.isOnline() && FFListener.this.isInFreeField(player)) {
                    AttributeInstance attr = player.getAttribute(Attribute.GENERIC_MAX_HEALTH);
                    if (attr != null) {
                        int hp = (int)attr.getValue();
                        int mana = 0;
                        Objective objective = player.getScoreboard().getObjective("mana");
                        if (objective != null) {
                            Scoreboard scoreboard = objective.getScoreboard();
                            if (scoreboard != null) {
                                for(String name : scoreboard.getEntries()) {
                                    if (name.equals(player.getName())) {
                                        mana = objective.getScore(name).getScore();
                                    }
                                }

                                player.sendActionBar(ChatColor.translateAlternateColorCodes('&', "&a体力&f " + (int)player.getHealth() + "/" + hp + " &bMana&f " + mana));
                            }
                        }
                    }
                } else {
                    this.cancel();
                }
            }
        }).runTaskTimer(this.core, 20L, 40L);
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
