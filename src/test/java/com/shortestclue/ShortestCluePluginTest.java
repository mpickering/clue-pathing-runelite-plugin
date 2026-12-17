package com.shortestclue;

import com.shortestclue.debug.ShortestClueDebugPlugin;
import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class ShortestCluePluginTest
{
	@SuppressWarnings("unchecked")
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(ShortestCluePlugin.class, ShortestClueDebugPlugin.class);
		RuneLite.main(args);
	}
}
