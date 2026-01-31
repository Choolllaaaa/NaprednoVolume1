package Anagrams;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.TreeMap;
import java.util.Map;
import java.util.Scanner;

public class Anagrams {

    public static void main(String[] args) {
        findAll(System.in);
    }

    public static void findAll(InputStream inputStream) {
        Scanner sc = new Scanner(inputStream);

        TreeMap<String, ArrayList<String>> groups = new TreeMap<>();
        ArrayList<String> order = new ArrayList<>();

        while (sc.hasNextLine()) {
            String word = sc.nextLine().trim();
            if (word.isEmpty()) continue;

            char[] arr = word.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);

            if (!groups.containsKey(key)) {
                order.add(key);
                groups.put(key, new ArrayList<>());
            }
            groups.get(key).add(word);
        }

        for (String key : order) {
            ArrayList<String> group = groups.get(key);
            if (group.size() >= 5) {
                group.sort(String::compareTo);
                System.out.println(String.join(" ", group));
            }
        }
    }
}
