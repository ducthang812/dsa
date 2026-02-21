package recursion;

public class App {
    public static void main(String[] args) {
        int a = 5;
        System.out.printf("%d ", fun(a));
    }
    static int x = 0;
    static int fun(int n) {
        if (n > 0) {
            x++;
            return fun(n - 1) + x;
        }
        return 0;
    }
}
