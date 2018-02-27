package controller;

import java.util.logging.Handler;
import java.util.logging.LogRecord;

import utilities.Utility;

class HandlerImpl extends Handler {

    @Override
    public void publish(final LogRecord record) {
        Utility.requireNonNull(record);
        System.out.println(record.getParameters()[0] + ": " + record.getMessage());
    }

    @Override
    public void flush() {
    }

    @Override
    public void close() throws SecurityException {
        System.out.println("end match");
    }

}
