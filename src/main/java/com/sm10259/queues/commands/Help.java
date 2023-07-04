package com.sm10259.queues.commands;

import java.util.ArrayList;

import org.apache.commons.lang.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;

@CommandInfo(aliases = {"help", "h"}, description = "Show all available commands",
	permission = "help", usage = "[page]", canUseInConsole = true, canUseInCommandBlock = true)
public class Help extends QueueCommand
{
	@Override
	public void onCommand(CommandSender sender, String[] args)
	{
		int page = 1;
        if (args.length > 0)
        {
            try
            {
                page = Integer.parseInt(args[0]);
            }
            catch (NumberFormatException ex)
            {
            	Feedback.message(AttractionQueues.getStrings().commandInferiorZero)
					.hasError(true)
					.sender(sender)
					.sendCommandFeedback();
                return;
            }
        }
        
        ArrayList<String> commandList = new ArrayList<String>();
        for (QueueCommand gcmd : AttractionQueues.getCommandManager().getCommands())
        {
            CommandInfo info = gcmd.getClass().getAnnotation(CommandInfo.class);
            commandList.add(ChatColor.GRAY + "- " + ChatColor.GREEN + "/queue "
                    + StringUtils.join(info.aliases(), ":") + " "
                    + info.usage() + ChatColor.WHITE + " - "
                    + ChatColor.GRAY + info.description());
        }
        
        int commandListLength = AttractionQueues.getCommandManager().getCommands().size();
        int maxItemsPerPage = 6;
        int totalPages = 1;
        
        for (int i = 0; i < commandListLength / maxItemsPerPage; i++)
        {
        	totalPages++;
        }

        if (commandListLength % maxItemsPerPage == 0)
        {
        	totalPages--;
        }

        if (page > totalPages)
        {
            if (totalPages > 1)
            {
            	Feedback.message("There are only " + totalPages + " pages.")
					.hasError(true)
					.sender(sender)
					.sendFeedback();
            }
            
            else
            {
            	Feedback.message("There is only 1 page.")
					.hasError(true)
					.sender(sender)
					.sendFeedback();
            }
            
            return;
        }
        
        int currentItem = ((page * maxItemsPerPage) - maxItemsPerPage);
        
        // Print help menu header
        Feedback.message(ChatColor.WHITE + "AttractionQueues Help Menu")
			.sender(sender)
			.sendGenericFeedback();
        
        Feedback.message(ChatColor.WHITE + "Page " + page + " of " + totalPages)
			.sender(sender)
			.sendGenericFeedback();

        if (totalPages == 0)
        {
        	Feedback.message(AttractionQueues.getStrings().commandNoData)
				.hasError(true)
				.sender(sender)
				.sendFeedback();
        }
        
        else
        {
        	for (int i = currentItem; i < (currentItem + maxItemsPerPage); i++)
        	{
        		if (!(i >= commandListLength))
        		{
        			Feedback.message(commandList.get(i))
    					.hasError(true)
    					.sender(sender)
    					.sendGenericFeedback();
        		}
        	}
        }
        
		return;
	}

}