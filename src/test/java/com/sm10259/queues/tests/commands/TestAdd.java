package com.sm10259.queues.tests.commands;

import org.bukkit.configuration.file.FileConfiguration;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import com.sm10259.queues.AttractionQueues;

import static org.junit.jupiter.api.Assertions.assertTrue;

import be.seeseemelk.mockbukkit.MockBukkit;
import be.seeseemelk.mockbukkit.ServerMock;
import be.seeseemelk.mockbukkit.entity.PlayerMock;

public class TestAdd
{
    private ServerMock server;
    private AttractionQueues plugin;
    private PlayerMock player;
    
    private FileConfiguration config;

    @Before
    public void setUp()
    {
        // Start the mock server.
        server = MockBukkit.mock();
        
        // Load the plugin.
        plugin = MockBukkit.load(AttractionQueues.class);
        
        // Load the config.
        setConfig(plugin.getConfig());
        
        player = server.addPlayer();
    }

    @After
    public void tearDown()
    {
    	// Stop the mock server.
    	MockBukkit.unload();
    }
    
    @Test
    public void Test_Add_NoPermissions_Fails()
    {
    	player.performCommand("queue add");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Add_NoArgs_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.add", true);
    	
    	player.performCommand("queue add");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Add_OneArg_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.add", true);
    	
    	player.performCommand("queue add foo");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Add_TwoArg_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.add", true);
    	
    	player.performCommand("queue add foo command");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Add_DoesNotExists_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.add", true);
    	
    	player.performCommand("queue add foo command bar");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueNotFound));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Add()
    {
    	// Grant permission.
    	player.addAttachment(plugin, "attractionqueues.add", true);
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	// Create the queue.
    	player.performCommand("queue create foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Add a command.
    	player.performCommand("queue add foo command bar");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCommandAdded));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Add_Multiple()
    {
    	// Grant permission.
    	player.addAttachment(plugin, "attractionqueues.add", true);
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	// Create the queue.
    	player.performCommand("queue create foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Add a command.
    	player.performCommand("queue add foo command bar");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCommandAdded));
    	player.assertNoMoreSaid();
    	
    	// Add a second command.
    	player.performCommand("queue add foo command baz");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCommandAdded));
    	player.assertNoMoreSaid();
    }

	public FileConfiguration getConfig() {
		return config;
	}

	public void setConfig(FileConfiguration config) {
		this.config = config;
	}
}
