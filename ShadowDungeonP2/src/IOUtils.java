import bagel.util.Point;

import java.io.*;
import java.util.ArrayList;
import java.util.Properties;

/**
 * A utility class that provides methods to read and write files.
 */
public class IOUtils {
    /**
     * Reads a properties file and returns a Properties object containing all configurations
     * @param configFile The path to the properties file
     * @return Properties object containing the loaded configurations
     */
    public static Properties readPropertiesFile(String configFile) {
        Properties appProps = new Properties();
        try {
            appProps.load(new FileInputStream(configFile));
        } catch(IOException ex) {
            ex.printStackTrace();
            System.exit(-1);
        }

        return appProps;
    }

    /**
     * Parses a coordinate string in the format "x,y" into a Point object
     * @param coords The coordinate string to parse
     * @return A Point object with the parsed x and y coordinates
     */
    public static Point parseCoords(String coords) {
        String[] coordinates = coords.split(",");
        return new Point(Double.parseDouble(coordinates[0]), Double.parseDouble(coordinates[1]));
    }
}
