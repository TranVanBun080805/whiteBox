package com.whitebox;

/**
 * ManualTestRunner - Chạy thủ công để xác minh MathUtils hoạt động đúng.
 * Không phụ thuộc JUnit – dùng để kiểm tra nhanh khi build offline.
 */
public class ManualTestRunner {
    static int passed = 0, failed = 0;

    static void check(String name, boolean condition) {
        if (condition) { System.out.println("  PASS: " + name); passed++; }
        else           { System.out.println("  FAIL: " + name); failed++; }
    }

    static void checkException(String name, Runnable r) {
        try { r.run(); System.out.println("  FAIL: " + name + " (no exception)"); failed++; }
        catch (IllegalArgumentException e) { System.out.println("  PASS: " + name); passed++; }
    }

    public static void main(String[] args) {

        System.out.println("=== 1. Chu vi hình chữ nhật ===");
        check("perimeter(5,3)=16", MathUtils.perimeterRectangle(5,3) == 16.0);
        check("perimeter(4,4)=16", MathUtils.perimeterRectangle(4,4) == 16.0);
        checkException("perimeter(0,3)", () -> MathUtils.perimeterRectangle(0,3));
        checkException("perimeter(-1,3)", () -> MathUtils.perimeterRectangle(-1,3));

        System.out.println("=== 2. Diện tích hình chữ nhật ===");
        check("area(5,3)=15", MathUtils.areaRectangle(5,3) == 15.0);
        checkException("area(0,3)", () -> MathUtils.areaRectangle(0,3));

        System.out.println("=== 3. Giải phương trình bậc 2 ===");
        double[] r1 = MathUtils.solveQuadratic(1,-5,6);
        check("PT bậc2: 2 nghiệm", r1.length==2 && r1[0]==2.0 && r1[1]==3.0);
        double[] r2 = MathUtils.solveQuadratic(1,-2,1);
        check("PT bậc2: nghiệm kép 1.0", r2.length==1 && r2[0]==1.0);
        double[] r3 = MathUtils.solveQuadratic(1,1,1);
        check("PT bậc2: vô nghiệm", r3.length==0);
        checkException("PT bậc2 a=0", () -> MathUtils.solveQuadratic(0,1,1));

        System.out.println("=== 4. Số ngày trong tháng ===");
        check("Tháng 1 => 31", MathUtils.daysInMonth(1,2023)==31);
        check("Tháng 4 => 30", MathUtils.daysInMonth(4,2023)==30);
        check("Tháng 2/2024 => 29", MathUtils.daysInMonth(2,2024)==29);
        check("Tháng 2/2023 => 28", MathUtils.daysInMonth(2,2023)==28);
        check("Tháng 2/1900 => 28", MathUtils.daysInMonth(2,1900)==28);
        check("Tháng 2/2000 => 29", MathUtils.daysInMonth(2,2000)==29);
        checkException("Tháng 0", () -> MathUtils.daysInMonth(0,2023));
        checkException("Tháng 13", () -> MathUtils.daysInMonth(13,2023));
        checkException("Năm 0", () -> MathUtils.daysInMonth(1,0));

        System.out.println("=== 5. Số nguyên tố ===");
        check("isPrime(2)=true",  MathUtils.isPrime(2));
        check("isPrime(7)=true",  MathUtils.isPrime(7));
        check("isPrime(97)=true", MathUtils.isPrime(97));
        check("isPrime(1)=false", !MathUtils.isPrime(1));
        check("isPrime(0)=false", !MathUtils.isPrime(0));
        check("isPrime(-5)=false",!MathUtils.isPrime(-5));
        check("isPrime(4)=false", !MathUtils.isPrime(4));
        check("isPrime(9)=false", !MathUtils.isPrime(9));

        System.out.println("=== 6. Tổng xen kẽ ===");
        check("alternatingSum(1)=1",  MathUtils.alternatingSum(1)==1);
        check("alternatingSum(2)=-1", MathUtils.alternatingSum(2)==-1);
        check("alternatingSum(10)=-5",MathUtils.alternatingSum(10)==-5);
        checkException("alternatingSum(0)", () -> MathUtils.alternatingSum(0));

        System.out.println("=== 7. UCLN ===");
        check("gcd(12,8)=4",  MathUtils.gcd(12,8)==4);
        check("gcd(7,5)=1",   MathUtils.gcd(7,5)==1);
        check("gcd(36,48)=12",MathUtils.gcd(36,48)==12);
        checkException("gcd(0,5)", () -> MathUtils.gcd(0,5));
        checkException("gcd(-1,5)", () -> MathUtils.gcd(-1,5));

        System.out.println("=== 8. Giai thừa & Tổng giai thừa ===");
        check("factorial(0)=1",   MathUtils.factorial(0)==1);
        check("factorial(5)=120", MathUtils.factorial(5)==120);
        checkException("factorial(-1)", () -> MathUtils.factorial(-1));
        check("sumOfFactorials(1)=1",  MathUtils.sumOfFactorials(1)==1);
        check("sumOfFactorials(3)=9",  MathUtils.sumOfFactorials(3)==9);
        check("sumOfFactorials(5)=153",MathUtils.sumOfFactorials(5)==153);
        checkException("sumOfFactorials(0)", () -> MathUtils.sumOfFactorials(0));

        System.out.println("\n==========================================");
        System.out.println(" KẾT QUẢ: " + passed + " PASS, " + failed + " FAIL");
        System.out.println("==========================================");
    }
}
