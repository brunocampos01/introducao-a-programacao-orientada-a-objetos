public class Fatorial {
    public static void main(String[] args) {
        int n = 5;
        long fat = 1;

        for (int i = 2; i <= n; i++) {
            fat = fat * i;
        }
        System.out.println(n + "! = " + fat);
    }
}
