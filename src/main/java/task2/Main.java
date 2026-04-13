package task2;

import java.io.*;

public class Main {
    public static void main(String[] args) {

        String fileName = "file.txt";

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Привіт!\n Якась інформація...");
            System.out.println("Файл записано!");
        } catch (IOException e) {
            System.out.println("Помилка запису");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            System.out.println("Вміст файлу:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Помилка читання");
        }
    }
}