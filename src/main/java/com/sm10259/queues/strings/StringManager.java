package com.sm10259.queues.strings;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.sm10259.queues.AttractionQueues;

public class StringManager
{
	private final Strings strings;

    public final List<String> tagsJoin;
    public final List<String> tagsWaitTime;

    public StringManager() {
    	tagsJoin = new ArrayList<String>();
    	tagsWaitTime = new ArrayList<String>();

        tagsJoin.add("[queue]");
        tagsJoin.add("[Queue]");
        tagsJoin.add("§1[Queue]");

        tagsWaitTime.add("[wait time]");
        tagsWaitTime.add("[Wait Time]");
        tagsWaitTime.add("§1[Wait Time]");

        AttractionQueues plugin = AttractionQueues.getInstance();

        InputStream stream = plugin.getResource("strings.json");

        Reader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);

        strings = new Gson().fromJson(reader, Strings.class);
    }
    
    public Strings getStrings() {
        return strings;
    }

}