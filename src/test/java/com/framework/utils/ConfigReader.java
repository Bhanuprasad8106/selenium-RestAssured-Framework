package com.framework.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    public static Properties prop;

    public static void loadProperties() throws IOException {

        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");

        prop = new Properties();

        prop.load(fis);

        fis.close();
    }

    public static String getProperty(String key) {

        return prop.getProperty(key);
    }
}