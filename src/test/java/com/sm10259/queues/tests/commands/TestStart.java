package com.sm10259.queues.tests.commands;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import com.sm10259.queues.AttractionQueues;

import static org.junit.jupiter.api.Assertions.assertTrue;

import be.seeseemelk.mockbukkit.MockBukkit;
import be.seeseemelk.mockbukkit.ServerMock;
import be.seeseemelk.mockbukkit.entity.PlayerMock;

public class TestStart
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
        player.setName("alpha");
    }

    @After
    public void tearDown()
    {
    	// Stop the mock server.
    	MockBukkit.unload();
    }
    
    @Test
    public void Test_Start_NoPermissions_Fails()
    {
    	player.performCommand("queue start");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Start_NoArgs_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.start", true);
    	
    	player.performCommand("queue start");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Start_DoesNotExist_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.start", true);
    	
    	player.performCommand("queue start foo");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueNotFound));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Start()
    {
    	// Grant permissions
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	player.addAttachment(plugin, "attractionqueues.start", true);
    	//player.addAttachment(plugin, "attractionqueues.list", true);
    	
    	// Create the queue
    	player.performCommand("queue create foo bar queue list");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Join the queue
    	player.performCommand("queue join foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueJoined));
    	player.assertNoMoreSaid();
    	
    	// Start the queue
    	player.performCommand("queue start foo");
    	long tick = server.getScheduler().getCurrentTick();
    	
    	server.getScheduler().performTicks(200L);
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
}
