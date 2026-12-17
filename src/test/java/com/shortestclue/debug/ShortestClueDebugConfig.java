package com.shortestclue.debug;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(ShortestClueDebugConfig.GROUP)
public interface ShortestClueDebugConfig extends Config
{
	String GROUP = "shortestcluedebug";

	@ConfigItem(
		keyName = "showDebugMapIcons",
		name = "Show clue icons on world map",
		description = "Draws an icon on the world map at each clue destination currently filtered in the picker. Clicking an icon sets that clue as the active fake clue.",
		position = 0
	)
	default boolean showDebugMapIcons()
	{
		return false;
	}
}
