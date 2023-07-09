package com.sm10259.queues.events;

import org.bukkit.block.Block;
import org.bukkit.block.Sign;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.WaitTimeManager;
import com.sm10259.queues.commands.Join;
import com.sm10259.queues.commands.Leave;

public class EventListener implements Listener
{
	private AttractionQueues plugin;
	
	public EventListener(AttractionQueues plugin)
	{
		this.plugin = plugin;
	}
	
	// On join from sign
	@EventHandler
	public void onPlayerInteract(PlayerInteractEvent e)
	{	
		if(e.getAction() != Action.RIGHT_CLICK_BLOCK)
		{
			return;
		}
		
		Block block = e.getClickedBlock();
		
		if(!block.getType().name().contains("_SIGN"))
		{
			return;
		}
		
		Sign sign = (Sign) block.getState();
		Player player = e.getPlayer();
		
		if (sign.getLine(0).equalsIgnoreCase("§1[Queue]"))
		{
			String name = sign.getLine(1);
			new Join().join(name, e.getPlayer().getName(), (CommandSender) e.getPlayer());
			
			return;
		}
		
		if (sign.getLine(0).equalsIgnoreCase("§1[Wait Time]"))
		{
			String name = sign.getLine(1);
			new WaitTimeManager().getWaitTime(player, name);
			
			return;
		}
	}
	
	// On player quit
	@EventHandler
	public void onPlayerQuit(PlayerQuitEvent e)
	{
		Player p = e.getPlayer();
		
		//new Leave().onCommand(p, null);
	}
}
