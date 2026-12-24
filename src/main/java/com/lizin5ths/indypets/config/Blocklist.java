package com.lizin5ths.indypets.config;

import net.minecraft.resources.Identifier;

import java.util.LinkedHashSet;
import java.util.Set;

public class Blocklist {
	public final Set<Identifier> idBlocklist = new LinkedHashSet<>(); // specific pets
	public final Set<String> modBlocklist = new LinkedHashSet<>(); // specific mods

	public static Blocklist getDefault() {
		var blocklist = new Blocklist();

		// nautiluses don't have a follow state (though they can wander, so this may be revisited)
		blocklist.idBlocklist.add(Identifier.withDefaultNamespace("nautilus"));
		blocklist.idBlocklist.add(Identifier.withDefaultNamespace("zombie_nautilus"));

		// capybaras change between sitting/standing by sneak-interacting with a stick
//		blocklist.idBlocklist.add(Identifier.of("capybara", "capybara"));

		// snails don't have follow state
		blocklist.idBlocklist.add(Identifier.fromNamespaceAndPath("lovely_snails", "snail"));

		// mounts by default don't follow their owner and some have sneak-interactions
		blocklist.modBlocklist.add("mythicmounts");

		return blocklist;
	}

	public static Blocklist getInteractDefault() {
		var blocklist = new Blocklist();

		// Fox Friend's sneak interact gives/takes items to/from the fox
		blocklist.idBlocklist.add(Identifier.withDefaultNamespace("fox"));

		// Cobblemon have a custom sneak interact menu that would be blocked by this mod
		blocklist.modBlocklist.add("cobblemon");

		// Naturalist mobs sit/stand up using shift right click
		blocklist.modBlocklist.add("naturalist");

		return blocklist;
	}

	public boolean isBlocked(Identifier petId) {
		if (modBlocklist.contains(petId.getNamespace())) return true;
		return idBlocklist.contains(petId);
	}
}
