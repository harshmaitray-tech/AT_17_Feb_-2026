package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReaderUtils {

    public static String getPropertyValue(String option) throws IOException {
        FileInputStream fp = null;
        Properties prop;

        try {
            fp = new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/config/config.properties");
        }catch (Exception e){
            e.printStackTrace();
        }

        prop = new Properties();
        try {
            prop.load(fp);
        }catch (IOException e){
            e.printStackTrace();
        }

        return prop.getProperty(option);

    }

}
