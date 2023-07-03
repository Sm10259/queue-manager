package com.sm10259.queuemanager;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.bukkit.plugin.java.JavaPlugin;

public class QueueManager extends JavaPlugin
{
	@Override
	public void onEnable()
	{
		// Load config
		getLogger().info("Loading config.yml");
		saveDefaultConfig();
		getLogger().info("Successfully loaded config.yml");
		
		// Create 'queues' folder
		String location = getDataFolder() + File.separator + "queues";
		
		Path path = Paths.get(location);
		File file = new File(location);
		
		if(!Files.exists(path))
			file.mkdir();
		
		getLogger().info("QueueManger is enabled.");
	}
	
	@Override
	public void onDisable()
	{
		getLogger().info("QueueManager is deactivated.");
	}
}