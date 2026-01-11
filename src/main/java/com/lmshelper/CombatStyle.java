package com.lmshelper;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import java.awt.Color;

/**
 * Represents the three combat styles in OSRS and their relationships.
 */
@Getter
@RequiredArgsConstructor
public enum CombatStyle
{
    MELEE("Melee", "range or mage", new Color(255, 100, 100)),
    RANGED("Ranged", "melee or mage", new Color(100, 255, 100)),
    MAGIC("Magic", "melee or range", new Color(100, 150, 255)),
    UNKNOWN("Unknown", "unknown", Color.GRAY);

    private final String name;
    private final String counterStyles;
    private final Color color;
}
