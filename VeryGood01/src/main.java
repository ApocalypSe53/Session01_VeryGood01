import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        System.out.println("Bài tập tính tổng 2 phân số");
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập phân số thứ nhất:");
        System.out.print("Tử số 1 (a): ");
        int a = sc.nextInt();
        System.out.print("Mẫu số 1 (b): ");
        int b = sc.nextInt();

        System.out.println("Nhập phân số thứ hai:");
        System.out.print("Tử số 2 (c): ");
        int c = sc.nextInt();
        System.out.print("Mẫu số 2 (d): ");
        int d = sc.nextInt();

        if (b == 0 || d == 0) {
            System.out.println("Lỗi: Mẫu số phải khác 0!");
        } else {
            int numerator = a * d + b * c;
            int denominator = b * d;

            // 4. In kết quả
            System.out.println("\n KẾT QUẢ ");
            System.out.println("Phân số 1: " + a + "/" + b);
            System.out.println("Phân số 2: " + c + "/" + d);
            System.out.println("Tổng hai phân số là: " + numerator + "/" + denominator);
        }

        sc.close();
    }
}