package com.sm10259.queues.commands;

import org.bukkit.command.CommandSender;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;

@CommandInfo(aliases = {"info", "i"}, description = "Show plugin information.",
	permission = "info", usage = "", canUseInConsole = true, canUseInCommandBlock = true)
public class Info extends QueueCommand
{
	@Override
	public void onCommand(CommandSender sender, String[] args)
	{
		Feedback.message(String.format("%s version %s. %s",
				AttractionQueues.getInstance().getName(),
				AttractionQueues.getInstance().getDescription().getVersion(),
				AttractionQueues.getInstance().getDescription().getDescription()))
			.hasError(false)
			.sender(sender)
			.sendFeedback();
		
		return;
	}
}
