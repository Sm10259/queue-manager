package com.sm10259.queues.commands;

import java.io.File;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;

/*
 * List all queues
 * Alias: show
 */
@CommandInfo(description = "List all queues", usage = "", aliases = {"list", "show"},
	permission = "list", canUseInConsole = true, canUseInCommandBlock = true)
public class List extends QueueCommand
{
	
	@Override
	public void onCommand(CommandSender sender, String[] args)
	{	
		// Create 'queues' folder
		String location = AttractionQueues.getInstance().getDataFolder() + File.separator + "queues";
		
		File[] files = new File(location).listFiles();
		
		Feedback.message(ChatColor.LIGHT_PURPLE + "Available queues:")
			.sender(sender)
			.sendGenericFeedback();
		
		// Loop through existing files and print out the filename.
		for (File file : files)
		{
		    if (file.isFile())
		    {
		    	Feedback.message(ChatColor.GREEN + file.getName())
		    		.sender(sender)
		    		.sendGenericFeedback();
		    }
		}
		return;
	}
}
