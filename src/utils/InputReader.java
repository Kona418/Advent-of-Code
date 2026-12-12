package utils;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class InputReader {
    
    public List<String> getData(String filePath){
        var inputData = new LinkedList<String>();

        File myInputFile = new File(filePath);

        try (Scanner fileScanner = new Scanner(myInputFile)) {
            while (fileScanner.hasNextLine()) {
                inputData.add(fileScanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Failed to open File: " + filePath);
            e.printStackTrace();
        }
        return inputData;
    }
}
