package day24.utils;

import org.apache.logging.log4j.*;
public class LogUtil {
public static Logger log = LogManager.getLogger("AutomationLogger");
public static void info(String message) {
        log.info(message);
    }
public static void error(String message) {
        log.error(message);
    }
public static void warn(String message) {
        log.warn(message);
    }
}
