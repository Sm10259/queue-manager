package com.sm10259.queues.commands;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Vector;
import java.util.logging.Level;

import org.apache.commons.lang.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandException;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.utils.Feedback;

public class CommandManager implements CommandExecutor
{
	private final ArrayList<QueueCommand> cmds;
	
	public CommandManager()
	{
		cmds = new ArrayList<QueueCommand>();
		cmds.add(new Add());
        cmds.add(new Create());
        cmds.add(new Delete());
        cmds.add(new Edit());
        cmds.add(new Help());
        cmds.add(new Info());
        cmds.add(new Join());
        cmds.add(new Leave());
        cmds.add(new List());
        cmds.add(new Reset());
        cmds.add(new Start());
        cmds.add(new Stop());
	}
	
	public boolean onCommand(CommandSender sender, Command cmd, String alias, String[] args)
	{
		if (cmd.getName().equalsIgnoreCase("queue")
				|| cmd.getName().equalsIgnoreCase("queues")
				|| cmd.getName().equalsIgnoreCase("boardinggroup")
				|| cmd.getName().equalsIgnoreCase("virtualqueue")
				|| cmd.getName().equalsIgnoreCase("vq"))
		{
			if (args.length == 0)
			{
				Feedback.message(String.format("%s version %s. For help, use /queue help",
						AttractionQueues.getInstance().getName(),
						AttractionQueues.getInstance().getDescription().getVersion()))
					.hasError(false)
					.sender(sender)
					.sendFeedback();
				return true;
				
				/*
				int timer = 0;
				Feedback.message(ChatColor.WHITE + "AttractionQueues Help Menu")
	    			.hasError(false)
	    			.sender(sender)
	    			.sendFeedback();
				
                for (QueueCommand gcmd : cmds)
                {
                	
                	CommandInfo info = gcmd.getClass().getAnnotation(CommandInfo.class);
                    if (sender.hasPermission("attractionqueues." + info.permission()))
                    {
                    	Feedback.message(ChatColor.GRAY + "- " + ChatColor.GREEN + "/queue "
                                + StringUtils.join(info.aliases(), "|") + getCommandUsage(info) + ChatColor.WHITE + " - "
                                + ChatColor.GRAY + info.description())
                			.hasError(false)
                			.sender(sender)
                			.sendCommandFeedback();
                    	
                        timer++;
                    }
                    
                    if (timer > 5)
                    {
                    	Feedback.message("Use /queue help 2 for the next page.")
                			.hasError(false)
                			.sender(sender)
                			.sendFeedback();
                        break;
                    }
                }
                
                if (timer == 0)
                {
                	Feedback.message(AttractionQueues.getStrings().permissionGeneral)
                		.hasError(true)
                		.sender(sender)
                		.sendFeedback();
                }
                
                return true;
                */
			}
			
			QueueCommand wanted = null;
			
			for (QueueCommand gcmd : cmds)
			{
                CommandInfo info = gcmd.getClass().getAnnotation(CommandInfo.class);
                for (String label : info.aliases())
                {
                    if (label.equals(args[0]))
                    {
                        wanted = gcmd;
                        break;
                    }
                }
            }
			
			if (wanted == null)
			{
				Feedback.message(AttractionQueues.getStrings().commandNotFound)
					.hasError(true)
					.sender(sender)
					.sendCommandFeedback();
                return true;
            }
			
			if (!sender.hasPermission("attractionqueues." + wanted.getClass().getAnnotation(CommandInfo.class).permission()))
			{
				Feedback.message(AttractionQueues.getStrings().permissionGeneral)
					.hasError(true)
					.sender(sender)
					.sendFeedback();
                return true;
            }
			
			Vector<String> a = new Vector<String>(Arrays.asList(args));
            a.remove(0);
            args = a.toArray(new String[0]);

            try
            {
                wanted.onCommand(sender, args);
            }
            
            catch (RuntimeException ex)
            {
            	CommandException commandException = new CommandException(ex.getMessage(), ex);
                AttractionQueues.getInstance().getLogger().log(Level.SEVERE, "An exception was encountered", commandException);
                
                Feedback.message(AttractionQueues.getStrings().internalError)
					.hasError(true)
					.sender(sender)
					.sendFeedback();
            }
            
            catch (Exception ex)
            {
                CommandException commandException = new CommandException(ex.getMessage(), ex);
                AttractionQueues.getInstance().getLogger().log(Level.SEVERE, "An exception was encountered", commandException);
                
                Feedback.message(AttractionQueues.getStrings().internalError)
					.hasError(true)
					.sender(sender)
					.sendFeedback();
            }
        }
		
		return true;
	}
	
	public ArrayList<QueueCommand> getCommands()
	{
        return cmds;
    }
	
	private String getCommandUsage(CommandInfo info)
	{
        if (info.usage().equalsIgnoreCase(""))
            return "";
        else
            return " " + info.usage();
    }
}
