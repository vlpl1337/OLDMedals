package ua.darkphantom1337.oldmedals;

import java.util.HashMap;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
	
	public ConfigFile cfg;
	public DataFile data;
	public MedalsGUI gui;
	
	public HashMap<UUID, Player> last_opened_gui = new HashMap<UUID, Player>();
	
	public void onEnable() {
		try {
			cfg = new ConfigFile(this, "config.yml");
			data = new DataFile(this, "player-data.yml");
			gui = new MedalsGUI(this);
			Bukkit.getPluginManager().registerEvents(gui, this);
			getCommand("medals").setExecutor(new MedalsCMD(this));
			Bukkit.getConsoleSender().sendMessage(
					"§a[§eOLDMedals§a] §f-> §aPlugin succesfully enabled! // by Darkphantom1337, 2020++");
		} catch (Exception e) {
			Bukkit.getConsoleSender()
					.sendMessage("§c[§eOLDMedals§c] §f-> §cError in enabling plugin! Plugin disabled!\nError:"
							+ e.getLocalizedMessage());
			this.setEnabled(false);
		}
	}

	public void onDisable() {
		Bukkit.getConsoleSender()
				.sendMessage("§c[§eOLDMedals§c] §f-> §cPlugin succesfully disabled! // by Darkphantom1337, 2020");
	}
	
	

}
