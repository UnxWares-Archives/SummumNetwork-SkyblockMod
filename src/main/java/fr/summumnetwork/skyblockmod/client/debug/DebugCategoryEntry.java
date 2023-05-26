package fr.summumnetwork.skyblockmod.client.debug;

import java.util.ArrayList;

public class DebugCategoryEntry {

    private final String name;
    private final ArrayList<DebugEntry> entries;

    public DebugCategoryEntry(String name, ArrayList<DebugEntry> entries) {
        this.name = name;
        this.entries = entries;
    }

    public String getName() {
        return name;
    }

    public ArrayList<DebugEntry> getEntries() {
        return entries;
    }
}
