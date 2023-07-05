package com.sm10259.queues.tests.commands;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import com.sm10259.queues.AttractionQueues;

import static org.junit.jupiter.api.Assertions.assertTrue;

import be.seeseemelk.mockbukkit.MockBukkit;
import be.seeseemelk.mockbukkit.ServerMock;
import be.seeseemelk.mockbukkit.entity.PlayerMock;

public class TestJoin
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
    public void Test_Join_NoPermissions_Fails()
    {
    	player.performCommand("queue join");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Join_NoArgs_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	
    	player.performCommand("queue join");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Join_DoesNotExist_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	
    	player.performCommand("queue join foo");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueNotFound));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Join_DoesNotExist_WithPlayerName_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	
    	player.performCommand( String.format("queue join foo %s", player.getName()) );
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueNotFound));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Join()
    {
    	// Grant permissions
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	
    	// Create the queue
    	player.performCommand("queue create foo bar queue list");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Join the queue
    	player.performCommand("queue join foo");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueJoined));
    	assertTrue(player.nextMessage().contains("Waiting"));
    	player.assertNoMoreSaid();
    	
    	server.getScheduler().performTicks(200L);
    	server.getScheduler().performOneTick();
    }
    
    @Test
    public void Test_Join_AlreadyIn_Fails()
    {
    	// Grant permissions
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	
    	// Create the queue
    	player.performCommand("queue create foo bar baz");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Join the queue
    	player.performCommand("queue join foo");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueJoined));
    	assertTrue(player.nextMessage().contains("Waiting"));
    	player.assertNoMoreSaid();
    	
    	// Join the queue
    	player.performCommand( String.format("queue join foo %s", player.getName()) );
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().alreadyInQueue));
    	player.assertNoMoreSaid();
    }
}
