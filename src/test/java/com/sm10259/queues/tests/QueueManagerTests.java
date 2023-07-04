package com.sm10259.queues.tests;

import org.bukkit.configuration.file.FileConfiguration;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;

import com.sm10259.queues.AttractionQueues;

import static org.junit.jupiter.api.Assertions.assertTrue;

import be.seeseemelk.mockbukkit.MockBukkit;
import be.seeseemelk.mockbukkit.ServerMock;

public class QueueManagerTests
{
    private ServerMock server;
    private AttractionQueues plugin;
    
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
    }

    @After
    public void tearDown()
    {
    	// Stop the mock server.
    	MockBukkit.unload();
    }
    
    @Test
    public void Test_onEnable()
    {
    	assertTrue(plugin.isEnabled());
    }

    @Test
    public void TestConfigSections()
    {
    	// Messages
    	assertTrue(config.contains("messages"));
    	assertTrue(config.contains("messages.join"));
    	assertTrue(config.contains("messages.leave"));
    	assertTrue(config.contains("messages.positon_change"));
    	assertTrue(config.contains("messages.group_call"));
    	assertTrue(config.contains("messages.wait_time"));
    	
    	// Defaults
    	assertTrue(config.contains("defaults"));
    	assertTrue(config.contains("defaults.total_groups"));
    	assertTrue(config.contains("defaults.group_size"));
    	assertTrue(config.contains("defaults.auto_start"));
    	assertTrue(config.contains("defaults.start_delay"));
    	assertTrue(config.contains("defaults.cool_down"));
    }
}
