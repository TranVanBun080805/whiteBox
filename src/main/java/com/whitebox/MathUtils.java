package com.whitebox;

/**
 * MathUtils - Tập hợp các hàm toán học cho bài thực hành kiểm thử hộp trắng.
 * Bao gồm 8 chương trình: chu vi, diện tích, phương trình bậc 2,
 * số ngày tháng, số nguyên tố, tổng xen kẽ, UCLN, tổng giai thừa.
 */
public class MathUtils {

    // -----------------------------------------------------------------------
    // 1. Tính chu vi hình chữ nhật
    // -----------------------------------------------------------------------
    /**
     * Tính chu vi hình chữ nhật.
     * @param width  chiều rộng (> 0)
     * @param height chiều cao  (> 0)
     * @return chu vi = 2 * (width + height)
     * @throws IllegalArgumentException nếu width hoặc height <= 0
     */
    public static double perimeterRectangle(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Chiều rộng và chiều cao phải lớn hơn 0.");
        }
        return 2 * (width + height);
    }

    // -----------------------------------------------------------------------
    // 2. Tính diện tích hình chữ nhật
    // -----------------------------------------------------------------------
    /**
     * Tính diện tích hình chữ nhật.
     * @param width  chiều rộng (> 0)
     * @param height chiều cao  (> 0)
     * @return diện tích = width * height
     * @throws IllegalArgumentException nếu width hoặc height <= 0
     */
    public static double areaRectangle(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Chiều rộng và chiều cao phải lớn hơn 0.");
        }
        return width * height;
    }

    // -----------------------------------------------------------------------
    // 3. Giải phương trình bậc 2: ax² + bx + c = 0
    // -----------------------------------------------------------------------
    /**
     * Giải phương trình bậc 2 ax² + bx + c = 0.
     * @param a hệ số bậc 2 (khác 0)
     * @param b hệ số bậc 1
     * @param c hệ số tự do
     * @return mảng double[]:
     *   - length 0: vô nghiệm
     *   - length 1: nghiệm kép [x]
     *   - length 2: hai nghiệm phân biệt [x1, x2] (x1 <= x2)
     * @throws IllegalArgumentException nếu a == 0
     */
    public static double[] solveQuadratic(double a, double b, double c) {
        if (a == 0) {
            throw new IllegalArgumentException("Hệ số a không được bằng 0.");
        }
        double delta = b * b - 4 * a * c;
        if (delta < 0) {
            return new double[0];                          // vô nghiệm
        } else if (delta == 0) {
            return new double[]{-b / (2 * a)};            // nghiệm kép
        } else {
            double x1 = (-b - Math.sqrt(delta)) / (2 * a);
            double x2 = (-b + Math.sqrt(delta)) / (2 * a);
            return new double[]{Math.min(x1, x2), Math.max(x1, x2)};
        }
    }

    // -----------------------------------------------------------------------
    // 4. Tính số ngày của một tháng
    // -----------------------------------------------------------------------
    /**
     * Tính số ngày của một tháng trong năm.
     * @param month tháng (1–12)
     * @param year  năm  (> 0)
     * @return số ngày trong tháng đó
     * @throws IllegalArgumentException nếu month ngoài [1,12] hoặc year <= 0
     */
    public static int daysInMonth(int month, int year) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Tháng phải trong khoảng 1–12.");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Năm phải lớn hơn 0.");
        }
        switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                throw new IllegalArgumentException("Tháng không hợp lệ.");
        }
    }

    /**
     * Kiểm tra năm nhuận.
     * @param year năm cần kiểm tra
     * @return true nếu là năm nhuận
     */
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // -----------------------------------------------------------------------
    // 5. Kiểm tra n có phải là số nguyên tố hay không
    // -----------------------------------------------------------------------
    /**
     * Kiểm tra n có phải là số nguyên tố không.
     * @param n số nguyên cần kiểm tra
     * @return true nếu n là số nguyên tố
     */
    public static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // -----------------------------------------------------------------------
    // 6. Tính tổng S = 1 - 2 + 3 - 4 + ... + n
    // -----------------------------------------------------------------------
    /**
     * Tính tổng xen kẽ S = 1 - 2 + 3 - 4 + ... + n.
     * @param n số hạng cuối (>= 1)
     * @return giá trị tổng
     * @throws IllegalArgumentException nếu n < 1
     */
    public static long alternatingSum(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("n phải >= 1.");
        }
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                sum -= i;
            } else {
                sum += i;
            }
        }
        return sum;
    }

    // -----------------------------------------------------------------------
    // 7. Tìm UCLN của a và b
    // -----------------------------------------------------------------------
    /**
     * Tìm UCLN (GCD) của hai số nguyên dương a và b bằng thuật toán Euclid.
     * @param a số thứ nhất (> 0)
     * @param b số thứ hai  (> 0)
     * @return UCLN của a và b
     * @throws IllegalArgumentException nếu a hoặc b <= 0
     */
    public static int gcd(int a, int b) {
        if (a <= 0 || b <= 0) {
            throw new IllegalArgumentException("a và b phải lớn hơn 0.");
        }
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // -----------------------------------------------------------------------
    // 8. Tính tổng S = 1! + 2! + 3! + ... + n!
    // -----------------------------------------------------------------------
    /**
     * Tính giai thừa của n.
     * @param n số nguyên không âm
     * @return n!
     * @throws IllegalArgumentException nếu n < 0
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n không được âm.");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    /**
     * Tính tổng S = 1! + 2! + 3! + ... + n!
     * @param n số hạng cuối (>= 1)
     * @return tổng các giai thừa từ 1! đến n!
     * @throws IllegalArgumentException nếu n < 1
     */
    public static long sumOfFactorials(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("n phải >= 1.");
        }
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += factorial(i);
        }
        return sum;
    }
}
