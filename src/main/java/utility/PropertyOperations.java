package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertyOperations {
    //THis class used to read the data from config.properties file.
    Properties properties;

    public PropertyOperations(String filePath) {
        File file = new File(filePath);      // Config file is initialised

        try {
            FileInputStream fileInputStream = new FileInputStream(file);  // Config file reading started.
            properties = new Properties();  // Used to read .properties file Java class from java.util package
            properties.load(fileInputStream);  //File loading for reading operations in memory
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    public String getValue(String key) {
        String value = properties.getProperty(key);
        return value;
    }

//    public static void main(String[] args) throws IOException {
//
//        PropertyOperations configProperties = new PropertyOperations("src/kamleshDeshmukh/config/config.properties");
//
//        configProperties.getValue("ACCESSCODE");
//        configProperties.getValue("STUDENTID");
//        configProperties.getValue("URL");
//        configProperties.getValue("USEREMAIL");
//        configProperties.getValue("PASSWORD");
//
//
//    }
}
