package com.sm10259.queues.commands;

import java.io.File;
import java.io.IOException;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;
import com.sm10259.queues.utils.Numeric;

/*
 * Edit a queue
 * Alias: modify
 */
@CommandInfo(description = "Edit a queue", usage = "<name> <property> <value>", aliases = {"edit", "modify"},
	permission = "edit", canUseInConsole = true, canUseInCommandBlock = true)
public class Edit extends QueueCommand
{
	@Override
	public void onCommand(CommandSender sender, String[] args)
	{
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
		
		// Name property cannot be edited.
		if(args[1].equalsIgnoreCase("name")
				|| args[1].equalsIgnoreCase("commands")
				|| args[1].equalsIgnoreCase("players")
				|| args[1].equalsIgnoreCase("enabled")
				|| args[1].equalsIgnoreCase("active"))
		{
			Feedback.message("The '"+ args[1].toLowerCase() +"' property cannot be edited.")
				.hasError(true)
				.sender(sender)
				.sendFeedback();
		
			return;
		}
		
		// Convert booleans to boolean
		if(args[2].equalsIgnoreCase("true"))
		{
			config.set(args[1], true);
		}
		else if(args[2].equalsIgnoreCase("false"))
		{
			config.set(args[1], false);
		}
		else if(new Numeric().isNumeric(args[2]))
		{
			config.set(args[1], Integer.parseInt(args[2]));
		}
		else
		{
			// Set the data property.
			String value = "";
			for(int i = 2; i < args.length; i++)
			{
				value = (new StringBuilder()).append(value).append(args[i] + " ").toString();
			}
			
			config.set(args[1], value);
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
