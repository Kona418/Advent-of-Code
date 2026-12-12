package y2026.day02;

import java.util.HashMap;
import java.util.Map.Entry;

import utils.InputReader;

public class Main {
    public static void main(String[] args) {
        var fileReader = new InputReader();
        var inputData = fileReader.getData("data/2026/day02.txt");
        var inputDataString = inputData.get(0);

        var pattern = "roygbv";

// ==== Part One ====

        String currentPosition = String.valueOf(pattern.charAt(0));
        String nextPosition;
        var distance = 0;

        while (inputDataString.length() >= 1) {
            nextPosition = String.valueOf(inputDataString.charAt(0));


            distance += getDistance(pattern, currentPosition, nextPosition);

            currentPosition = nextPosition;
            inputDataString = inputDataString.replaceFirst(currentPosition,"");
        }
        
        System.out.println("\n==== Part One ====");
        System.out.println("length: " + distance);

// ==== Part Two ====

        inputDataString = inputData.get(0);
        distance = 0;

        var programmMap = new HashMap<Character, Integer>();

        for (int i = 0; i < inputDataString.length(); i++) {
            var currentChar = inputDataString.charAt(i);
            if (programmMap.containsKey(currentChar)) {
                programmMap.put(currentChar, programmMap.get(currentChar) +1);
            } else {
                programmMap.put(currentChar, 1);
            }
        }

        currentPosition = String.valueOf(pattern.charAt(0));

        System.out.println("\n==== Part Two ====");
        System.out.println(programmMap);

        while (programmMap.keySet().size() >= 1) {

            var maxDistance = 0;
            char maxDistanceChar = ' ';

            for (Entry<Character, Integer> programmMapEntry : programmMap.entrySet()) {
                if (getDistance(pattern, currentPosition, String.valueOf(programmMapEntry.getKey())) > maxDistance) {
                    maxDistance = getDistance(pattern, currentPosition, String.valueOf(programmMapEntry.getKey()));
                    maxDistanceChar = programmMapEntry.getKey();
                }
            }

            distance += maxDistance;
            distance += (programmMap.get(maxDistanceChar) - 1) * pattern.length();

            currentPosition = String.valueOf(maxDistanceChar);

            programmMap.remove(maxDistanceChar);
        }

        System.out.println("New Length: " + distance);
    }


    public static int getDistance(String pattern, String currentPosition, String nextPosition){
        int distance = 0;

        var currentPositonIndex = pattern.indexOf(currentPosition);
        var nextPositonIndex = pattern.indexOf(nextPosition);

        if (currentPositonIndex < nextPositonIndex) {
            distance += nextPositonIndex - currentPositonIndex;
        } else if (currentPositonIndex > nextPositonIndex) {
            distance += (pattern.length() - currentPositonIndex + nextPositonIndex);
        } else {
            distance += pattern.length();
        }

        return distance;
    }
}
