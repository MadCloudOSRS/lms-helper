package com.lmshelper;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Range;

import java.awt.Color;

@ConfigGroup("lmshelper")
public interface LmsHelperConfig extends Config
{
	@ConfigSection(
		name = "Display Settings",
		description = "Configure how alerts are displayed",
		position = 0
	)
	String displaySection = "display";

	@ConfigSection(
		name = "Alert Settings",
		description = "Configure when alerts trigger",
		position = 1
	)
	String alertSection = "alerts";

	@ConfigSection(
		name = "Stats Panel",
		description = "Configure the LMS stats display",
		position = 2
	)
	String statsSection = "stats";

	@ConfigItem(
		keyName = "showGearSwitchAlert",
		name = "Show Gear Switch Alerts",
		description = "Display an alert when your opponent switches gear",
		position = 0,
		section = alertSection
	)
	default boolean showGearSwitchAlert()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showAttackStyleAlert",
		name = "Show Attack Style Alerts",
		description = "Display an alert when opponent attacks with a different style",
		position = 1,
		section = alertSection
	)
	default boolean showAttackStyleAlert()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showCounterAdvice",
		name = "Show Counter Attack Advice",
		description = "Include counter-attack recommendations in alerts",
		position = 2,
		section = alertSection
	)
	default boolean showCounterAdvice()
	{
		return true;
	}

	@ConfigItem(
		keyName = "alertDuration",
		name = "Alert Duration (seconds)",
		description = "How long alerts stay on screen (shorter = more responsive)",
		position = 0,
		section = displaySection
	)
	@Range(min = 1, max = 5)
	default int alertDuration()
	{
		return 2;
	}

	@ConfigItem(
		keyName = "fontSize",
		name = "Font Size",
		description = "Size of the alert text",
		position = 1,
		section = displaySection
	)
	@Range(min = 16, max = 40)
	default int fontSize()
	{
		return 24;
	}

	@ConfigItem(
		keyName = "meleeColor",
		name = "Melee Alert Color",
		description = "Color for melee-related alerts",
		position = 2,
		section = displaySection
	)
	default Color meleeColor()
	{
		return new Color(255, 80, 80);
	}

	@ConfigItem(
		keyName = "rangedColor",
		name = "Ranged Alert Color",
		description = "Color for ranged-related alerts",
		position = 3,
		section = displaySection
	)
	default Color rangedColor()
	{
		return new Color(80, 255, 80);
	}

	@ConfigItem(
		keyName = "magicColor",
		name = "Magic Alert Color",
		description = "Color for magic-related alerts",
		position = 4,
		section = displaySection
	)
	default Color magicColor()
	{
		return new Color(80, 180, 255);
	}

	@ConfigItem(
		keyName = "showStatsPanel",
		name = "Show LMS Stats Panel",
		description = "Display kills and points during LMS games",
		position = 0,
		section = statsSection
	)
	default boolean showStatsPanel()
	{
		return true;
	}
}
