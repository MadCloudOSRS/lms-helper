package com.lmshelper;

import net.runelite.api.Client;
import net.runelite.client.ui.overlay.OverlayPanel;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayPriority;
import net.runelite.client.ui.overlay.components.LineComponent;
import net.runelite.client.ui.overlay.components.TitleComponent;

import javax.inject.Inject;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;

public class LmsStatsOverlay extends OverlayPanel
{
	private static final int WIDTH_WITH_HINT = 160;
	private static final int WIDTH_COMPACT = 120;
	private static final long HINT_CYCLE_MS = 6000; // 6 seconds per message

	private final Client client;
	private final LmsHelperPlugin plugin;
	private final LmsHelperConfig config;

	private long lmsWorldStartTime = 0;

	@Inject
	public LmsStatsOverlay(Client client, LmsHelperPlugin plugin, LmsHelperConfig config)
	{
		super(plugin);
		this.client = client;
		this.plugin = plugin;
		this.config = config;

		setPosition(OverlayPosition.TOP_LEFT);
		setPriority(OverlayPriority.LOW);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		if (!config.showStatsPanel())
		{
			return null;
		}

		// Show on LMS worlds or when we have session data
		boolean onLmsWorld = plugin.isInLms();
		if (!onLmsWorld && plugin.getGamesPlayed() == 0)
		{
			lmsWorldStartTime = 0;
			return null;
		}

		// Track when we entered LMS world for hint cycling
		if (onLmsWorld && lmsWorldStartTime == 0)
		{
			lmsWorldStartTime = System.currentTimeMillis();
		}

		// Title
		panelComponent.getChildren().add(TitleComponent.builder()
			.text("LMS Helper")
			.color(new Color(255, 200, 0))
			.build());

		// Show actual LMS points or hint text
		int actualPoints = plugin.getActualLmsPoints();
		boolean showingHint = false;
		
		if (actualPoints >= 0)
		{
			panelComponent.getChildren().add(LineComponent.builder()
				.left("Total Points:")
				.leftColor(Color.WHITE)
				.right(String.valueOf(actualPoints))
				.rightColor(new Color(255, 200, 0))
				.build());
		}
		else if (onLmsWorld)
		{
			showingHint = true;
			// Cycle hint text between "Trade Justine" and "Finish a Game" every 6 seconds
			long elapsed = System.currentTimeMillis() - lmsWorldStartTime;
			long cyclePosition = (elapsed / HINT_CYCLE_MS) % 2;
			String hintText = (cyclePosition == 0) ? "Trade Justine" : "Finish a Game";
			panelComponent.getChildren().add(LineComponent.builder()
				.left("Total Points:")
				.leftColor(Color.WHITE)
				.right(hintText)
				.rightColor(Color.GRAY)
				.build());
		}

		// Set panel width based on content
		int panelWidth = showingHint ? WIDTH_WITH_HINT : WIDTH_COMPACT;
		panelComponent.setPreferredSize(new Dimension(panelWidth, 0));

		// Show world info
		if (onLmsWorld)
		{
			panelComponent.getChildren().add(LineComponent.builder()
				.left("World:")
				.leftColor(Color.LIGHT_GRAY)
				.right(String.valueOf(client.getWorld()))
				.rightColor(Color.CYAN)
				.build());
		}

		// Session stats (points earned this RuneLite session)
		if (plugin.getGamesPlayed() > 0)
		{
			panelComponent.getChildren().add(LineComponent.builder()
				.left("")
				.build());

			panelComponent.getChildren().add(LineComponent.builder()
				.left("This Session:")
				.leftColor(Color.WHITE)
				.build());

			panelComponent.getChildren().add(LineComponent.builder()
				.left("Games:")
				.leftColor(Color.LIGHT_GRAY)
				.right(String.valueOf(plugin.getGamesPlayed()))
				.rightColor(Color.CYAN)
				.build());

			panelComponent.getChildren().add(LineComponent.builder()
				.left("Points:")
				.leftColor(Color.LIGHT_GRAY)
				.right("+" + plugin.getTotalPoints())
				.rightColor(new Color(255, 200, 0))
				.build());
		}

		return super.render(graphics);
	}
}
