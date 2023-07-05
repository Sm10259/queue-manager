package com.sm10259.queues;

import java.io.File;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import com.sm10259.queues.tasks.TaskManager;

public class QueueManager
{
	private CommandSender sender;
	
	public QueueManager(CommandSender _sender)
	{
		this.sender = _sender;
	}
	
	public void start(String queue_name)
	{
		int time;
		int total_groups;
		int group_size;
		String data;
		
		File file = new File(AttractionQueues.getInstance().getDataFolder() + File.separator + "queues" + File.separator + queue_name + ".yml");
		
		// Loading the config and retrieving the player list
		FileConfiguration config = YamlConfiguration.loadConfiguration(file);
		List<String> playerList = config.getStringList("players");
		
		time = config.getInt("waiter");
		total_groups = config.getInt("total_groups");
		group_size = config.getInt("group_size");
		data = config.getString("data");
		
		TaskManager.newData(data).newQueue(queue_name).newSender(sender).instance(AttractionQueues.getInstance()).scheduleCommand(time);
	}
	
	public void startNoDelay(String queue_name)
	{
		int time;
		int total_groups;
		int group_size;
		String data;
		
		File file = new File(AttractionQueues.getInstance().getDataFolder() + File.separator + "queues" + File.separator + queue_name + ".yml");
		
		// Loading the config and retrieving the player list
		FileConfiguration config = YamlConfiguration.loadConfiguration(file);
		List<String> playerList = config.getStringList("players");
		
		time = config.getInt("waiter");
		total_groups = config.getInt("total_groups");
		group_size = config.getInt("group_size");
		data = config.getString("data");
		
		TaskManager.newData(data).newQueue(queue_name).newSender(sender).instance(AttractionQueues.getInstance()).scheduleCommand(0);
	}
	
	public void stop()
	{
		
	}
} 
