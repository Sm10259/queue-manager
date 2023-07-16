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

public class TestEdit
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
        setConfig(plugin.getConfig());
        
        player = server.addPlayer();
    }

    @After
    public void tearDown()
    {
    	// Stop the mock server.
    	MockBukkit.unload();
    }
    
    @Test
    public void Test_Edit_NoPermissions_Fails()
    {
    	player.performCommand("queue edit");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().permissionGeneral));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Edit_NoArgs_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.edit", true);
    	
    	player.performCommand("queue edit");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Edit_OneArg_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.edit", true);
    	
    	player.performCommand("queue edit foo");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Edit_TwoArg_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.edit", true);
    	
    	player.performCommand("queue edit foo auto_start");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().commandTooFewArguments));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Edit_DoesNotExists_Fails()
    {
    	// Grant permission
    	player.addAttachment(plugin, "attractionqueues.edit", true);
    	
    	player.performCommand("queue edit foo auto_start false");
    	
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueNotFound));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Edit()
    {
    	// Grant permission.
    	player.addAttachment(plugin, "attractionqueues.edit", true);
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	// Create the queue.
    	player.performCommand("queue create foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Edit the queue.
    	player.performCommand("queue edit foo auto_start false");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueEdited));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Edit_Rename()
    {
    	// Grant permission.
    	player.addAttachment(plugin, "attractionqueues.edit", true);
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	// Create the queue.
    	player.performCommand("queue create foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Edit the queue.
    	player.performCommand("queue edit foo display_name baz");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueEdited));
    	player.assertNoMoreSaid();
    }
    
    @Test
    public void Test_Edit_RestrictedProperty_Fails()
    {
    	// Grant permission.
    	player.addAttachment(plugin, "attractionqueues.edit", true);
    	player.addAttachment(plugin, "attractionqueues.create", true);
    	
    	// Create the queue.
    	player.performCommand("queue create foo");
    	assertTrue(player.nextMessage().contains(AttractionQueues.getStrings().queueCreated));
    	player.assertNoMoreSaid();
    	
    	// Edit name property.
    	player.performCommand("queue edit foo name bar");
    	assertTrue(player.nextMessage().contains("property cannot be edited."));
    	player.assertNoMoreSaid();
    	
    	// Edit players property.
    	player.performCommand("queue edit foo players bar");
    	assertTrue(player.nextMessage().contains("property cannot be edited."));
    	player.assertNoMoreSaid();
    	
    	// Edit enabled property.
    	player.performCommand("queue edit foo enabled bar");
    	assertTrue(player.nextMessage().contains("property cannot be edited."));
    	player.assertNoMoreSaid();
    	
    	// Edit active property.
    	player.performCommand("queue edit foo active bar");
    	assertTrue(player.nextMessage().contains("property cannot be edited."));
    	player.assertNoMoreSaid();
    }

	public FileConfiguration getConfig() {
		return config;
	}

	public void setConfig(FileConfiguration config) {
		this.config = config;
	}
}
