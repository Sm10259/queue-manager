package com.sm10259.queues.commands;

import java.io.File;

import org.bukkit.command.CommandSender;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.QueueManager;
import com.sm10259.queues.utils.Feedback;

/*
 * Starts the given queue
 * countdown
 */
@CommandInfo(description = "Starts a queue", usage = "<name>", aliases = {"start"},
	permission = "start", canUseInConsole = true, canUseInCommandBlock = true)
public class Start extends QueueCommand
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
		
		// Load queue file
		File file = new File(AttractionQueues.getInstance().getDataFolder() + File.separator + "queues" + File.separator + args[0] + ".yml");
		if(!file.exists())
		{
			Feedback.message(AttractionQueues.getStrings().queueNotFound)
				.hasError(true)
				.sender(sender)
				.sendFeedback();
			return;
		}
		
		new QueueManager(sender).start(args[0]);
		
		return;
	}
}
