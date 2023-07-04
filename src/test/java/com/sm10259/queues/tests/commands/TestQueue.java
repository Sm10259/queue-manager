package com.sm10259.queues.tests.commands;

import org.bukkit.configuration.file.FileConfiguration;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import com.sm10259.queues.AttractionQueues;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import be.seeseemelk.mockbukkit.MockBukkit;
import be.seeseemelk.mockbukkit.ServerMock;
import be.seeseemelk.mockbukkit.entity.PlayerMock;

public class TestQueue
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
        config = plugin.getConfig();
        
        player = server.addPlayer();
    }

    @After
    public void tearDown()
    {
    	// Stop the mock server.
    	MockBukkit.unload();
    }
    
    @Test
    public void Test_Queue_NoPermissions()
    {
    	player.performCommand("queue");
    	
    	assertTrue(player.nextMessage().contains("AttractionQueues Help Menu"));
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Queue_CommandNotFound()
    {
    	player.performCommand("queue test");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandNotFound));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Queue_One_Permission()
    {
    	// Grand permission
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	player.performCommand("queue");
    	
    	assertTrue(player.nextMessage().contains("AttractionQueues Help Menu"));
    	assertFalse(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Queue_Some_Permissions()
    {
    	// Grand permissions
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	player.addAttachment(plugin, "attractionqueues.delete", true);
    	player.addAttachment(plugin, "attractionqueues.help", true);
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	player.addAttachment(plugin, "attractionqueues.list", true);
    	player.addAttachment(plugin, "attractionqueues.leave", true);
    	
    	player.performCommand("queue");
    	
    	assertTrue(player.nextMessage().contains("AttractionQueues Help Menu"));
    	assertTrue(player.nextMessage().contains("/queue create"));
    	assertTrue(player.nextMessage().contains("/queue delete"));
    	assertTrue(player.nextMessage().contains("/queue help"));
    	assertTrue(player.nextMessage().contains("/queue join"));
    	assertTrue(player.nextMessage().contains("/queue leave"));
    	assertTrue(player.nextMessage().contains("/queue list"));
    	
    	// Triggered new page
    	assertTrue(player.nextMessage().contains("Use /queue help 2 for the next page."));
    	player.assertNoMoreSaid();
    }
}
