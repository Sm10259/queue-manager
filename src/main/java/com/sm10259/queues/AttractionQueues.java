package com.sm10259.queues;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.bukkit.event.Listener;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.java.JavaPluginLoader;

import com.sm10259.queues.commands.CommandManager;
import com.sm10259.queues.events.*;
import com.sm10259.queues.strings.*;

public class AttractionQueues extends JavaPlugin implements Listener
{
	private static CommandManager commandManager;
	private static AttractionQueues instance;
	private static StringManager stringManager;
	
	public AttractionQueues()
	{
        super();
    }

    protected AttractionQueues(JavaPluginLoader loader, PluginDescriptionFile descriptionFile, File dataFolder, File file)
    {
        super(loader, descriptionFile, dataFolder, file);
    }
    
	@Override
	public void onEnable()
	{
		instance = this;
		
		stringManager = new StringManager();
		commandManager = new CommandManager();
		
		// Register events
		getServer().getPluginManager().registerEvents(new EventListener(this), this);
		
		// Load config
		getLogger().info("Loading config.yml");
		//saveDefaultConfig();
		saveResource("config.yml", false);
		getLogger().info("Successfully loaded config.yml");
		
		// Create 'queues' folder
		String location = getDataFolder() + File.separator + "queues";
		
		Path path = Paths.get(location);
		File file = new File(location);
		
		if(!Files.exists(path))
			file.mkdir();
		
		getCommand("queue").setExecutor(commandManager);
		/*getCommand("queues").setExecutor(commandManager);
		getCommand("boardinggroup").setExecutor(commandManager);
		getCommand("virtualqueue").setExecutor(commandManager);
		getCommand("vq").setExecutor(commandManager);*/
	}
	
	@Override
	public void onDisable()
	{
		commandManager = null;
		stringManager = null;
	}
	
	public static CommandManager getCommandManager()
    {
        return commandManager;
    }
	
	public static AttractionQueues getInstance()
	{
        return instance;
    }
	
	public static StringManager getStringManager()
	{
        return stringManager;
    }

    public static Strings getStrings()
    {
        return getStringManager().getStrings();
    }
}