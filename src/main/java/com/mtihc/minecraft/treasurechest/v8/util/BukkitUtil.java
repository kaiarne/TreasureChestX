package com.mtihc.minecraft.treasurechest.v8.util;

import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

import com.mtihc.minecraft.treasurechest.v8.util.commands.CommandException;

public final class BukkitUtil {
	
	public static OfflinePlayer findOfflinePlayer(String playerName) throws CommandException {
		OfflinePlayer p = null;
		OfflinePlayer[] offlinePlayers = Bukkit.getOfflinePlayers();
		for (OfflinePlayer offlinePlayer : offlinePlayers) {
			// In newer Paper versions (e.g. 26.4), getName() can return null
			// for OfflinePlayer entries whose name could not be resolved.
			String name = offlinePlayer.getName();
			if (name == null) {
				continue;
			}
			if (name.equalsIgnoreCase(playerName)) {
				if (p == null) {
					p = offlinePlayer;
				} else if (p.getUniqueId() != null && offlinePlayer.getUniqueId() != null
						&& !p.getUniqueId().equals(offlinePlayer.getUniqueId())) {
					throw new CommandException("Found multiple players named \"" + playerName + "\". Try using a UUID instead.");
				}
				// else: same player appears multiple times (Paper 26.4) -> keep the first match
			}
		}
		if (p == null || !p.hasPlayedBefore()) {
			// The name was not found; try to interpret the given string as a UUID.
			try {
				UUID uuid = UUID.fromString(playerName);
				p = Bukkit.getOfflinePlayer(uuid);
			} catch (IllegalArgumentException e) {
				throw new CommandException("Player \""+playerName+"\" does not exist.");
			}
		}
		if (p == null || !p.hasPlayedBefore()) {
			throw new CommandException ("Player \""+playerName+"\" does not exist.");
		}
		return p;
	}
}
