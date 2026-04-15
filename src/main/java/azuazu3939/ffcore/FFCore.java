package azuazu3939.ffcore;

import azuazu3939.ffcore.commands.FFArmors;
import azuazu3939.ffcore.commands.FFCommand;
import azuazu3939.ffcore.listener.CrackSoulListener;
import azuazu3939.ffcore.listener.CriticalListener;
import azuazu3939.ffcore.listener.FFGGRListener;
import azuazu3939.ffcore.listener.FFListener;
import azuazu3939.ffcore.listener.HealthRegenListener;
import azuazu3939.ffcore.listener.MasterWeaponListener;
import azuazu3939.ffcore.listener.MythicLoadListener;
import azuazu3939.ffcore.listener.MythicMobsListener;
import azuazu3939.ffcore.listener.NoHealthListener;
import azuazu3939.ffcore.listener.RevengeListener;
import azuazu3939.ffcore.listener.WeakSignListener;
import java.util.Objects;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class FFCore extends JavaPlugin {

    private static FFCore core;

    public FFCore() {
        core = this;
    }

    public static FFCore inst() {
        return core;
    }

    public void onEnable() {
        PluginManager pm = this.getServer().getPluginManager();
        pm.registerEvents(new FFListener(this), this);
        pm.registerEvents(new MythicMobsListener(this), this);
        pm.registerEvents(new MythicLoadListener(this), this);
        pm.registerEvents(new NoHealthListener(this), this);
        pm.registerEvents(new MasterWeaponListener(this), this);
        pm.registerEvents(new FFGGRListener(), this);
        pm.registerEvents(new WeakSignListener(), this);
        pm.registerEvents(new RevengeListener(), this);
        pm.registerEvents(new CriticalListener(), this);
        pm.registerEvents(new CrackSoulListener(this), this);
        pm.registerEvents(new HealthRegenListener(), this);
        Objects.requireNonNull(this.getCommand("Scale")).setExecutor(new FFCommand());
        Objects.requireNonNull(this.getCommand("Armors")).setExecutor(new FFArmors());
        MythicLoadListener.damageRegister();
    }
}