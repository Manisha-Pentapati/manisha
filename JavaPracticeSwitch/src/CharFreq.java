import com.sun.source.tree.Tree;

import java.util.*;

public class CharFreq {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s =sc.nextLine();
        Map<Character,Integer> freqMap=new LinkedHashMap<>();
        for(char c: s.toCharArray())
        {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        for (Character c : freqMap.keySet()) {
            System.out.println("key: " + c + " value: " + freqMap.get(c));
        }
    }
}
