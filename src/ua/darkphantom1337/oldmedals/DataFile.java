/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.oldmedals;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class DataFile {

	private FileConfiguration datafileconf;
	private Main plugin;
	private File file;
	private String filename;
	private String pluginname;

	public DataFile(Main plugin, String filename) {
		this.plugin = plugin;
		this.filename = filename;
		this.pluginname = plugin.getName();
		setupDataFile();
		if (getDataFile().isSet(pluginname))
			saveDataFile();
		else
			firstFill();
	}

	private void setupDataFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), filename);
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		datafileconf = YamlConfiguration.loadConfiguration(file);
	}

	public FileConfiguration getDataFile() {
		return datafileconf;
	}

	public void saveDataFile() {
		try {
			datafileconf.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadDataFile() {
		new YamlConfiguration();
		datafileconf = YamlConfiguration.loadConfiguration(file);
	}

	public void firstFill() {
		getDataFile().set(pluginname, " File: " + filename + " || Author: DarkPhantom1337");
		saveDataFile();
	}

	public Boolean isSet(UUID id) {
		return getDataFile().isSet(id + ".Medals");
	}

	public void setMedals(UUID id, List<String> medals) {
		getDataFile().set(id + ".Medals", medals);
		saveDataFile();
	}
	
	public List<String> getMedals(UUID id) {
		return getDataFile().getStringList(id + ".Medals");
	}
	
	public void addMedals(UUID id, String medalid) {
		List<String> medals = getMedals(id);
		medals.add(medalid);
		setMedals(id, medals);
	}
	
	public void remMedals(UUID id, String medalid) {
		List<String> medals = getMedals(id);
		medals.remove(medalid);
		setMedals(id, medals);
	}
}
