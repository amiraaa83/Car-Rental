package org.example.lab4_map2.util.dataTypes;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class SavingFunctions {
    public static <T> void saveArrayListToFile(List<T> list, String filePath) {
        List<String> stringList = new ArrayList<>();
        for (T item : list) {
            stringList.add(item.toString());
        }

        Path path = Paths.get(filePath);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path.toFile()))) {
            for (String line : stringList) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
