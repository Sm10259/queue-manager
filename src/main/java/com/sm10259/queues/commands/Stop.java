package com.sm10259.queues.commands;

import org.bukkit.command.CommandSender;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;

/*
 * Stops the given queue
 * Alias: pause
 */
@CommandInfo(description = "Stops a queue, but does not empty it", usage = "<name>", aliases = {"stop", "pause"},
	permission = "stop", canUseInConsole = true, canUseInCommandBlock = true)
public class Stop extends QueueCommand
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
		
		return;
	}
}
