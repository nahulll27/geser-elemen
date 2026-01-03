import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();
        String kalimat = sc.nextLine();

        String[] kata = kalimat.split(" ");
        int len = kata.length;
        n = n % len;

        String[] hasil = new String[len];
        for (int i = 0; i < len; i++) {
            hasil[(i + n) % len] = kata[i];
        }

        for (int i = 0; i < len; i++) {
            System.out.print(hasil[i]);
            if (i < len - 1) System.out.print(" ");
        }

        sc.close(); // ini yang bikin warning hilang
    }
}
