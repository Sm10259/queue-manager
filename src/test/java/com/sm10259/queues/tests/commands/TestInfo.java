package com.sm10259.queues.tests.commands;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.sm10259.queues.AttractionQueues;

import be.seeseemelk.mockbukkit.MockBukkit;
import be.seeseemelk.mockbukkit.ServerMock;
import be.seeseemelk.mockbukkit.entity.PlayerMock;

public class TestInfo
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
    public void Test_Info_NoPermissions_Fails()
    {
    	player.performCommand("queue info");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Info()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.info", true);
    	
    	player.performCommand("queue info");
    	
    	String expected = String.format("%s version %s. %s",
    			plugin.getName(),
    			plugin.getDescription().getVersion(),
    			plugin.getDescription().getDescription());
    	
    	assertTrue(player.nextMessage().contains(expected));
    	player.assertNoMoreSaid();
    }
}