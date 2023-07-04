package com.sm10259.queues.commands;

import java.io.File;

import org.bukkit.command.CommandSender;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;

/*
 * Delete a queue
 * Alias: remove
 */
@CommandInfo(description = "Delete a queue", usage = "<name>", aliases = {"delete", "remove"},
	permission = "delete", canUseInConsole = true, canUseInCommandBlock = true)
public class Delete extends QueueCommand
{
	
	@Override
	public void onCommand(CommandSender sender, String[] args)
	{
		if(args.length != 1)
		{
			Feedback.message(AttractionQueues.getStrings().commandTooFewArguments)
				.hasError(true)
				.sender(sender)
				.sendCommandFeedback();
			
			return;
		}
		
		// ./queue delete <name>
		File file = new File(AttractionQueues.getInstance().getDataFolder() + File.separator + "queues" + File.separator + args[0] + ".yml");
		if(file.delete())
		{
			Feedback.message(AttractionQueues.getStrings().queueRemoved)
				.hasError(false)
				.sender(sender)
				.sendFeedback();
			
			return;
		}
		else
		{
			Feedback.message(AttractionQueues.getStrings().internalError)
				.hasError(true)
				.sender(sender)
				.sendFeedback();
			return;
		}
	}
}
