package dsa.arrayandhash;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class ContainsDuplicate {
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";
        System.out.println(isAnagram(s, t));

    }

    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            }
            seen.add(num);
        }
        return false;
    }

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char a[] = s.toCharArray();
        char b[] = t.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        ArrayList sList = new ArrayList();
        ArrayList tList = new ArrayList();
        for (int i = 0; i < s.length(); i++) {
            sList.add(a[i]);
        }
        for (int i = 0; i < t.length(); i++) {
            tList.add(b[i]);
        }
        if (sList.equals(tList)) {
            return true;
        }
        return false;
    }
}
