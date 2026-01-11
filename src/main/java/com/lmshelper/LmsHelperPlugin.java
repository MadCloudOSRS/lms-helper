package com.lmshelper;

import com.google.inject.Provides;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Actor;
import net.runelite.api.ChatMessageType;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Player;
import net.runelite.api.PlayerComposition;
import net.runelite.api.Projectile;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.events.AnimationChanged;
import net.runelite.api.events.ChatMessage;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.InteractingChanged;
import net.runelite.api.events.ProjectileMoved;
import net.runelite.api.events.WidgetLoaded;
import net.runelite.api.kit.KitType;
import net.runelite.api.widgets.Widget;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

import javax.inject.Inject;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@PluginDescriptor(
	name = "LMS Helper",
	description = "Displays alerts when opponents switch gear or attack styles in Last Man Standing to combat bot advantage.",
	tags = {"lms", "last man standing", "pvp", "pk", "prayer", "switches", "combat", "anti-bot", "notifications"}
)
/**
 * @author Mad Cloud
 */
public class LmsHelperPlugin extends Plugin
{
	// LMS uses instanced areas with Y coordinates > 5000
	private static final int LMS_INSTANCE_Y_MIN = 5000;

	// LMS Worlds
	private static final int[] LMS_WORLDS = {326, 469, 580};

	// ============ MELEE ANIMATION IDS ============
	private static final Set<Integer> MELEE_ANIMATIONS = new HashSet<>();
	static
	{
		MELEE_ANIMATIONS.add(1658); // Whip
		MELEE_ANIMATIONS.add(1659);
		MELEE_ANIMATIONS.add(7045); // AGS spec
		MELEE_ANIMATIONS.add(7044); // BGS spec
		MELEE_ANIMATIONS.add(7054); // SGS spec
		MELEE_ANIMATIONS.add(7055); // ZGS spec
		MELEE_ANIMATIONS.add(7046); // Godsword slash
		MELEE_ANIMATIONS.add(7047); // Godsword smash
		MELEE_ANIMATIONS.add(9171); // Ancient godsword spec
		MELEE_ANIMATIONS.add(7514); // Dragon claws spec
		MELEE_ANIMATIONS.add(393);
		MELEE_ANIMATIONS.add(390); // Scimitar
		MELEE_ANIMATIONS.add(386);
		MELEE_ANIMATIONS.add(381);
		MELEE_ANIMATIONS.add(12028); // Dragon scimitar spec
		MELEE_ANIMATIONS.add(1062); // DDS
		MELEE_ANIMATIONS.add(1067);
		MELEE_ANIMATIONS.add(2890);
		MELEE_ANIMATIONS.add(1665); // Gmaul
		MELEE_ANIMATIONS.add(1666);
		MELEE_ANIMATIONS.add(1667);
		MELEE_ANIMATIONS.add(2066); // Dharok
		MELEE_ANIMATIONS.add(2067);
		MELEE_ANIMATIONS.add(2068);
		MELEE_ANIMATIONS.add(2062); // Verac
		MELEE_ANIMATIONS.add(4158);
		MELEE_ANIMATIONS.add(7516); // Elder maul
		MELEE_ANIMATIONS.add(9471); // Voidwaker
		MELEE_ANIMATIONS.add(1378);
		MELEE_ANIMATIONS.add(7552); // Sara sword
		MELEE_ANIMATIONS.add(7553);
		MELEE_ANIMATIONS.add(1060); // Dragon mace
		MELEE_ANIMATIONS.add(1061);
		MELEE_ANIMATIONS.add(428); // Staff melee
		MELEE_ANIMATIONS.add(440);
	}

	// ============ RANGED ANIMATION IDS ============
	private static final Set<Integer> RANGED_ANIMATIONS = new HashSet<>();
	static
	{
		RANGED_ANIMATIONS.add(426); // Shortbow
		RANGED_ANIMATIONS.add(1074); // MSB
		RANGED_ANIMATIONS.add(7549);
		RANGED_ANIMATIONS.add(7617); // Dark bow
		RANGED_ANIMATIONS.add(7618);
		RANGED_ANIMATIONS.add(4230); // Crossbow
		RANGED_ANIMATIONS.add(7552); // ACB
		RANGED_ANIMATIONS.add(9206); // ZCB
		RANGED_ANIMATIONS.add(9168);
		RANGED_ANIMATIONS.add(7555); // Ballista
		RANGED_ANIMATIONS.add(7556);
		RANGED_ANIMATIONS.add(5061); // Blowpipe
		RANGED_ANIMATIONS.add(10656);
		RANGED_ANIMATIONS.add(10501); // Eclipse atlatl
		RANGED_ANIMATIONS.add(10502);
		RANGED_ANIMATIONS.add(929); // Knives
		RANGED_ANIMATIONS.add(806);
	}

	// ============ MAGIC ANIMATION IDS ============
	private static final Set<Integer> MAGIC_ANIMATIONS = new HashSet<>();
	static
	{
		MAGIC_ANIMATIONS.add(711); // Standard spells
		MAGIC_ANIMATIONS.add(710);
		MAGIC_ANIMATIONS.add(708);
		MAGIC_ANIMATIONS.add(729);
		MAGIC_ANIMATIONS.add(727);
		MAGIC_ANIMATIONS.add(1161);
		MAGIC_ANIMATIONS.add(1162);
		MAGIC_ANIMATIONS.add(1163);
		MAGIC_ANIMATIONS.add(1164);
		MAGIC_ANIMATIONS.add(1165);
		MAGIC_ANIMATIONS.add(1166);
		MAGIC_ANIMATIONS.add(1167);
		MAGIC_ANIMATIONS.add(1978); // Ice barrage
		MAGIC_ANIMATIONS.add(1979); // Ice blitz
		MAGIC_ANIMATIONS.add(1980); // Ice burst
		MAGIC_ANIMATIONS.add(1981); // Ice rush
		MAGIC_ANIMATIONS.add(1975); // Blood barrage
		MAGIC_ANIMATIONS.add(1976);
		MAGIC_ANIMATIONS.add(1977);
		MAGIC_ANIMATIONS.add(1974);
		MAGIC_ANIMATIONS.add(1970); // Smoke
		MAGIC_ANIMATIONS.add(1971);
		MAGIC_ANIMATIONS.add(1972);
		MAGIC_ANIMATIONS.add(1969);
		MAGIC_ANIMATIONS.add(7855); // Sanguinesti
		MAGIC_ANIMATIONS.add(8532); // Tumeken
		MAGIC_ANIMATIONS.add(1576); // Trident
		MAGIC_ANIMATIONS.add(4505); // Nightmare staff
	}

	// ============ PROJECTILE IDS ============
	private static final Set<Integer> RANGED_PROJECTILES = new HashSet<>();
	static
	{
		RANGED_PROJECTILES.add(10);
		RANGED_PROJECTILES.add(11);
		RANGED_PROJECTILES.add(12);
		RANGED_PROJECTILES.add(13);
		RANGED_PROJECTILES.add(14);
		RANGED_PROJECTILES.add(15);
		RANGED_PROJECTILES.add(1099);
		RANGED_PROJECTILES.add(1101);
		RANGED_PROJECTILES.add(1102);
		RANGED_PROJECTILES.add(27);
		RANGED_PROJECTILES.add(28);
		RANGED_PROJECTILES.add(1301);
		RANGED_PROJECTILES.add(301);
		RANGED_PROJECTILES.add(1468);
		RANGED_PROJECTILES.add(1043);
		RANGED_PROJECTILES.add(2269);
	}

	private static final Set<Integer> MAGIC_PROJECTILES = new HashSet<>();
	static
	{
		MAGIC_PROJECTILES.add(366);
		MAGIC_PROJECTILES.add(361);
		MAGIC_PROJECTILES.add(1462);
		MAGIC_PROJECTILES.add(368);
		MAGIC_PROJECTILES.add(360);
		MAGIC_PROJECTILES.add(374);
		MAGIC_PROJECTILES.add(375);
		MAGIC_PROJECTILES.add(376);
		MAGIC_PROJECTILES.add(377);
		MAGIC_PROJECTILES.add(384);
		MAGIC_PROJECTILES.add(385);
		MAGIC_PROJECTILES.add(386);
		MAGIC_PROJECTILES.add(387);
		MAGIC_PROJECTILES.add(1539);
		MAGIC_PROJECTILES.add(1540);
		MAGIC_PROJECTILES.add(2124);
		MAGIC_PROJECTILES.add(1252);
	}

	@Inject
	private Client client;

	@Inject
	private LmsHelperConfig config;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private LmsHelperOverlay overlay;

	@Inject
	private LmsStatsOverlay statsOverlay;

	// Combat tracking
	private final Map<String, CombatStyle> lastKnownStyle = new HashMap<>();
	private final Map<String, int[]> lastKnownEquipment = new HashMap<>();
	private final Set<Integer> seenProjectiles = new HashSet<>();
	private Player currentTarget = null;
	private CombatStyle lastAlertedStyle = null;
	private long lastAlertTime = 0;
	private static final long ALERT_COOLDOWN_MS = 100;

	// Pattern to match LMS points in chat messages
	// Example: "You have earned 1 point. Total: 31."
	private static final Pattern LMS_TOTAL_PATTERN = Pattern.compile(
		"Total:\\s*(\\d[\\d,]*)",
		Pattern.CASE_INSENSITIVE
	);

	// Pattern to match earned points: "You have earned 1 point"
	private static final Pattern EARNED_POINTS_PATTERN = Pattern.compile(
		"You have earned (\\d+) points?",
		Pattern.CASE_INSENSITIVE
	);

	// LMS Stats tracking
	@Getter
	private boolean inLms = false;
	@Getter
	private boolean inLmsArena = false;
	@Getter
	private int totalPoints = 0;
	@Getter
	private int gamesPlayed = 0;

	// Actual LMS points from game (read from chat or shop)
	@Getter
	@Setter
	private int actualLmsPoints = -1; // -1 means unknown

	private boolean wasInArena = false;

	@Override
	protected void startUp()
	{
		log.info("LMS Helper started!");
		overlayManager.add(overlay);
		overlayManager.add(statsOverlay);
	}

	@Override
	protected void shutDown()
	{
		log.info("LMS Helper stopped!");
		overlayManager.remove(overlay);
		overlayManager.remove(statsOverlay);
		resetState();
	}

	private void resetState()
	{
		lastKnownStyle.clear();
		lastKnownEquipment.clear();
		seenProjectiles.clear();
		currentTarget = null;
		overlay.clearAlert();
	}

	@Provides
	LmsHelperConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(LmsHelperConfig.class);
	}

	private boolean isOnLmsWorld()
	{
		int world = client.getWorld();
		for (int lmsWorld : LMS_WORLDS)
		{
			if (world == lmsWorld)
			{
				return true;
			}
		}
		return false;
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event)
	{
		if (event.getGameState() != GameState.LOGGED_IN)
		{
			resetState();
			inLms = false;
			inLmsArena = false;
		}
	}

	// LMS Reward Shop widget IDs (found via Widget Inspector)
	private static final int LMS_REWARD_SHOP_GROUP = 645;
	private static final int LMS_REWARD_SHOP_POINTS_CHILD = 8;

	@Subscribe
	public void onWidgetLoaded(WidgetLoaded event)
	{
		if (!isOnLmsWorld())
		{
			return;
		}

		int groupId = event.getGroupId();

		// Check if this is the LMS reward shop
		if (groupId == LMS_REWARD_SHOP_GROUP)
		{
			log.info("LMS Reward Shop opened!");
			readLmsShopPoints();
		}
	}

	/**
	 * Read LMS points from Justine's reward shop widget.
	 */
	private void readLmsShopPoints()
	{
		try
		{
			Widget pointsWidget = client.getWidget(LMS_REWARD_SHOP_GROUP, LMS_REWARD_SHOP_POINTS_CHILD);
			if (pointsWidget != null && !pointsWidget.isHidden())
			{
				String text = pointsWidget.getText();
				if (text != null && text.contains("Points:"))
				{
					// Text format: "Points: <col=ffffff>33</col>=bA"
					// Extract the number using regex
					Pattern pointsPattern = Pattern.compile("Points:.*?(\\d+)");
					Matcher matcher = pointsPattern.matcher(text);
					if (matcher.find())
					{
						int points = Integer.parseInt(matcher.group(1));
						actualLmsPoints = points;
						log.info("LMS points from shop: {}", points);
					}
				}
			}
		}
		catch (Exception e)
		{
			log.debug("Error reading LMS shop points: {}", e.getMessage());
		}
	}

	@Subscribe
	public void onChatMessage(ChatMessage event)
	{
		// Only process game messages and spam (where LMS messages appear)
		ChatMessageType type = event.getType();
		if (type != ChatMessageType.GAMEMESSAGE && type != ChatMessageType.SPAM)
		{
			return;
		}

		String message = event.getMessage();

		// Strip any color tags from the message
		String cleanMessage = message.replaceAll("<[^>]*>", "");

		// Ignore messages about needing points (e.g., "You need 350 points to claim that reward")
		if (cleanMessage.toLowerCase().contains("you need") && cleanMessage.toLowerCase().contains("point"))
		{
			return;
		}

		// Check for earned points: "You have earned 1 point"
		Matcher earnedMatcher = EARNED_POINTS_PATTERN.matcher(cleanMessage);
		if (earnedMatcher.find())
		{
			try
			{
				int earned = Integer.parseInt(earnedMatcher.group(1));
				totalPoints += earned;
				log.info("Earned {} points this game. Session total: {}", earned, totalPoints);
			}
			catch (NumberFormatException e)
			{
				// Ignore
			}
		}

		// Check for total points: "Total: 31"
		Matcher totalMatcher = LMS_TOTAL_PATTERN.matcher(cleanMessage);
		if (totalMatcher.find())
		{
			try
			{
				String pointsStr = totalMatcher.group(1).replace(",", "");
				int points = Integer.parseInt(pointsStr);
				if (points >= 0)
				{
					actualLmsPoints = points;
					log.info("LMS total points detected: {}", points);
				}
			}
			catch (NumberFormatException e)
			{
				// Ignore parsing errors
			}
		}
	}

	@Subscribe
	public void onGameTick(GameTick event)
	{
		if (client.getGameState() != GameState.LOGGED_IN)
		{
			return;
		}

		// Update LMS status
		boolean onLmsWorld = isOnLmsWorld();
		inLms = onLmsWorld;

		// Check if in LMS arena - LMS uses instanced areas with Y > 5000
		Player localPlayer = client.getLocalPlayer();
		if (localPlayer != null && onLmsWorld)
		{
			WorldPoint wp = localPlayer.getWorldLocation();
			inLmsArena = wp != null && wp.getY() > LMS_INSTANCE_Y_MIN;
		}
		else
		{
			inLmsArena = false;
		}

		// Detect game end (left arena)
		if (wasInArena && !inLmsArena)
		{
			onGameEnd();
		}
		wasInArena = inLmsArena;

		// Process combat when on LMS world (more lenient - don't require arena check for alerts)
		if (!onLmsWorld)
		{
			return;
		}

		if (localPlayer == null)
		{
			return;
		}

		// Check equipment of players targeting us (only when THEY are attacking US)
		for (Player player : client.getPlayers())
		{
			if (player == null || player == localPlayer)
			{
				continue;
			}

			Actor playerTarget = player.getInteracting();
			// Only check if this player is actually targeting/attacking us
			if (playerTarget == localPlayer)
			{
				if (config.showGearSwitchAlert())
				{
					checkEquipmentChange(player);
				}
			}
		}
	}

	/**
	 * Called when a game ends.
	 */
	private void onGameEnd()
	{
		log.info("LMS game ended.");
		gamesPlayed++;
		resetState();
	}

	@Subscribe
	public void onInteractingChanged(InteractingChanged event)
	{
		// Track who we're targeting for gear switch detection
		if (event.getSource() == client.getLocalPlayer())
		{
			Actor target = event.getTarget();
			if (target instanceof Player)
			{
				currentTarget = (Player) target;
				lastAlertedStyle = null;
			}
			else if (target == null)
			{
				currentTarget = null;
			}
		}
	}

	@Subscribe
	public void onProjectileMoved(ProjectileMoved event)
	{
		// Be more lenient - work on any LMS world
		if (!config.showAttackStyleAlert() || !isOnLmsWorld())
		{
			return;
		}

		Projectile projectile = event.getProjectile();
		int projectileId = projectile.getId();

		int hash = System.identityHashCode(projectile);
		if (seenProjectiles.contains(hash))
		{
			return;
		}
		seenProjectiles.add(hash);

		if (seenProjectiles.size() > 100)
		{
			seenProjectiles.clear();
		}

		Player localPlayer = client.getLocalPlayer();
		if (localPlayer == null)
		{
			return;
		}

		Actor target = projectile.getInteracting();
		if (target != localPlayer)
		{
			return;
		}

		CombatStyle style = CombatStyle.UNKNOWN;

		if (RANGED_PROJECTILES.contains(projectileId))
		{
			style = CombatStyle.RANGED;
		}
		else if (MAGIC_PROJECTILES.contains(projectileId))
		{
			style = CombatStyle.MAGIC;
		}

		if (style != CombatStyle.UNKNOWN)
		{
			triggerAlert("Incoming", style, true);
		}
	}

	@Subscribe
	public void onAnimationChanged(AnimationChanged event)
	{
		if (!isOnLmsWorld())
		{
			return;
		}

		Actor actor = event.getActor();

		if (!(actor instanceof Player))
		{
			return;
		}

		Player player = (Player) actor;
		Player localPlayer = client.getLocalPlayer();

		if (localPlayer == null || player == localPlayer)
		{
			return;
		}

		Actor playerTarget = player.getInteracting();
		if (playerTarget != localPlayer)
		{
			return;
		}

		// Check equipment immediately when they animate (faster than waiting for game tick)
		if (config.showGearSwitchAlert())
		{
			checkEquipmentChange(player);
		}

		int animationId = player.getAnimation();
		if (animationId == -1)
		{
			return;
		}

		if (!config.showAttackStyleAlert())
		{
			return;
		}

		CombatStyle attackStyle = getAnimationCombatStyle(animationId);
		if (attackStyle == CombatStyle.UNKNOWN)
		{
			return;
		}

		String playerName = player.getName();
		if (playerName == null)
		{
			playerName = "Enemy";
		}

		triggerAlert(playerName, attackStyle, false);
	}

	private void triggerAlert(String playerName, CombatStyle style, boolean isProjectile)
	{
		long now = System.currentTimeMillis();

		if (now - lastAlertTime < ALERT_COOLDOWN_MS)
		{
			return;
		}

		if (style == lastAlertedStyle)
		{
			return;
		}

		lastAlertedStyle = style;
		lastAlertTime = now;

		String message;
		if (isProjectile)
		{
			message = style.getName() + " incoming!";
		}
		else
		{
			message = playerName + " attacks with " + style.getName() + "!";
		}

		// Build sub message with counter advice
		StringBuilder subMsg = new StringBuilder();
		subMsg.append("PRAY ").append(style.getName().toUpperCase()).append("!");

		if (config.showCounterAdvice())
		{
			subMsg.append(" Attack with ").append(style.getCounterStyles()).append("!");
		}

		log.info("Showing alert: {} - {}", message, subMsg);
		overlay.showAlert(message, subMsg.toString(), style);
	}

	private void checkEquipmentChange(Player player)
	{
		if (player == null || player.getName() == null)
		{
			return;
		}

		String playerName = player.getName();
		int[] currentEquipment = getPlayerEquipment(player);

		if (currentEquipment == null)
		{
			return;
		}

		int[] previousEquipment = lastKnownEquipment.get(playerName);
		lastKnownEquipment.put(playerName, currentEquipment.clone());

		if (previousEquipment == null)
		{
			CombatStyle initialStyle = WeaponData.detectStyleFromEquipment(currentEquipment);
			lastKnownStyle.put(playerName, initialStyle);
			return;
		}

		boolean weaponChanged = false;
		int weaponSlot = KitType.WEAPON.ordinal();
		if (currentEquipment.length > weaponSlot && previousEquipment.length > weaponSlot)
		{
			if (currentEquipment[weaponSlot] != previousEquipment[weaponSlot])
			{
				weaponChanged = true;
			}
		}

		if (weaponChanged)
		{
			CombatStyle newStyle = WeaponData.detectStyleFromEquipment(currentEquipment);
			CombatStyle oldStyle = lastKnownStyle.getOrDefault(playerName, CombatStyle.UNKNOWN);

			lastKnownStyle.put(playerName, newStyle);

			if (newStyle != CombatStyle.UNKNOWN && newStyle != oldStyle)
			{
				showGearSwitchAlert(playerName, newStyle);
			}
		}
	}

	private void showGearSwitchAlert(String playerName, CombatStyle style)
	{
		long now = System.currentTimeMillis();

		if (now - lastAlertTime < ALERT_COOLDOWN_MS)
		{
			return;
		}

		lastAlertTime = now;
		lastAlertedStyle = style;

		String message = playerName + " switched to " + style.getName() + "!";

		// Build sub message with counter advice
		StringBuilder subMsg = new StringBuilder();
		subMsg.append("PRAY ").append(style.getName().toUpperCase()).append("!");

		if (config.showCounterAdvice())
		{
			subMsg.append(" Attack with ").append(style.getCounterStyles()).append("!");
		}

		overlay.showAlert(message, subMsg.toString(), style);
	}

	private CombatStyle getAnimationCombatStyle(int animationId)
	{
		if (MELEE_ANIMATIONS.contains(animationId))
		{
			return CombatStyle.MELEE;
		}

		if (RANGED_ANIMATIONS.contains(animationId))
		{
			return CombatStyle.RANGED;
		}

		if (MAGIC_ANIMATIONS.contains(animationId))
		{
			return CombatStyle.MAGIC;
		}

		return CombatStyle.UNKNOWN;
	}

	private int[] getPlayerEquipment(Player player)
	{
		if (player == null)
		{
			return null;
		}

		PlayerComposition composition = player.getPlayerComposition();
		if (composition == null)
		{
			return null;
		}

		int[] equipment = new int[KitType.values().length];
		for (int i = 0; i < KitType.values().length; i++)
		{
			try
			{
				equipment[i] = composition.getEquipmentId(KitType.values()[i]);
			}
			catch (Exception e)
			{
				equipment[i] = -1;
			}
		}

		return equipment;
	}
}
