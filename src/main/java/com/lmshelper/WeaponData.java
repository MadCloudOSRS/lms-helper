package com.lmshelper;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import net.runelite.api.kit.KitType;

/**
 * Contains weapon IDs specifically for Last Man Standing.
 * Based on: https://oldschool.runescape.wiki/w/Last_Man_Standing
 * 
 * LMS has a specific set of starting equipment and chest loot.
 */
public class WeaponData
{
	private static final Map<Integer, CombatStyle> WEAPON_STYLES = new HashMap<>();
	private static final Set<Integer> MAGE_GEAR_IDS = new HashSet<>();
	private static final Set<Integer> RANGE_GEAR_IDS = new HashSet<>();
	private static final Set<Integer> MELEE_GEAR_IDS = new HashSet<>();

	static
	{
		// ============================================================
		// LMS MELEE WEAPONS
		// ============================================================
		
		// Armadyl Godsword (LMS) - common chest loot
		WEAPON_STYLES.put(20593, CombatStyle.MELEE); // LMS version
		WEAPON_STYLES.put(11802, CombatStyle.MELEE); // Regular AGS
		
		// Ancient Godsword (LMS)
		WEAPON_STYLES.put(26233, CombatStyle.MELEE); // Regular
		WEAPON_STYLES.put(26370, CombatStyle.MELEE); // LMS version
		
		// Dragon Claws (LMS) - chest loot
		WEAPON_STYLES.put(20784, CombatStyle.MELEE); // LMS version
		WEAPON_STYLES.put(13652, CombatStyle.MELEE); // Regular
		
		// Granite Maul (LMS) - chest loot
		WEAPON_STYLES.put(20557, CombatStyle.MELEE); // LMS version
		WEAPON_STYLES.put(4153, CombatStyle.MELEE);  // Regular
		WEAPON_STYLES.put(12848, CombatStyle.MELEE); // Ornate
		WEAPON_STYLES.put(24225, CombatStyle.MELEE); // (or)
		
		// Elder Maul (LMS) - rare chest loot
		WEAPON_STYLES.put(21205, CombatStyle.MELEE); // LMS version
		WEAPON_STYLES.put(21003, CombatStyle.MELEE); // Regular
		
		// Dharok's Greataxe (LMS) - chest loot
		WEAPON_STYLES.put(20560, CombatStyle.MELEE); // LMS version
		WEAPON_STYLES.put(4718, CombatStyle.MELEE);  // Regular
		
		// Abyssal Tentacle (LMS) - chest loot
		WEAPON_STYLES.put(20563, CombatStyle.MELEE); // LMS version
		WEAPON_STYLES.put(12006, CombatStyle.MELEE); // Regular
		
		// Abyssal Whip - starting weapon
		WEAPON_STYLES.put(4151, CombatStyle.MELEE);
		WEAPON_STYLES.put(20405, CombatStyle.MELEE); // LMS version
		
		// Voidwaker (LMS)
		WEAPON_STYLES.put(27690, CombatStyle.MELEE);
		WEAPON_STYLES.put(27687, CombatStyle.MELEE); // LMS version
		
		// Dragon Dagger - starting weapon
		WEAPON_STYLES.put(5698, CombatStyle.MELEE);  // (p++)
		WEAPON_STYLES.put(1215, CombatStyle.MELEE);
		WEAPON_STYLES.put(20407, CombatStyle.MELEE); // LMS version
		
		// Dragon Scimitar
		WEAPON_STYLES.put(4587, CombatStyle.MELEE);
		
		// Dragon Mace
		WEAPON_STYLES.put(1434, CombatStyle.MELEE);
		
		// Saradomin Sword
		WEAPON_STYLES.put(11838, CombatStyle.MELEE);
		
		// ============================================================
		// LMS RANGED WEAPONS
		// ============================================================
		
		// Rune Crossbow - starting weapon
		WEAPON_STYLES.put(9185, CombatStyle.RANGED);
		WEAPON_STYLES.put(20408, CombatStyle.RANGED); // LMS version
		
		// Armadyl Crossbow (LMS) - chest loot
		WEAPON_STYLES.put(20566, CombatStyle.RANGED); // LMS version
		WEAPON_STYLES.put(11785, CombatStyle.RANGED); // Regular
		
		// Dragon Crossbow (LMS) - chest loot
		WEAPON_STYLES.put(21902, CombatStyle.RANGED);
		WEAPON_STYLES.put(20569, CombatStyle.RANGED); // LMS version
		
		// Zaryte Crossbow (LMS) - rare chest loot
		WEAPON_STYLES.put(26374, CombatStyle.RANGED);
		WEAPON_STYLES.put(26377, CombatStyle.RANGED); // LMS version
		
		// Heavy Ballista (LMS) - chest loot
		WEAPON_STYLES.put(20572, CombatStyle.RANGED); // LMS version
		WEAPON_STYLES.put(19481, CombatStyle.RANGED); // Regular
		
		// Light Ballista
		WEAPON_STYLES.put(19478, CombatStyle.RANGED);
		
		// Dark Bow (LMS) - chest loot
		WEAPON_STYLES.put(20575, CombatStyle.RANGED); // LMS version
		WEAPON_STYLES.put(11235, CombatStyle.RANGED); // Regular
		WEAPON_STYLES.put(12765, CombatStyle.RANGED); // Green
		WEAPON_STYLES.put(12766, CombatStyle.RANGED); // Blue
		WEAPON_STYLES.put(12767, CombatStyle.RANGED); // Yellow
		WEAPON_STYLES.put(12768, CombatStyle.RANGED); // White
		
		// Toxic Blowpipe (LMS) - chest loot
		WEAPON_STYLES.put(20578, CombatStyle.RANGED); // LMS version
		WEAPON_STYLES.put(12926, CombatStyle.RANGED); // Regular
		
		// Magic Shortbow (i)
		WEAPON_STYLES.put(12788, CombatStyle.RANGED);
		WEAPON_STYLES.put(861, CombatStyle.RANGED);
		
		// Eclipse Atlatl (LMS) - new ranged weapon
		WEAPON_STYLES.put(28325, CombatStyle.RANGED); // LMS version
		
		// ============================================================
		// LMS MAGIC WEAPONS
		// ============================================================
		
		// Staff of the Dead - starting weapon
		WEAPON_STYLES.put(11791, CombatStyle.MAGIC);
		WEAPON_STYLES.put(20581, CombatStyle.MAGIC); // LMS version
		
		// Toxic Staff of the Dead
		WEAPON_STYLES.put(22296, CombatStyle.MAGIC);
		
		// Volatile Nightmare Staff (LMS) - chest loot
		WEAPON_STYLES.put(20584, CombatStyle.MAGIC); // LMS version
		WEAPON_STYLES.put(24424, CombatStyle.MAGIC); // Regular
		
		// Eldritch Nightmare Staff (LMS) - chest loot
		WEAPON_STYLES.put(20587, CombatStyle.MAGIC); // LMS version
		WEAPON_STYLES.put(24422, CombatStyle.MAGIC); // Regular
		
		// Harmonised Nightmare Staff
		WEAPON_STYLES.put(24420, CombatStyle.MAGIC);
		
		// Kodai Wand (LMS) - rare chest loot
		WEAPON_STYLES.put(20590, CombatStyle.MAGIC); // LMS version
		WEAPON_STYLES.put(21006, CombatStyle.MAGIC); // Regular
		
		// Sanguinesti Staff (LMS)
		WEAPON_STYLES.put(22323, CombatStyle.MAGIC);
		WEAPON_STYLES.put(22481, CombatStyle.MAGIC); // Holy
		
		// Tumeken's Shadow (LMS)
		WEAPON_STYLES.put(27275, CombatStyle.MAGIC);
		
		// Ancient Staff
		WEAPON_STYLES.put(4675, CombatStyle.MAGIC);
		
		// Master Wand
		WEAPON_STYLES.put(6914, CombatStyle.MAGIC);
		
		// Tridents
		WEAPON_STYLES.put(12899, CombatStyle.MAGIC); // Trident of the swamp
		WEAPON_STYLES.put(11905, CombatStyle.MAGIC); // Trident of the seas
		
		// Accursed Sceptre
		WEAPON_STYLES.put(27665, CombatStyle.MAGIC);
		
		// ============================================================
		// LMS MAGE GEAR (ARMOR)
		// ============================================================
		
		// Mystic Robes - starting gear
		MAGE_GEAR_IDS.add(4089); // Mystic hat
		MAGE_GEAR_IDS.add(4091); // Mystic robe top
		MAGE_GEAR_IDS.add(4093); // Mystic robe bottom
		MAGE_GEAR_IDS.add(20425); // LMS mystic hat
		MAGE_GEAR_IDS.add(20428); // LMS mystic robe top
		MAGE_GEAR_IDS.add(20431); // LMS mystic robe bottom
		
		// Ancestral Robes (LMS) - chest loot
		MAGE_GEAR_IDS.add(21018); // Ancestral hat
		MAGE_GEAR_IDS.add(21021); // Ancestral robe top
		MAGE_GEAR_IDS.add(21024); // Ancestral robe bottom
		MAGE_GEAR_IDS.add(20596); // LMS ancestral hat
		MAGE_GEAR_IDS.add(20599); // LMS ancestral robe top
		MAGE_GEAR_IDS.add(20602); // LMS ancestral robe bottom
		
		// Ahrim's Robes
		MAGE_GEAR_IDS.add(4708); // Ahrim's hood
		MAGE_GEAR_IDS.add(4712); // Ahrim's robetop
		MAGE_GEAR_IDS.add(4714); // Ahrim's robeskirt
		
		// Spirit Shields (often used when maging)
		MAGE_GEAR_IDS.add(12831); // Blessed spirit shield
		MAGE_GEAR_IDS.add(12825); // Arcane spirit shield
		MAGE_GEAR_IDS.add(12829); // Spectral spirit shield
		MAGE_GEAR_IDS.add(20605); // LMS blessed spirit shield
		
		// ============================================================
		// LMS RANGE GEAR (ARMOR)
		// ============================================================
		
		// Black D'hide - starting gear
		RANGE_GEAR_IDS.add(2503); // Black d'hide body
		RANGE_GEAR_IDS.add(2497); // Black d'hide chaps
		RANGE_GEAR_IDS.add(2491); // Black d'hide vambraces
		RANGE_GEAR_IDS.add(20413); // LMS black d'hide body
		RANGE_GEAR_IDS.add(20416); // LMS black d'hide chaps
		
		// Armadyl Armor (LMS) - chest loot
		RANGE_GEAR_IDS.add(11826); // Armadyl helmet
		RANGE_GEAR_IDS.add(11828); // Armadyl chestplate
		RANGE_GEAR_IDS.add(11830); // Armadyl chainskirt
		RANGE_GEAR_IDS.add(20608); // LMS armadyl helmet
		RANGE_GEAR_IDS.add(20611); // LMS armadyl chestplate
		RANGE_GEAR_IDS.add(20614); // LMS armadyl chainskirt
		
		// Karil's (LMS)
		RANGE_GEAR_IDS.add(4732); // Karil's coif
		RANGE_GEAR_IDS.add(4736); // Karil's leathertop
		RANGE_GEAR_IDS.add(4738); // Karil's leatherskirt
		
		// Blessed D'hide
		RANGE_GEAR_IDS.add(10386); // Saradomin d'hide body
		RANGE_GEAR_IDS.add(10388); // Saradomin d'hide chaps
		RANGE_GEAR_IDS.add(10372); // Guthix d'hide body
		RANGE_GEAR_IDS.add(10374); // Guthix d'hide chaps
		RANGE_GEAR_IDS.add(10378); // Zamorak d'hide body
		RANGE_GEAR_IDS.add(10380); // Zamorak d'hide chaps
		
		// ============================================================
		// LMS MELEE GEAR (ARMOR)
		// ============================================================
		
		// Dharok's Armor (LMS) - chest loot
		MELEE_GEAR_IDS.add(4716); // Dharok's helm
		MELEE_GEAR_IDS.add(4720); // Dharok's platebody
		MELEE_GEAR_IDS.add(4722); // Dharok's platelegs
		MELEE_GEAR_IDS.add(20617); // LMS Dharok's helm
		MELEE_GEAR_IDS.add(20620); // LMS Dharok's platebody
		MELEE_GEAR_IDS.add(20623); // LMS Dharok's platelegs
		
		// Torag's Armor
		MELEE_GEAR_IDS.add(4745); // Torag's helm
		MELEE_GEAR_IDS.add(4749); // Torag's platebody
		MELEE_GEAR_IDS.add(4751); // Torag's platelegs
		
		// Verac's Armor
		MELEE_GEAR_IDS.add(4753); // Verac's helm
		MELEE_GEAR_IDS.add(4757); // Verac's brassard
		MELEE_GEAR_IDS.add(4759); // Verac's plateskirt
		
		// Fighter Torso
		MELEE_GEAR_IDS.add(10551);
		
		// Rune Armor
		MELEE_GEAR_IDS.add(1163); // Rune full helm
		MELEE_GEAR_IDS.add(1127); // Rune platebody
		MELEE_GEAR_IDS.add(1079); // Rune platelegs
		
		// Dragon Armor
		MELEE_GEAR_IDS.add(1149); // Dragon med helm
		MELEE_GEAR_IDS.add(3140); // Dragon chainbody
		MELEE_GEAR_IDS.add(4087); // Dragon platelegs
		
		// Obsidian
		MELEE_GEAR_IDS.add(21298); // Obsidian helmet
		MELEE_GEAR_IDS.add(21301); // Obsidian platebody
		MELEE_GEAR_IDS.add(21304); // Obsidian platelegs
	}

	/**
	 * Get the combat style for a weapon ID.
	 */
	public static CombatStyle getWeaponStyle(int weaponId)
	{
		return WEAPON_STYLES.getOrDefault(weaponId, CombatStyle.UNKNOWN);
	}

	/**
	 * Check if an item ID is mage gear.
	 */
	public static boolean isMageGear(int itemId)
	{
		return MAGE_GEAR_IDS.contains(itemId) || WEAPON_STYLES.get(itemId) == CombatStyle.MAGIC;
	}

	/**
	 * Check if an item ID is range gear.
	 */
	public static boolean isRangeGear(int itemId)
	{
		return RANGE_GEAR_IDS.contains(itemId) || WEAPON_STYLES.get(itemId) == CombatStyle.RANGED;
	}

	/**
	 * Check if an item ID is melee gear.
	 */
	public static boolean isMeleeGear(int itemId)
	{
		return MELEE_GEAR_IDS.contains(itemId) || WEAPON_STYLES.get(itemId) == CombatStyle.MELEE;
	}

	/**
	 * Detect combat style from equipment array.
	 * Prioritizes weapon detection for speed and accuracy.
	 */
	public static CombatStyle detectStyleFromEquipment(int[] equipmentIds)
	{
		if (equipmentIds == null || equipmentIds.length == 0)
		{
			return CombatStyle.UNKNOWN;
		}

		// Check weapon slot first (most reliable indicator)
		int weaponSlot = KitType.WEAPON.ordinal();
		if (equipmentIds.length > weaponSlot && equipmentIds[weaponSlot] > 0)
		{
			CombatStyle weaponStyle = getWeaponStyle(equipmentIds[weaponSlot]);
			if (weaponStyle != CombatStyle.UNKNOWN)
			{
				return weaponStyle;
			}
		}

		// Also check 2h slot (some weapons appear here)
		int shieldSlot = KitType.SHIELD.ordinal();
		if (equipmentIds.length > shieldSlot && equipmentIds[shieldSlot] > 0)
		{
			// If no shield/offhand, might be 2h weapon stored differently
			CombatStyle shieldStyle = getWeaponStyle(equipmentIds[shieldSlot]);
			if (shieldStyle != CombatStyle.UNKNOWN)
			{
				return shieldStyle;
			}
		}

		// Fallback to gear-based detection (body slot is most reliable)
		int torsoSlot = KitType.TORSO.ordinal();
		if (equipmentIds.length > torsoSlot && equipmentIds[torsoSlot] > 0)
		{
			int torsoId = equipmentIds[torsoSlot];
			if (isMageGear(torsoId)) return CombatStyle.MAGIC;
			if (isRangeGear(torsoId)) return CombatStyle.RANGED;
			if (isMeleeGear(torsoId)) return CombatStyle.MELEE;
		}

		// Final fallback - count all gear
		int mageCount = 0;
		int rangeCount = 0;
		int meleeCount = 0;

		for (int itemId : equipmentIds)
		{
			if (itemId > 0)
			{
				if (isMageGear(itemId)) mageCount++;
				if (isRangeGear(itemId)) rangeCount++;
				if (isMeleeGear(itemId)) meleeCount++;
			}
		}

		if (mageCount >= rangeCount && mageCount >= meleeCount && mageCount > 0)
		{
			return CombatStyle.MAGIC;
		}
		else if (rangeCount >= meleeCount && rangeCount > 0)
		{
			return CombatStyle.RANGED;
		}
		else if (meleeCount > 0)
		{
			return CombatStyle.MELEE;
		}

		return CombatStyle.UNKNOWN;
	}
}
