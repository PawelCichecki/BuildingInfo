package pl.put.poznan.buildinginfo.app;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Entry point for the Building Info Spring Boot application. */
@SpringBootApplication(scanBasePackages = {"pl.put.poznan.buildinginfo"})
public class BuildingInfoApplication {

    /** Application startup logger. */
    private static final Logger logger = LoggerFactory.getLogger(BuildingInfoApplication.class);

    /**
     * Launches the Spring Boot application.
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        logger.info("Starting BuildingInfo application");
        SpringApplication.run(BuildingInfoApplication.class, args);
    }
}
