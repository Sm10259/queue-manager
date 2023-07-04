package com.sm10259.queues;

import java.io.File;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

public class QueueManager
{
	private String queue_name;
	
	public QueueManager(String queue_name)
	{
		this.queue_name = queue_name;
	}
	
	public void start()
	{
		int time;
		int total_groups;
		int group_size;
		
		File file = new File(AttractionQueues.getInstance().getDataFolder() + File.separator + "queues" + File.separator + queue_name + ".yml");
		
		// Loading the config and retrieving the player list
		FileConfiguration config = YamlConfiguration.loadConfiguration(file);
		List<String> playerList = config.getStringList("players");
		
		time = config.getInt("waiter");
		total_groups = config.getInt("total_groups");
		group_size = config.getInt("group_size");
		
		//Bukkit.getScheduler().unT
		//BukkitTask taskID = Bukkit.getScheduler().runTaskLater(AttractionQueues.getInstance(),
		//		() -> run(), time * 20);
		
	}
	
	public void run(CommandSender sender, FileConfiguration config)
	{
		((Player) sender).performCommand(config.getString("data"));
		return;
	}
	
	public void stop()
	{
		
	}
} 
