package com.shortestclue;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import net.runelite.api.coords.WorldPoint;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.EventBus;
import net.runelite.client.events.PluginMessage;

/**
 * Sends path and clear requests to the Shortest Path plugin. This is the only
 * place that knows Shortest Path's plugin message names and config keys.
 */
@Singleton
class ShortestPathClient
{
	private static final String NAMESPACE = "shortestpath";

	private final EventBus eventBus;
	private final ConfigManager configManager;

	@Inject
	ShortestPathClient(EventBus eventBus, ConfigManager configManager)
	{
		this.eventBus = eventBus;
		this.configManager = configManager;
	}

	void requestPath(WorldPoint start, Set<WorldPoint> targets, boolean wildernessRequired)
	{
		// Only the identified steps override avoidWilderness; every other path
		// sends back the user's current setting so a prior override doesn't leak.
		String avoidWildernessConfig = configManager.getConfiguration(NAMESPACE, "avoidWilderness");
		boolean avoidWilderness = avoidWildernessConfig == null || Boolean.parseBoolean(avoidWildernessConfig);

		Map<String, Object> data = new HashMap<>();
		data.put("start", start);
		data.put("target", targets);

		Map<String, Object> configOverride = new HashMap<>();
		configOverride.put("avoidWilderness", wildernessRequired ? Boolean.FALSE : avoidWilderness);
		data.put("config", configOverride);
		eventBus.post(new PluginMessage(NAMESPACE, "path", data));
	}

	void clearPath()
	{
		eventBus.post(new PluginMessage(NAMESPACE, "clear", new HashMap<>()));
	}
}
