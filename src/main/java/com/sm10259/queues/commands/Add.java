package com.sm10259.queues.commands;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;

/*
 * Add a command to a queue.
 * Alias: a
 */
@CommandInfo(description = "Add a command to the queue.", usage = "<name> <type> <data>", aliases = {"add", "a"},
	permission = "add", canUseInConsole = true, canUseInCommandBlock = true)
public class Add extends QueueCommand
{
	@Override
	public void onCommand(CommandSender sender, String[] args)
	{
		AttractionQueues.getInstance().getLogger().info("" + args.length);
		// Incorrect amount of arguments, expecting 3.
		if(args.length < 3)
		{
			Feedback.message(AttractionQueues.getStrings().commandTooFewArguments)
				.hasError(true)
				.sender(sender)
				.sendCommandFeedback();
			return;
		}
		
		// Get the queue file.
		File file = new File(AttractionQueues.getInstance().getDataFolder() + File.separator + "queues" + File.separator + args[0] + ".yml");
		
		// Queue does not exist.
		if(!file.exists())
		{
			Feedback.message(AttractionQueues.getStrings().queueNotFound)
				.hasError(true)
				.sender(sender)
				.sendFeedback();
			return;
		}
		
		// Load the configuration.
		FileConfiguration config = YamlConfiguration.loadConfiguration(file);
		List<String> commandList = config.getStringList("commands");
		
		// Set the data property.
		String value = "";
		for(int i = 2; i < args.length; i++)
		{
			value = (new StringBuilder()).append(value).append(args[i] + " ").toString();
		}
		
		if(args[1].equalsIgnoreCase("command"))
		{
			commandList.add(value);
			config.set("commands", "");
			config.set("commands", commandList);
		}
		
		// Try to save the file.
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
		
		Feedback.message(AttractionQueues.getStrings().queueEdited)
		.hasError(false)
		.sender(sender)
		.sendFeedback();
	
	return;
		
	}

}
