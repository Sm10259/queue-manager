package com.sm10259.queues.commands;

import java.io.File;
import java.io.IOException;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;

/*
 * Resets a queue
 */
@CommandInfo(description = "Stops a queue and empties it", usage = "(name|-a)", aliases = {"reset"},
	permission = "reset", canUseInConsole = true, canUseInCommandBlock = true)
public class Reset extends QueueCommand
{
	@Override
	public void onCommand(CommandSender sender, String[] args)
	{
		if(args.length != 1)
		{
			Feedback.message(AttractionQueues.getStrings().commandTooFewArguments)
				.hasError(true)
				.sender(sender)
				.sendFeedback();
			return;
		}
		
		// ./queue reset -a
		if(args[0].equalsIgnoreCase("-a"))
		{
			
		}
		
		// ./queue reset <name>
		else
		{
			reset(args[0], sender);
		}
		return;
	}
	
	public void reset(String queue_name, CommandSender sender)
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
		
		// Clearing player list
		config.set("players", null);
		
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
		
		Feedback.message(AttractionQueues.getStrings().queueReset)
			.hasError(false)
			.sender(sender)
			.sendFeedback();
		
		return;
	}
}
