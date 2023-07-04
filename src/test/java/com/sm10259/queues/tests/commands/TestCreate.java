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

public class TestCreate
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
    public void Test_Create_NoPermissions_Fails()
    {
    	player.performCommand("queue create");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Create_NoArgs_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	player.performCommand("queue create");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Create_OneArg_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	player.performCommand("queue create foo");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Create_TwoArgs_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	player.performCommand("queue create foo bar");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Create()
    {
    	// Grand permission
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	player.performCommand("queue create foo bar baz");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Create_AlreadyExists_Fails()
    {
    	// Grand permission
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	player.performCommand("queue create foo bar baz");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	player.performCommand("queue create foo bar baz");
    	assertTrue(player.nextMessage().contains("A queue with the name foo already exists"));
    	player.assertNoMoreSaid();
    }
}
