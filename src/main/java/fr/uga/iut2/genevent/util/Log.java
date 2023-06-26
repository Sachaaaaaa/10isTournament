package fr.uga.iut2.genevent.util;

import fr.uga.iut2.genevent.modele.GenEvent;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.LogManager;
import java.util.logging.Logger;

public class Log {
    private static final Logger LOGGER = Logger.getLogger(GenEvent.class.getPackageName());

    static {
        try {
            LogManager logManager = LogManager.getLogManager();
            logManager.readConfiguration(new FileInputStream("conf/debug-logging.properties"));
        } catch (IOException exception) {
            LOGGER.log(Level.SEVERE, "Cannot read configuration file", exception);
        }
    }

//    public static Logger getLOGGER() {
//        return LOGGER;
//    }

    public static void log(Level level, String msg) {
        LOGGER.log(level, msg);
    }

}
