package com.sm10259.queues.tasks;

import com.sm10259.queues.AttractionQueues;

public class TaskManager
{
	public AttractionQueues instance;
	
	// Manages task scheduling
	public TaskManager(AttractionQueues _instance)
	{
		this.instance = _instance;
	}
}
