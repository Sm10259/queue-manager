package com.sm10259.queues.tasks;

public class TaskRunner
{
	public Runnable newTask()
	{
		return () -> {
            System.out.println("Executing task: " + taskName);
            // Perform the task logic here
        };
	}
}
