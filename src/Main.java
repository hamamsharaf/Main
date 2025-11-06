import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int k = scanner.nextInt();
            String s = scanner.next();

            int a = countChar(s, '0');
            int b = countChar(s, '1');
            int c = countChar(s, '2');

            char[] ans = new char[n];
            for (int i = 0; i < n; i++) {
                ans[i] = '+';
            }

            for (int i = 0; i < n; i++) {
                if (i < a + c || i >= n - b - c) {
                    ans[i] = '?';
                }
                if (i < a || i >= n - b || k == n) {
                    ans[i] = '-';
                }
            }

            System.out.println(new String(ans));
        }

        scanner.close();
    }

    private static int countChar(String str, char target) {
        int count = 0;
        for (char c : str.toCharArray()) {
            if (c == target) {
                count++;
            }
        }
        return count;
    }
}