package com.sm10259.queues.tasks;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.QueueManager;
import com.sm10259.queues.utils.Feedback;

public class TaskManager
{
	public AttractionQueues instance;
	public CommandSender sender;
	public String queue;
	
	private TaskManager(String _queue)
	{
		this.queue = _queue;
	}
	
	public static TaskManager newQueue(String _queue)
	{
		return new TaskManager(_queue);
	}
	
	public TaskManager newSender(CommandSender _sender)
	{
		this.sender = _sender;
		return this;
	}
	
	public TaskManager instance(AttractionQueues _instance)
	{
		this.instance = _instance;
		return this;
	}
	
	// Schedule a command to be run
	public void scheduleCommand(long delay)
	{
		Bukkit.getScheduler().runTaskLater(AttractionQueues.getInstance(), new Runnable()
		{
			public void run()
			{	
				// Get players who will be called in the current group.
				File file = new File(AttractionQueues.getInstance().getDataFolder() + File.separator + "queues" + File.separator + queue + ".yml");
				
				// Loading the config and retrieving the player list.
				FileConfiguration config = YamlConfiguration.loadConfiguration(file);
				List<String> playerList = config.getStringList("players");
				List<String> calledPlayers = config.getStringList("players");
				List<String> commands = config.getStringList("commands");
				
				// Retrieve queue parameters.
				int total_groups = config.getInt("total_groups");
				int group_size = config.getInt("group_size");
				String display_name = config.getString("display_name");
				
				// Calculate current group size.
				int current_group_size = Math.min(group_size, playerList.size());
				
				// Loop through the players at the front of the queue.
				for(int i = 0; i < current_group_size; i++)
				{
					// Get the current player.
					Player player = instance.getServer().getPlayer(playerList.get(i));
					
					// Notify the player that their group has been called.
	        		String msg = AttractionQueues.getInstance().getConfig().getString("messages.group_call");
	        		msg = msg.replace("%queue_name%", display_name);
	        		
	        		Feedback.message(msg)
						.hasError(false)
						.sender((CommandSender)player)
						.sendFeedback();
	        		
	        		// Have the server execute the command(s) associated with the queue.
	        		for(String command : commands)
	        		{
	        			instance.getServer().dispatchCommand(instance.getServer().getConsoleSender(), command);
	        		}
					
					// Record the position of the current player.
					calledPlayers.remove(playerList.get(i));
				}
				
				config.set("players", null);
				
				config.set("players", calledPlayers);
				
				try
				{
					config.save(file);
				}
				catch (IOException e)
				{
					Feedback.message(AttractionQueues.getStrings().internalError)
						.hasError(true)
						.sender(sender)
						.sendFeedback();
					
					e.printStackTrace();
					return;
				}
				
				return;
			}

        }, delay * 20);
	}
	
	// Schedule a queue to be started
	public void scheduleQueueStart(long delay)
	{
		Bukkit.getScheduler().runTaskLater(AttractionQueues.getInstance(), new Runnable()
		{
			public void run()
			{
				new QueueManager(sender).startNoDelay(queue);
				return;
			}

        }, delay * 20);
	}
}
