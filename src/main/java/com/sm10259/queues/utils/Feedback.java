package com.sm10259.queues.utils;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;

public class Feedback
{
	private String message;
	private CommandSender sender;
	private boolean hasError = false;
	
	private Feedback(String _message)
	{
        this.message = _message;
    }
	
	public static Feedback message(String _message)
	{
        return new Feedback(_message);
    }

	
	public Feedback sender(CommandSender _sender)
	{
		this.sender = _sender;
        return this;
	}
	
	public Feedback hasError(boolean _hasError)
	{
        this.hasError = _hasError;
        return this;
    }
	
	// Send feedback with plugin name appended
	public void sendFeedback()
	{
		sender.sendMessage(ChatColor.GRAY + "[" + ChatColor.YELLOW + "Queues" + ChatColor.GRAY + "] "
                + (hasError ? ChatColor.RED : ChatColor.GREEN) + message);
    }
	
	// Send feedback in either red or green depending on error property.
	public void sendCommandFeedback()
	{
        sender.sendMessage((hasError ? ChatColor.RED : ChatColor.GREEN) + message);
    }
	
	// Send feedback with no display modifiers.
	public void sendGenericFeedback()
	{
		sender.sendMessage(message);
	}
}
