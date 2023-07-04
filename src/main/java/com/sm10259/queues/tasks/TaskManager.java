package com.sm10259.queues.tasks;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import com.sm10259.queues.AttractionQueues;

public class TaskManager
{
	public AttractionQueues instance;
	public CommandSender sender;
	private static String data;
	
	private TaskManager(String _data)
	{
		this.data = _data;
	}
	
	public static TaskManager newData(String _data)
	{
		return new TaskManager(_data);
	}
	
	public TaskManager newSender(CommandSender _sender)
	{
		this.sender = _sender;
		return this;
	}
	
	public TaskManager instance(AttractionQueues _instance)
	{
		this.instance = _instance;
		return this;
	}
	
	public void scheduleTask(long delay)
	{
		Bukkit.getScheduler().runTaskLater(AttractionQueues.getInstance(), new Runnable()
		{
			public void run()
			{
				((Player) sender).performCommand(data);
				return;
			}

        }, delay * 20);
	}
}
