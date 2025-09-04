package Utils;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyReader {

    private static final Properties properties= new Properties();
    private static final String filepath="C:\\Users\\Prince\\Desktop\\IdeaProjects\\NFTEPL\\src\\test\\resources\\TestSelConfig\\config.properties";

    public static void promaker(){

        try {

            FileInputStream fis= new FileInputStream(filepath);
            properties.load(fis);

        }catch (Exception e){

            System.out.println("Exception in Property Fetching e: "+ e.getMessage());
        }



    }

    public static String getprop(String Key){

        promaker();
        return properties.getProperty(Key);

    }

}
