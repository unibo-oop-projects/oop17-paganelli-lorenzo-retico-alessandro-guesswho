package controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Handler;
import java.util.logging.LogRecord;

import utilities.Utilities;

class HandlerImpl extends Handler {

    private final List<String> strings = new LinkedList<>();

    @Override
    public void publish(final LogRecord record) {
        Utilities.requireNonNull(record);
        strings.add("Player" + record.getParameters()[0] + ": " + record.getMessage());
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

}
