package com.sm10259.queues.tests.commands;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import com.sm10259.queues.AttractionQueues;

import static org.junit.jupiter.api.Assertions.assertTrue;

import be.seeseemelk.mockbukkit.MockBukkit;
import be.seeseemelk.mockbukkit.ServerMock;
import be.seeseemelk.mockbukkit.entity.PlayerMock;

public class TestLeave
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
    public void Test_Leave_NoPermissions_Fails()
    {
    	player.performCommand("queue leave");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Leave_NoArgs_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.leave", true);
    	
    	player.performCommand("queue leave");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Leave_DoesNotExist_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.leave", true);
    	
    	player.performCommand("queue leave foo");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueNotFound));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Leave_DoesNotExist_WithPlayerName_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.leave", true);
    	
    	player.performCommand( String.format("queue leave foo %s", player.getName()) );
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueNotFound));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Leave_NotInQueue_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	player.addAttachment(plugin, "attractionqueues.leave", true);
    	
    	// Create the queue
    	player.performCommand("queue create foo bar baz");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Leave the queue
    	player.performCommand( ("queue leave foo") );
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().notInQueue));
    	player.assertNoMoreSaid();
    	
    	// Try leaving the queue again
    	player.performCommand( String.format("queue leave foo %s", player.getName()) );
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().notInQueue));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Leave()
    {
    	// Grant permissions
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	player.addAttachment(plugin, "attractionqueues.leave", true);
    	
    	// Create the queue
    	player.performCommand("queue create foo bar baz");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Join the queue
    	player.performCommand("queue join foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueJoined));
    	assertTrue(player.nextMessage().contains("Waiting"));
    	player.assertNoMoreSaid();
    	
    	// Leave the queue
    	player.performCommand("queue leave foo");
    	assertTrue(player.nextMessage().contains("Successfully left foo."));
    	player.assertNoMoreSaid();
    }
}
