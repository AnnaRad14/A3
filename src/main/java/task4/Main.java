package task4;

import java.io.*;

public class Main {
    public static void main(String[] args) {

        String fileName = "src/data.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            System.out.println("Вміст файлу:");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}