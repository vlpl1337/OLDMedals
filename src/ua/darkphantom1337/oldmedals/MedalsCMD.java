package ua.darkphantom1337.oldmedals;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class MedalsCMD implements CommandExecutor {

	private Main plugin;

	public MedalsCMD(Main plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if (args.length == 0 && sender instanceof Player) {
			plugin.last_opened_gui.put(((Player)sender).getUniqueId(), (Player) sender);
			plugin.gui.openMainMedalsGui((Player) sender, (Player) sender);
			return true;
		}
		if (args.length == 1 && sender instanceof Player) {
			if (args[0].equals("reload")) {
				if (sender.hasPermission("medals.reload")) {
					plugin.cfg.reloadCfgFile();
					plugin.data.reloadDataFile();
					sender.sendMessage("§aПлагин успешно перезагружен!");
					return true;
				}
				else {
					sender.sendMessage("§cУ вас нет права для использования данной команды");
					return false;
				}
			}
			Player p = null;
			try {
				p = Bukkit.getPlayer(args[0]);
			} catch (Exception e) {
				sender.sendMessage("§cИгрока с ником §e" + args[0] + "§c не существует!");
				return false;
			}
			plugin.last_opened_gui.put(((Player)sender).getUniqueId(), p);
			plugin.gui.openMainMedalsGui((Player) sender, p);
			return true;

		}
		if (args.length == 3 && args[0].equals("give") && sender instanceof Player) {
			String nick = args[1], medalid = args[2];
			if (plugin.cfg.isSetMedal(medalid)) {
				if (sender.hasPermission("medals.give." + plugin.cfg.getMedalGroup(medalid))) {
					Player p = null;
					try {
						p = Bukkit.getPlayer(nick);
					} catch (Exception e) {
						sender.sendMessage("§cИгрока с ником §e" + nick + "§c не существует!");
						return false;
					}
					if (plugin.data.isSet(p.getUniqueId())) {
						plugin.data.addMedals(p.getUniqueId(), medalid);
						p.sendMessage(plugin.cfg.getStr("MedalsGiveMsg").replaceAll("%medalname%",
								plugin.cfg.getStr("Medals." + medalid + ".Name")));
						sender.sendMessage("§aИгроку " + nick + " выдана медаль!");
						return true;
					} else {
						sender.sendMessage("§cНельзя выдать медаль этому игроку!");
						return false;
					}
				} else {
					sender.sendMessage("§cУ вас нет права для выдачи этой медали!");
					return false;
				}
			} else {
				sender.sendMessage("§cТакой медали не существует!");
				return false;
			}
		}
		return false;
	}

}
