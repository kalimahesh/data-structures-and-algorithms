package leetcode;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PrintCharOccurence1 {
    static void getOccurence(String input) {

        char[] charsInput = input.toCharArray();
        List list = Collections.emptyList();
        Map<Character, Integer> map = new HashMap<Character, Integer>();
        for (int i = 0; i < charsInput.length; i++) {
            if (map.containsKey(charsInput[i])) {
                int value = map.get(charsInput[i]); // h - 2
                map.put(charsInput[i], value + 1);
            } else {
                map.put(charsInput[i], 1);
            }
            list = map.entrySet().stream().filter(m -> m.getValue() > 1).collect(Collectors.toList());

        }
        System.out.println(list);

    }

    public static void main(String[] args) {
        getOccurence("YAMINI");
    }
}
