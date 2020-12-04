/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.oldmedals;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

public class ConfigFile {

	private FileConfiguration filecfg;
	private Main plugin;
	private File file;
	private String filename;
	private String pluginname;
	public List<Integer> slots = Arrays.asList(4, 19, 21, 23, 25, 49);

	public ConfigFile(Main plugin, String filename) {
		this.plugin = plugin;
		this.filename = filename;
		this.pluginname = plugin.getName();
		setupCfgFile();
		if (getCfgFile().isSet(pluginname))
			saveCfgFile();
		else
			firstFill();
	}

	private void setupCfgFile() {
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
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private FileConfiguration getCfgFile() {
		return filecfg;
	}

	public void saveCfgFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadCfgFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private void firstFill() {
		getCfgFile().set(pluginname, " File: " + filename + " || Author: DarkPhantom1337");
		getCfgFile().set("MainGUI.Name", "§2Медали");
		getCfgFile().set("MainGUI.Size", 54);
		getCfgFile().set("MainGUI.Items.1.Name", "§a%playername%");
		getCfgFile().set("MainGUI.Items.1.Lore", Arrays.asList("", "§7Медалей собрано: %medals_count%"));
		getCfgFile().set("MainGUI.Items.1.Material", "SKULL_ITEM");
		// getCfgFile().set("MainGUI.Items.1.Slot", 4);
		getCfgFile().set("MainGUI.Items.2.Name", "§aПолицейские");
		getCfgFile().set("MainGUI.Items.2.Lore",
				Arrays.asList("", "§7Здесь только полицейские награды", "§7Наград собрано: §e%police_medals_count%"));
		getCfgFile().set("MainGUI.Items.2.Material", "STONE");
		// getCfgFile().set("MainGUI.Items.2.Slot", 19);
		getCfgFile().set("MainGUI.Items.3.Name", "§aАрмейские");
		getCfgFile().set("MainGUI.Items.3.Lore",
				Arrays.asList("", "§7Здесь только армейские награды", "§7Наград собрано: §e%army_medals_count%"));
		getCfgFile().set("MainGUI.Items.3.Material", "IRON_BLOCK");
		// getCfgFile().set("MainGUI.Items.3.Slot", 21);
		getCfgFile().set("MainGUI.Items.4.Name", "§aГосудартсвенные");
		getCfgFile().set("MainGUI.Items.4.Lore",
				Arrays.asList("", "§7Здесь только государтсвенные награды", "§7Наград собрано: §e%gos_medals_count%"));
		getCfgFile().set("MainGUI.Items.4.Material", "GOLD_BLOCK");
		// getCfgFile().set("MainGUI.Items.4.Slot", 23);
		getCfgFile().set("MainGUI.Items.5.Name", "§aОсобые");
		getCfgFile().set("MainGUI.Items.5.Lore",
				Arrays.asList("", "§7Здесь только особые награды", "§7Наград собрано: §e%special_medals_count%"));
		getCfgFile().set("MainGUI.Items.5.Material", "DIAMOND_BLOCK");
		// getCfgFile().set("MainGUI.Items.5.Slot", 25);
		getCfgFile().set("MedalsGUI.Name", "§aМедали %category_name%");
		getCfgFile().set("MedalsGUI.Size", 54);
		getCfgFile().set("MedalsGUI.Items.1.Name", "§aВернуться назад");
		getCfgFile().set("MedalsGUI.Items.1.Lore", Arrays.asList("", "§7ПКМ чтобы вернуться в главное меню"));
		getCfgFile().set("MedalsGUI.Items.1.Material", "REDSTONE_BLOCK");
		// getCfgFile().set("MainGUI.Items.5.Slot", 25);
		getCfgFile().set("Medals.voin.Name", "§aМедаль Воина");
		getCfgFile().set("Medals.voin.Group", "army");
		getCfgFile().set("Medals.voin.Lore", Arrays.asList("", "§7Выдаёться за заслуги."));
		getCfgFile().set("Medals.voin.Material", "DIAMOND_BLOCK");
		getCfgFile().set("Medals.killer.Name", "§aМедаль Киллер");
		getCfgFile().set("Medals.killer.Group", "police");
		getCfgFile().set("Medals.killer.Lore", Arrays.asList("", "§7Выдаёться за поимку киллера."));
		getCfgFile().set("Medals.killer.Material", "STONE");
		getCfgFile().set("MedalsGiveMsg", "§aПоздравляем! Вам выдана медаль %medalname%!");
		saveCfgFile();
	}

	@SuppressWarnings("deprecation")
	public HashMap<Integer, ItemStack> getMainGUIItems(Player p) {
		HashMap<Integer, ItemStack> items = new HashMap<Integer, ItemStack>();
		for (int i = 1; i <= 54; i++) {
			if (getCfgFile().isSet("MainGUI.Items." + i + ".Name")) {
				ItemStack item = new ItemStack(Material.valueOf(getStr("MainGUI.Items." + i + ".Material")));
				ItemMeta meta = item.getItemMeta();
				meta.setDisplayName(r(getStr("MainGUI.Items." + i + ".Name"), p));
				meta.setLore(r(getCfgFile().getStringList("MainGUI.Items." + i + ".Lore"), p));
				if (item.getType().equals(Material.SKULL_ITEM)) {
					SkullMeta skullmeta = (SkullMeta) meta;
					item.setDurability((short) 3);
					skullmeta.setOwner(p.getName());
					item.setItemMeta(skullmeta);
				} else {
					item.setItemMeta(meta);
				}
				if (i <= slots.size())
					items.put(slots.get(i - 1), item);
			}
		}
		return items;
	}

	public List<String> sortByGroup(List<String> all_medals, String group) {
		List<String> sorted = new ArrayList<String>();
		for (String s : all_medals) {
			if (getMedalGroup(s).equals(group))
				sorted.add(s);
		}
		return sorted;
	}

	public ItemStack getBackItem() {
		ItemStack item = new ItemStack(Material.valueOf(getStr("MedalsGUI.Items." + 1 + ".Material")));
		ItemMeta meta = item.getItemMeta();
		meta.setDisplayName(getStr("MedalsGUI.Items." + 1 + ".Name"));
		meta.setLore(getCfgFile().getStringList("MedalsGUI.Items." + 1 + ".Lore"));
		item.setItemMeta(meta);
		return item;
	}

	public List<ItemStack> getMedalsItemsForID(List<String> medals) {
		List<ItemStack> items = new ArrayList<ItemStack>();
		for (String s : medals) {
			items.add(getMedalItem(s));
		}
		return items;
	}

	public String getMedalGroup(String medalid) {
		return getCfgFile().getString("Medals." + medalid + ".Group");
	}

	public ItemStack getMedalItem(String medalid) {
		ItemStack item = new ItemStack(Material.valueOf(getStr("Medals." + medalid + ".Material")));
		ItemMeta meta = item.getItemMeta();
		meta.setDisplayName(getStr("Medals." + medalid + ".Name"));
		meta.setLore(getCfgFile().getStringList("Medals." + medalid + ".Lore"));
		item.setItemMeta(meta);
		return item;
	}

	public List<String> r(List<String> toreplace, Player p) {
		List<String> replaced = new ArrayList<String>();
		for (String s : toreplace)
			replaced.add(r(s, p));
		return replaced;
	}

	public String r(String s, Player p) {
		return s.replaceAll("%playername%", p.getName()).replaceAll("&", "§")
				.replaceAll("%medals_count%", "" + plugin.data.getMedals(p.getUniqueId()).size())
				.replaceAll("%police_medals_count%",
						"" + sortByGroup(plugin.data.getMedals(p.getUniqueId()), "police").size())
				.replaceAll("%army_medals_count%",
						"" + sortByGroup(plugin.data.getMedals(p.getUniqueId()), "army").size())
				.replaceAll("%gos_medals_count%",
						"" + sortByGroup(plugin.data.getMedals(p.getUniqueId()), "gos").size())
				.replaceAll("%special_medals_count%",
						"" + sortByGroup(plugin.data.getMedals(p.getUniqueId()), "special").size());
	}

	public Boolean isSetMedal(String medalid) {
		return getCfgFile().isSet("Medals." + medalid + ".Name");
	}

	public Integer getInt(String path) {
		return getCfgFile().getInt(path);
	}

	public String getStr(String path) {
		return getCfgFile().getString(path).replaceAll("&", "§");
	}

}
