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

public class TestDelete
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
    public void Test_Delete_NoPermissions_Fails()
    {
    	player.performCommand("queue delete");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Delete_NoArgs_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.delete", true);
    	
    	player.performCommand("queue delete");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Delete_DoesNotExist_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.delete", true);
    	
    	// Delete the non-existing queue
    	player.performCommand("queue delete foo");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().internalError));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Delete()
    {
    	// Grant permissions
    	player.addAttachment(plugin, "attractionqueues.delete", true);
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	// Create the queue
    	player.performCommand("queue create foo bar baz");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Delete the queue
    	player.performCommand("queue delete foo");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueRemoved));
    	player.assertNoMoreSaid();
    }
}
