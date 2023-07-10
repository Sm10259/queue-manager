package com.sm10259.queues.utils;

public class Numeric
{
	public boolean isNumeric(String strNum)
	{
	    if (strNum == null) {
	        return false;
	    }
	    try {
	        double d = Double.parseDouble(strNum);
	    } catch (NumberFormatException nfe) {
	        return false;
	    }
	    return true;
	}
}
