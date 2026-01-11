package com.lmshelper;

import net.runelite.api.Client;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayPriority;

import javax.inject.Inject;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class LmsHelperOverlay extends Overlay
{
	private final Client client;
	private final LmsHelperConfig config;

	private String currentMessage = "";
	private String subMessage = "";
	private Color currentColor = Color.WHITE;
	private long messageExpireTime = 0;
	private long messageStartTime = 0;

	@Inject
	public LmsHelperOverlay(Client client, LmsHelperConfig config)
	{
		this.client = client;
		this.config = config;

		setPosition(OverlayPosition.DYNAMIC);
		setLayer(OverlayLayer.ABOVE_WIDGETS);
		setPriority(OverlayPriority.HIGHEST);
	}

	/**
	 * Display an alert message on screen.
	 */
	public void showAlert(String message, String subText, CombatStyle style)
	{
		this.currentMessage = message;
		this.subMessage = subText;
		this.messageStartTime = System.currentTimeMillis();
		this.messageExpireTime = this.messageStartTime + (config.alertDuration() * 1000L);

		switch (style)
		{
			case MELEE:
				this.currentColor = config.meleeColor();
				break;
			case RANGED:
				this.currentColor = config.rangedColor();
				break;
			case MAGIC:
				this.currentColor = config.magicColor();
				break;
			default:
				this.currentColor = Color.WHITE;
		}
	}

	/**
	 * Clear the current alert.
	 */
	public void clearAlert()
	{
		this.currentMessage = "";
		this.subMessage = "";
		this.messageExpireTime = 0;
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		long now = System.currentTimeMillis();

		if (now > messageExpireTime || currentMessage.isEmpty())
		{
			return null;
		}

		// Calculate fade effect
		float alpha = 1.0f;
		long elapsed = now - messageStartTime;
		long duration = messageExpireTime - messageStartTime;
		if (duration > 0 && elapsed > duration * 0.7)
		{
			alpha = 1.0f - ((float)(elapsed - duration * 0.7) / (duration * 0.3f));
			if (alpha < 0) alpha = 0;
		}

		int screenWidth = client.getCanvasWidth();
		int screenHeight = client.getCanvasHeight();

		// Fonts
		int baseFontSize = config.fontSize();
		Font mainFont = new Font("Arial", Font.BOLD, baseFontSize + 4);
		Font subFont = new Font("Arial", Font.BOLD, baseFontSize);

		graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		// Calculate text dimensions
		graphics.setFont(mainFont);
		FontMetrics mainMetrics = graphics.getFontMetrics();
		int mainTextWidth = mainMetrics.stringWidth(currentMessage);
		int mainTextHeight = mainMetrics.getHeight();

		graphics.setFont(subFont);
		FontMetrics subMetrics = graphics.getFontMetrics();
		int subTextWidth = subMetrics.stringWidth(subMessage);
		int subTextHeight = subMessage.isEmpty() ? 0 : subMetrics.getHeight();

		int centerX = screenWidth / 2;
		int centerY = screenHeight / 4;

		// Apply alpha for fade effect
		int alphaInt = (int)(255 * alpha);
		if (alphaInt < 0) alphaInt = 0;
		if (alphaInt > 255) alphaInt = 255;

		Color fadedMain = new Color(currentColor.getRed(), currentColor.getGreen(), currentColor.getBlue(), alphaInt);
		Color fadedWhite = new Color(255, 255, 255, alphaInt);
		Color fadedBlack = new Color(0, 0, 0, (int)(200 * alpha));

		// Draw main message with shadow
		graphics.setFont(mainFont);
		int mainX = centerX - (mainTextWidth / 2);
		int mainY = centerY - (subTextHeight / 2) + 5;

		// Shadow
		graphics.setColor(fadedBlack);
		graphics.drawString(currentMessage, mainX + 2, mainY + 2);

		// Main text
		graphics.setColor(fadedMain);
		graphics.drawString(currentMessage, mainX, mainY);

		// Draw sub message
		if (!subMessage.isEmpty())
		{
			graphics.setFont(subFont);
			int subStartX = centerX - (subTextWidth / 2);
			int subY = mainY + mainTextHeight + 5;

			// Shadow
			graphics.setColor(fadedBlack);
			graphics.drawString(subMessage, subStartX + 1, subY + 1);

			// Text
			graphics.setColor(fadedWhite);
			graphics.drawString(subMessage, subStartX, subY);
		}

		return null;
	}
}
