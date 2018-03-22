package controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import controller.GuessWhoController.PlayerName;

import utilities.Utilities;

class HandlerImpl extends Handler {

    private final List<String> strings = new LinkedList<>();
    private final Map<PlayerName, String> players = new HashMap<>();

    @Override
    public void publish(final LogRecord record) {
        Utilities.requireNonNull(record);
        strings.add(players.get(record.getParameters()[0]) + ": " + record.getMessage());
    }

    @Override
    public void flush() {
        strings.clear();
    }

    @Override
    public void close() throws SecurityException {
        try (PrintStream printer = new PrintStream(new File("Log.txt"))) {
            strings.stream().forEach(s -> printer.println(s));
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            e.printStackTrace();
        }
        flush();
    }
    public void setPlayer(final PlayerName player, final String name) {
        Utilities.requireNonNull(player, name);
        players.put(player, name);
    }
}
