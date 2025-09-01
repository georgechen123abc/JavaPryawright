package com.example.util;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("找不到 config.properties 文件！");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("读取配置文件失败", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static void main(String[] args) {
        ConfigReader configReader = new ConfigReader();
        String browserType = getProperty("browser");
        System.out.println(browserType);
    }
}
