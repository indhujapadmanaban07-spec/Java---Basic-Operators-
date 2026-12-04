import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(n > 50 ? "PASS" : n < 50 ? "FAIL" : "PASS");
    }
}