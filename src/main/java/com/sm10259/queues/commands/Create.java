package com.sm10259.queues.commands;

import java.io.File;
import java.io.IOException;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;
import com.sm10259.queues.utils.Files;

/*
 * Create a queue
 * Alias: new
 */
@CommandInfo(description = "Create a queue", usage = "<name> <type> <data>", aliases = {"create", "new"},
	permission = "create", canUseInConsole = true, canUseInCommandBlock = true)
public class Create extends QueueCommand
{	
	@Override
	public void onCommand(CommandSender sender, String[] args)
	{
		if(args.length < 3)
		{
			Feedback.message(AttractionQueues.getStrings().commandTooFewArguments)
				.hasError(true)
				.sender(sender)
				.sendCommandFeedback();
			return;
		}
		
		// If the file does not exist create it. Otherwise throw an error
		File file = new File(AttractionQueues.getInstance().getDataFolder() + File.separator + "queues" + File.separator + args[0] + ".yml");
		if(!file.exists())
		{
			new Files().createFile(file);
		}
		else
		{
			String message = "A queue with the name " + args[0] + " already exists";
			Feedback.message(message)
				.hasError(true)
				.sender(sender)
				.sendFeedback();
			
			return;
		}
		
		FileConfiguration config = YamlConfiguration.loadConfiguration(file);
		
		// Store the data
		String data_string = "";
		for(int i = 2; i < args.length; i++)
			data_string = (new StringBuilder()).append(data_string).append(args[i] + " ").toString();
		
		config.set("name", args[0]);
		config.set("type", args[1]);
		config.set("data", data_string);
		
		/*
		 * THIS IS TEMPORARY UNTIL THE GUI IS BUILT
		 */
		// Set default values
		config.set("total_groups", 2);
		config.set("group_size", 10);
		config.set("auto_start", true);
		config.set("start_delay", 10);
		config.set("waiter", 10);
		config.set("enabled", true);
		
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
		
		Feedback.message(AttractionQueues.getStrings().queueCreated)
			.hasError(false)
			.sender(sender)
			.sendFeedback();
		
		return;
	}
}
