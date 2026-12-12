package y2026.day01;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import utils.InputReader;

public class Main {
    public static void main(String[] args) {
        InputReader fileReader = new InputReader();
        var inputData = fileReader.getData("data/2026/day01.txt");

        var readIds = new HashMap<Integer, Integer>();

        for (String inputLine : inputData) {
            try {
                var lineData = Integer.parseInt(inputLine);

                if (readIds.keySet().contains(lineData)) {
                    readIds.put(lineData, readIds.get(lineData) + 1);
                } else {
                    readIds.put(lineData, 1);
                }
            } catch (Exception e) {
                System.out.println("Failed to parse: " + inputLine + " as an Integer.");
                e.printStackTrace();
            }
        }

// ==== Part One ====

        var finalResultList = readIds.entrySet().stream()
            .sorted((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()))
            .limit(3)
            .collect(Collectors.toSet());

        Integer finalProduct = 1;

        System.out.println("\n==== Solution for Part One ====");

        for (Entry<Integer,Integer> entry : finalResultList) {
            System.out.println(entry.getKey() + " | " + entry.getValue());
            finalProduct *= entry.getKey();
        }

        System.out.println("Your final number is: " + finalProduct);

// ==== Part Two ====

        finalResultList = readIds.entrySet().stream()
            .sorted((entry1, entry2) -> entry1.getValue().compareTo(entry2.getValue()))
            .limit(3)
            .collect(Collectors.toSet());

        finalProduct = 1;

        System.out.println("\n==== Solution for Part Two ====");

        for (Entry<Integer,Integer> entry : finalResultList) {
            System.out.println(entry.getKey() + " | " + entry.getValue());
            finalProduct *= entry.getKey();
        }

        System.out.println("Your final number is: " + finalProduct);
    }
}
