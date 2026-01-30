package leetcode;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PrintCharOccurence {
    // mahesh - m- 1 , a - 1, h -2, e -1 , s -1

    static void getOccurence(String input) {
        char[] charsInput = input.toCharArray();
        Map<Character, Integer> map = new HashMap<Character, Integer>();

        for (int i = 0; i < charsInput.length; i++) {
            if (map.containsKey(charsInput[i])) {
                Integer itemCount = map.get(charsInput[i]);
                map.put(charsInput[i], itemCount + 1);

            } else {
                map.put(charsInput[i], 1);
            }

        }
        // System.out.println(map);

        List list = map.entrySet().stream().filter(m -> m.getValue() > 1).collect(Collectors.toList());
        System.out.println(list);


    }

    public static void main(String[] args) {

        getOccurence("Mahesh");
    }
}
