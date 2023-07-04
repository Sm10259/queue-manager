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

public class TestHelp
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
    public void Test_Help_NoPermissions_Fails()
    {
    	player.performCommand("queue help");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Help()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.help", true);
    	
    	player.performCommand("queue help");
    	
    	assertTrue(player.nextMessage().contains("AttractionQueues Help Menu"));
    	assertTrue(player.nextMessage().contains("Page 1 of 2"));
    	assertTrue(player.nextMessage().contains("/queue create"));
    	assertTrue(player.nextMessage().contains("/queue delete"));
    	assertTrue(player.nextMessage().contains("/queue help"));
    	assertTrue(player.nextMessage().contains("/queue join"));
    	assertTrue(player.nextMessage().contains("/queue leave"));
    	assertTrue(player.nextMessage().contains("/queue list"));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Help_TwoPages()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.help", true);
    	
    	player.performCommand("queue help 1");
    	
    	assertTrue(player.nextMessage().contains("AttractionQueues Help Menu"));
    	assertTrue(player.nextMessage().contains("Page 1 of 2"));
    	assertTrue(player.nextMessage().contains("/queue create"));
    	assertTrue(player.nextMessage().contains("/queue delete"));
    	assertTrue(player.nextMessage().contains("/queue help"));
    	assertTrue(player.nextMessage().contains("/queue join"));
    	assertTrue(player.nextMessage().contains("/queue leave"));
    	assertTrue(player.nextMessage().contains("/queue list"));
    	
    	// Triggered next page
    	player.assertNoMoreSaid();
    	
    	player.performCommand("queue help 2");
    	
    	assertTrue(player.nextMessage().contains("AttractionQueues Help Menu"));
    	assertTrue(player.nextMessage().contains("Page 2 of 2"));
    	assertTrue(player.nextMessage().contains("/queue reset"));
    	assertTrue(player.nextMessage().contains("/queue start"));
    	assertTrue(player.nextMessage().contains("/queue stop"));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Help_ThreePages_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.help", true);
    	
    	player.performCommand("queue help 3");
    	
    	assertTrue(player.nextMessage().contains("There are only 2 pages."));
    }
}
