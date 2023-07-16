package com.sm10259.queues.tests.commands;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import com.sm10259.queues.AttractionQueues;
import com.sm10259.queues.WaitTimeManager;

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
        player.setName("admin");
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
    	player.addAttachment(plugin, "attractionqueues.edit", true);
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	player.addAttachment(plugin, "attractionqueues.add", true);
    	
    	// Create the queue
    	player.performCommand("queue create foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Add a command to the queue.
    	player.performCommand("queue add foo command bar");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCommandAdded));
    	player.assertNoMoreSaid();
    	
    	// Disable auto start.
    	player.performCommand("queue edit foo auto_start true");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueEdited));
    	player.assertNoMoreSaid();
    	
    	// Join the queue
    	player.performCommand("queue join foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueJoined));
    	assertTrue(player.nextMessage().contains("Waiting"));
    	player.assertNoMoreSaid();
    	
    	server.getScheduler().performTicks(220L);
    	assertTrue(player.nextMessage().contains("Your group has been called for"));
    	player.assertNoMoreSaid();
    	
    	// Disable auto start.
    	player.performCommand("queue edit foo auto_start false");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueEdited));
    	player.assertNoMoreSaid();
    	
    	// Join the queue
    	player.performCommand("queue join foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueJoined));
    	player.assertNoMoreSaid();
    	
    	// Ensure queue does not start again
    	server.getScheduler().performTicks(220L);
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Join_AlreadyIn_Fails()
    {
    	// Grant permissions
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	
    	// Create the queue
    	player.performCommand("queue create foo");
    	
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
    
    @Test
    public void Test_Join_MultiplePlayers()
    {
    	// Grant permissions to our admin
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	player.addAttachment(plugin, "attractionqueues.edit", true);
    	player.addAttachment(plugin, "attractionqueues.add", true);
    	player.addAttachment(plugin, "attractionqueues.join", true);
    	
    	// Create the queue
    	player.performCommand("queue create foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Disable auto start.
    	player.performCommand("queue edit foo auto_start false");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueEdited));
    	player.assertNoMoreSaid();
    	
    	// Add a command to the queue.
    	player.performCommand("queue add foo command bar");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCommandAdded));
    	player.assertNoMoreSaid();
    	
    	// Add 25 players to the server
    	server.setPlayers(25);
    	
    	// Add each player to the queue.
    	for(int i = 0; i < 25; i++)
    	{
    		PlayerMock currentPlayer = server.getPlayer(i);
    		currentPlayer.addAttachment(plugin, "attractionqueues.join", true);
    		
    		// Join the queue
    		currentPlayer.performCommand("queue join foo");
    		assertTrue(currentPlayer.nextMessage().contains(AttractionQueues.getStrings().queueJoined));
    		currentPlayer.assertNoMoreSaid();
    	}
    	
    	// Check wait time
    	new WaitTimeManager().getWaitTime(player, "foo");
    }
}
