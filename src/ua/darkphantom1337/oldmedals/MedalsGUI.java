package ua.darkphantom1337.oldmedals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class MedalsGUI implements Listener {

	private Main plugin;

	public MedalsGUI(Main plugin) {
		this.plugin = plugin;
	}

	public void openMainMedalsGui(Player p, Player kogo) {
		Inventory inv = Bukkit.createInventory(null, plugin.cfg.getInt("MainGUI.Size"),
				plugin.cfg.getStr("MainGUI.Name"));
		HashMap<Integer, ItemStack> items = plugin.cfg.getMainGUIItems(kogo);
		for (Integer slot : items.keySet()) {
			inv.setItem(slot, items.get(slot));
		}
		p.openInventory(inv);
	}

	public void openMedalsGui(Player p, List<ItemStack> medals, String catname) {
		Inventory inv = Bukkit.createInventory(null, plugin.cfg.getInt("MedalsGUI.Size"),
				plugin.cfg.getStr("MedalsGUI.Name").replaceAll("%category_name%", catname));
		for (ItemStack item : medals) {
			inv.addItem(item);
		}
		inv.setItem(plugin.cfg.getInt("MedalsGUI.Size")-5, plugin.cfg.getBackItem());
		p.openInventory(inv);
	}

	@EventHandler
	public void onJoin(PlayerJoinEvent e) {
		if (!plugin.data.isSet(e.getPlayer().getUniqueId())) {
			plugin.data.setMedals(e.getPlayer().getUniqueId(), new ArrayList<String>());
		}
	}

	@EventHandler
	public void onInvClick(InventoryClickEvent e) {
		Inventory inv = e.getClickedInventory();
		if (inv != null && inv.getName().equals(plugin.cfg.getStr("MainGUI.Name"))) {
			Integer slot = e.getSlot();
			Player p = (Player) e.getWhoClicked();
			e.setCancelled(true);
			if (plugin.cfg.slots.contains(slot)) {
				if (slot == 19) {
					openMedalsGui(p, plugin.cfg.getMedalsItemsForID(
							plugin.cfg.sortByGroup(plugin.data.getMedals(p.getUniqueId()), "police")), plugin.cfg.getStr("MainGUI.Items.2.Name"));
				}
				if (slot == 21) {
					openMedalsGui(p, plugin.cfg.getMedalsItemsForID(
							plugin.cfg.sortByGroup(plugin.data.getMedals(p.getUniqueId()), "army")), plugin.cfg.getStr("MainGUI.Items.3.Name"));
				}
				if (slot == 23) {
					openMedalsGui(p, plugin.cfg.getMedalsItemsForID(
							plugin.cfg.sortByGroup(plugin.data.getMedals(p.getUniqueId()), "gos")), plugin.cfg.getStr("MainGUI.Items.4.Name"));
				}
				if (slot == 25) {
					openMedalsGui(p, plugin.cfg.getMedalsItemsForID(
							plugin.cfg.sortByGroup(plugin.data.getMedals(p.getUniqueId()), "special")), plugin.cfg.getStr("MainGUI.Items.5.Name"));
				}
			}
			return;
		}
		String cfgname = plugin.cfg.getStr("MedalsGUI.Name");
		List<String> names = Arrays.asList(cfgname.replaceAll("%category_name%", plugin.cfg.getStr("MainGUI.Items.2.Name")),
				cfgname.replaceAll("%category_name%", plugin.cfg.getStr("MainGUI.Items.3.Name")),
				cfgname.replaceAll("%category_name%", plugin.cfg.getStr("MainGUI.Items.4.Name")),
				cfgname.replaceAll("%category_name%", plugin.cfg.getStr("MainGUI.Items.5.Name")));
		if (inv != null && names.contains(inv.getName())) {
			e.setCancelled(true);
			Integer slot = e.getSlot();
			if (slot == plugin.cfg.getInt("MedalsGUI.Size")-5) {
				openMainMedalsGui((Player) e.getWhoClicked(), plugin.last_opened_gui.get(e.getWhoClicked().getUniqueId()));
			}
		}
	}

}
