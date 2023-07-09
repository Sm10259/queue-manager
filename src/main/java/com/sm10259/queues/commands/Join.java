package com.sm10259.queues.commands;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.tasks.TaskManager;
import com.sm10259.queues.utils.Feedback;

/*
 * Join a queue
 * Alias: j
 */
@CommandInfo(description = "Join a queue", usage = "<queue name> [player]", aliases = {"join", "j"},
	permission = "join", canUseInConsole = true, canUseInCommandBlock = true)
public class Join extends QueueCommand
{
	@Override
	public void onCommand(CommandSender sender, String[] args)
	{
		// Player not specified
		// ./queue join <queue name>
		if(args.length == 1 && sender instanceof Player)
		{
			join(args[0], sender.getName(), sender);
			return;
		}
				
		// Player specified
		// ./queue join <queue name> [player]
		else if(args.length == 2)
		{
			join(args[0], args[1], sender);
			return;
		}
		
		// Unexpected arguments
		else
		{
			Feedback.message(AttractionQueues.getStrings().commandTooFewArguments)
				.hasError(true)
				.sender(sender)
				.sendCommandFeedback();
			return;
		}
	}
	
	// Add a player to the queue
	public void join(String queue_name, String player, CommandSender sender)
	{
		File file = new File(AttractionQueues.getInstance().getDataFolder() + File.separator + "queues" + File.separator + queue_name + ".yml");
		if(!file.exists())
		{
			Feedback.message(AttractionQueues.getStrings().queueNotFound)
				.hasError(true)
				.sender(sender)
				.sendFeedback();
			return;
		}
		
		// Loading the config and retrieving the player list
		FileConfiguration config = YamlConfiguration.loadConfiguration(file);
		List<String> playerList = config.getStringList("players");
		
		// Check if the player has previously joined
		for(int i = 0; i < playerList.size(); i++)
		{
			if(playerList.get(i).equalsIgnoreCase(player))
			{
				Feedback.message(AttractionQueues.getStrings().alreadyInQueue)
					.hasError(true)
					.sender(sender)
					.sendFeedback();
				return;
			}
		}
		
		playerList.add(player);
		config.set("players", "");
		config.set("players", playerList);
		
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
		
		Feedback.message(AttractionQueues.getStrings().queueJoined)
			.hasError(false)
			.sender(sender)
			.sendFeedback();
		
		// If autostart is enabled, spin up a runner
		if(config.getBoolean("auto_start"))
		{
			int delay = config.getInt("start_delay");
			Feedback.message("Waiting "+delay+" seconds to allow more players to join.")
				.hasError(false)
				.sender(sender)
				.sendFeedback();
			TaskManager.newData(queue_name).newQueue(queue_name).newSender(sender).instance(AttractionQueues.getInstance()).scheduleQueueStart(delay);
		}
		
		return;
	}
}