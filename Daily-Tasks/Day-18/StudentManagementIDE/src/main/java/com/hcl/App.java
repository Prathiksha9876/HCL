
package com.hcl;

import com.google.gson.Gson;

public class App {

    public static void main(String[] args) {

        // JSON data received from an external source
        String json = """
                {
                    "id": 101,
                    "name": "Rahul",
                    "course": "Java Full Stack",
                    "marks": 89.5
                }
                """;

        // Create Gson object
        Gson gson = new Gson();

        // Convert JSON into Java Student object
        Student student = gson.fromJson(json, Student.class);

        // Display student details
        System.out.println("Student Details");
        System.out.println("----------------");
        System.out.println(student);
    }
}
