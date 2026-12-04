package com.hcl.day17;

import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) throws IOException {
        String json = """
                {
                    "name": "Ananya",
                    "age": 22,
                    "course": "Java Full Stack"
                }
                """;

        Gson gson = new Gson();
        Student student = gson.fromJson(json, Student.class);

        Properties properties = new Properties();
        try (InputStream input = Main.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (input == null) {
                throw new IOException("application.properties was not found");
            }
            properties.load(input);
        }

        System.out.println("Active environment: "
                + properties.getProperty("app.environment"));
        System.out.println("Parsed student: " + student);
    }
}
