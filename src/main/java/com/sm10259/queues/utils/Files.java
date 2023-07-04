package com.sm10259.queues.utils;

import java.io.File;
import java.io.IOException;

import com.sm10259.queues.AttractionQueues;

public class Files
{
	private AttractionQueues plugin;
	
	public Files()
	{
		
	}
	
	public Files(AttractionQueues plugin)
	{
		this.plugin = plugin;
	}
	
	// Get the path of the given file.
	public File getFilePath(String fileName)
	{
		return new File(plugin.getDataFolder() + File.separator + fileName);
	}
	
	// Create a file.
	public boolean createFile(File file)
	{
		if(!file.exists())
		{
			try {
				file.createNewFile();
			}
			catch (IOException e) {
				e.printStackTrace();
				return false;
			}
		}
		
		return true;
	}
}
