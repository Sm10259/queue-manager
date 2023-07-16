package com.sm10259.queues;

import java.io.File;
import java.util.List;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import com.sm10259.queues.utils.Feedback;

public class WaitTimeManager
{
	private AttractionQueues plugin;
	
	public void getWaitTime(Player player, String name)
	{
		setPlugin(AttractionQueues.getInstance());
		
		// Get the queue file.
		File file = new File(AttractionQueues.getInstance().getDataFolder() + File.separator + "queues" + File.separator + name + ".yml");
		
		// Queue does not exist.
		if(!file.exists())
		{
			Feedback.message(AttractionQueues.getStrings().queueNotFound)
				.hasError(true)
				.sender((CommandSender) player)
				.sendFeedback();
			return;
		}
		
		// Loading the config and retrieving the player list
		FileConfiguration config = YamlConfiguration.loadConfiguration(file);
		List<String> playerList = config.getStringList("players");
		
		int queueSize = playerList.size();
		
		if(queueSize < 1.0)
		{
			Feedback.message("No wait.")
				.hasError(false)
				.sender((CommandSender) player)
				.sendFeedback();
			
			return;
		}
		
		int groupSize = config.getInt("group_size");
		
		int waiter = config.getInt("waiter");
		
		double groupCount = Math.ceil((double) queueSize / groupSize);
		
		double waitTime = Math.ceil(groupCount * waiter);
		
		if(waitTime > 1.0)
		{
			Feedback.message("Wait Time: " + (int) Math.ceil(waitTime / 60.0) + " minutes.")
				.hasError(false)
				.sender((CommandSender) player)
				.sendFeedback();
		}
		else
		{
			Feedback.message("Wait Time: " + (int) Math.ceil(waitTime / 60.0) + " minute.")
				.hasError(false)
				.sender((CommandSender) player)
				.sendFeedback();
		}
	}

	public AttractionQueues getPlugin() {
		return plugin;
	}

	public void setPlugin(AttractionQueues plugin) {
		this.plugin = plugin;
	}
}