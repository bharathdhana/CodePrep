import java.util.HashMap;
import java.util.Map;

public class CharacterFrequency {
    static void main(String[] args) {
        String str = "programming";

        Map<Character, Integer> map = new HashMap<>();

        for(char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        map.forEach((key, val) -> System.out.println(key + ": " + val));



    }
}
