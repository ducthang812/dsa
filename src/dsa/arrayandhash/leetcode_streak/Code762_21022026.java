package dsa.arrayandhash.leetcode_streak;

//762. Prime Number of Set Bits in Binary Representation
public class Code762_21022026 {
    public static void main(String[] args) {

    }

    public static int countPrimeSetBits(int left, int right) {

        return (int) (Math.ceil(Math.log(right) / Math.log(2)) + 1);
    }
}
