package dsa.arrayandhash.leetcode_streak;

import java.util.Arrays;

//762. Prime Number of Set Bits in Binary Representation
public class Code762_PrimeNumberofSetBitsinBinaryRepresentation {
    public static void main(String[] args) {
        System.out.println(countPrimeSetBits(10,15));
    }

    public static int countPrimeSetBits(int left, int right) {
        int count = 0;
        for (int i = left; i <= right; i++) {
            if (isPrime(countPrimeBit((Integer.toBinaryString(i))))) {
                count++;
            }
        }
        //count 1
        return count;
    }

    private static int countPrimeBit(String stringBit) {
        char a[] = Arrays.copyOf(stringBit.toCharArray(), stringBit.length());
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == '1') {
                count++;
            }
        }
        return count;
    }

    private static boolean isPrime(int number) {
        if (number == 1) {
            return false;
        }
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}
