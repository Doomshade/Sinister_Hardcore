package cz.sinister.hardcore;

import com.sucy.skill.api.event.PlayerLevelUpEvent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPlugin;

import java.text.MessageFormat;
import java.util.logging.Level;

/**
 * @author Jakub Šmrha
 * @version 0.1
 * @since 26.12.2025
 */
public class HardcorePlugin extends JavaPlugin implements Listener {
    private Config config = new Config();

    private void readConfig() {
        config = new Config();

        final ConfigurationSection deathMessageConfigSection = getConfig().getConfigurationSection("death-message");

        final Config.DeathMessageSection deathMessageSection = new Config.DeathMessageSection();
        deathMessageSection.setEnabled(deathMessageConfigSection.getBoolean("enabled", false));
        deathMessageSection.setDeathByMobMessage(deathMessageConfigSection.getString("death-by-mob-message", ""));
        deathMessageSection.setDeathByPlayerMessage(deathMessageConfigSection.getString("death-by-player-message", ""));
        deathMessageSection.setDeathByFallDamageMessage(deathMessageConfigSection.getString("death-by-fall-damage-message", ""));
        deathMessageSection.setDeathByEnviornmentMessage(deathMessageConfigSection.getString("death-by-environment-message", ""));

        final ConfigurationSection maxLevelMessageConfigSection = getConfig().getConfigurationSection("max-level-message");

        final Config.MaxLevelMessageSection maxLevelMessageSection = new Config.MaxLevelMessageSection();
        maxLevelMessageSection.setEnabled(maxLevelMessageConfigSection.getBoolean("enabled", false));
        maxLevelMessageSection.setMaxLevel(maxLevelMessageConfigSection.getInt("max-level", 0));
        maxLevelMessageSection.setMessage(maxLevelMessageConfigSection.getString("message", ""));

        config.setDeathMessageSection(deathMessageSection);
        config.setMaxLevelMessageSection(maxLevelMessageSection);
    }

    private void sendMessage(CommandSender sender, ChatColor color, String message) {
        final PluginDescriptionFile description = getDescription();
        final String pluginName = description.getName();
        final String version = description.getVersion();
        sender.sendMessage(MessageFormat.format("[{0} {1}]: {2}{3}", pluginName, version, color, message));
    }

    private void sendSuccessMessage(CommandSender sender, String message) {
        sendMessage(sender, ChatColor.GREEN, message);
    }

    private void sendErrorMessage(CommandSender sender, String message) {
        sendMessage(sender, ChatColor.RED, message);
    }

    private void printHelp(CommandSender sender, String label) {
        sendMessage(sender, ChatColor.RESET, "");
        sender.sendMessage(MessageFormat.format("/{0} help - prints this help message", label));
        sender.sendMessage(MessageFormat.format("/{0} reload - reloads config", label));
        sender.sendMessage(MessageFormat.format("/{0} enable <player> - enables hardcore for a player", label));
        sender.sendMessage(MessageFormat.format("/{0} disable <player> - disables hardcore for a player", label));
        sender.sendMessage(MessageFormat.format("/{0} disable-permanent <player> - permanently disables hardcore for a player (overrides enabled)", label));
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            printHelp(sender, label);
            return true;
        }

        switch (args[0]) {
            case "help":
                printHelp(sender, label);
                return true;
            case "reload":
                try {
                    reloadConfig();
                    sendSuccessMessage(sender, "Config reloaded successfully");
                } catch (Exception e) {
                    sendErrorMessage(sender, "Failed to reload config. Check console for more information.");
                    getLogger().log(Level.SEVERE, e.getMessage());
                }
                return true;
            case "enable":
                if (args.length != 2) {
                    sendErrorMessage(sender, "You must specify player name");
                    printHelp(sender, label);
                    return true;
                }
                final Player player = Bukkit.getPlayerExact(args[1]);
                player.addAttachment()

                reloadConfig();
                getConfig().getConfigurationSection("drop-random-loot-on-death").set("enabled", true);
                saveConfig();
                return true;
            case "disable":
                reloadConfig();
                getConfig().getConfigurationSection("drop-random-loot-on-death").set("enabled", false);
                saveConfig();
                return true;
        }

        return super.onCommand(sender, command, label, args);
    }

    @Override
    public void reloadConfig() {
        super.saveDefaultConfig();
        super.reloadConfig();
        readConfig();
    }

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    @Override
    public void onDisable() {
        HandlerList.unregisterAll((Listener) this);
    }

    @EventHandler
    public void onLevelUp(PlayerLevelUpEvent e) {

    }
}
