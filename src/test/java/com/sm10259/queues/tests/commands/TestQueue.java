package com.sm10259.queues.tests.commands;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import com.sm10259.queues.AttractionQueues;

import static org.junit.jupiter.api.Assertions.assertTrue;

import be.seeseemelk.mockbukkit.MockBukkit;
import be.seeseemelk.mockbukkit.ServerMock;
import be.seeseemelk.mockbukkit.entity.PlayerMock;

public class TestQueue
{
    private ServerMock server;
    private AttractionQueues plugin;
    private PlayerMock player;

    @Before
    public void setUp()
    {
        // Start the mock server.
        server = MockBukkit.mock();
        
        // Load the plugin.
        plugin = MockBukkit.load(AttractionQueues.class);
        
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
    	
    	assertTrue(player.nextMessage().contains(plugin.getName() + " version " + plugin.getDescription().getVersion()));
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
    	
    	assertTrue(player.nextMessage().contains(plugin.getName() + " version " + plugin.getDescription().getVersion()));
    	player.assertNoMoreSaid();
    }
}
