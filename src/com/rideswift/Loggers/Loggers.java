package com.rideswift.Loggers;

import java.io.IOException;
import java.util.logging.Logger;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

public class Loggers {

    public static final Logger logger = Logger
            .getLogger(Logger.class.getName());

    static {

        try {

            FileHandler fileHandler = new FileHandler("System.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            Loggers.logger.addHandler(fileHandler);

        } catch (IOException e) {
            System.out.println("File error :" + e.toString());
        }
    }

}
