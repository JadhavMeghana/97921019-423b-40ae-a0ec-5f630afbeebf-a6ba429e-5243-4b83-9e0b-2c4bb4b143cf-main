package utils;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.FileAppender;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;

public class LoggerHandling {
    public static Logger logger = Logger.getLogger(LoggerHandling.class);
	static {
		try {
			String timestamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
			String logFileName = "logs/logfile_" + timestamp + ".log";
 
			FileAppender fileAppender = new FileAppender(new PatternLayout("%d{ISO8601} %-5p %c - %m%n"), logFileName,true);
			logger.addAppender(fileAppender);
		} catch (Exception e) {
			LoggerHandling.error("error in LoggerHandling");
		}
	}
	/*
	 * Method Name: trace Author Name: Abhinav Description: Logs a message at the
	 * TRACE level, typically used for fine-grained debugging information. Return
	 * Type: void Parameter List:
	 * 
	 * @param message - The message to be logged
	 */
	public static void trace(String message) {
		logger.trace(message);
	}

	public static void debug(String message) {
		logger.debug(message);
	}

	public static void info(String message) {
		logger.info(message);
	}

	public static void warn(String message) {
		logger.warn(message);
	}

	public static void error(String message) {
		logger.error(message);
	}

	public static void fatal(String message) {
		logger.fatal(message);
	}

}