package fr.summumnetwork.skyblockmod.client.debug;

public class DebugEntry {

    private final String name;
    private final DebugEntryListener listener;

    public DebugEntry(String name, DebugEntryListener listener) {
        this.name = name;
        this.listener = listener;
    }

    public String getName() {
        return name;
    }

    public DebugEntryListener getListener() {
        return listener;
    }

    @FunctionalInterface
    public interface DebugEntryListener {
        void execute();
    }
}
