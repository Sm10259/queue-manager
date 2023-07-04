package com.sm10259.queues.commands;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;

/*
 * Leave a queue
 * Alias: exit, kick
 */
@CommandInfo(description = "Leave a queue", usage = "<name> [player]", aliases = {"leave", "exit", "kick"},
	permission = "leave", canUseInConsole = true, canUseInCommandBlock = true)
public class Leave extends QueueCommand
{
	
	@Override
	public void onCommand(CommandSender sender, String[] args)
	{
		// Player not specified
		// ./queue leave <queue name>
		if(args.length == 1 && sender instanceof Player)
		{
			leave(args[0], sender.getName(), sender);
			return;
		}
				
		// Player specified
		// ./queue leave <queue name> [player]
		else if(args.length == 2)
		{
			leave(args[0], args[1], sender);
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
	
	// Remove a player from the queue
	public void leave(String queue_name, String player, CommandSender sender)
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
				playerList.remove(i);
				config.set("players", playerList);
				
				try {
					config.save(file);
				} catch (IOException e) {
					Feedback.message(AttractionQueues.getStrings().internalError)
						.hasError(true)
						.sender(sender)
						.sendFeedback();
					e.printStackTrace();
					return;
				}
				
				Feedback.message("Successfully left "+queue_name+".")
					.hasError(false)
					.sender(sender)
					.sendFeedback();
				return;
			}
		}
		
		Feedback.message(AttractionQueues.getStrings().notInQueue)
			.hasError(true)
			.sender(sender)
			.sendFeedback();
		return;
	}
}
