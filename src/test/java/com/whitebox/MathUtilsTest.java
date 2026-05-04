package com.whitebox;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * MathUtilsTest - Kiểm thử hộp trắng cho lớp MathUtils.
 *
 * Mục tiêu:
 *  - 100% Statement Coverage  (mọi câu lệnh đều được thực thi)
 *  - 100% Branch Coverage     (mọi nhánh if/else/switch đều được kiểm thử)
 *
 * Phân loại:
 *  Issue #1 – Luồng xử lý hợp lệ  (happy-path tests)
 *  Issue #2 – Nhánh lỗi, điều kiện biên, vòng lặp và ngoại lệ
 */
class MathUtilsTest {

    // =======================================================================
    // 1. Chu vi hình chữ nhật
    // =======================================================================
    @Nested
    @DisplayName("1. Chu vi hình chữ nhật")
    class PerimeterRectangleTest {

        // --- Issue #1: Luồng hợp lệ ---
        @Test
        @DisplayName("[HP] Chu vi với width=5, height=3 => 16.0")
        void testPerimeter_validInputs() {
            assertEquals(16.0, MathUtils.perimeterRectangle(5, 3), 1e-9);
        }

        @Test
        @DisplayName("[HP] Chu vi hình vuông width=height=4 => 16.0")
        void testPerimeter_square() {
            assertEquals(16.0, MathUtils.perimeterRectangle(4, 4), 1e-9);
        }

        @Test
        @DisplayName("[HP] Chu vi với số thực width=2.5, height=1.5 => 8.0")
        void testPerimeter_decimal() {
            assertEquals(8.0, MathUtils.perimeterRectangle(2.5, 1.5), 1e-9);
        }

        // --- Issue #2: Nhánh lỗi / biên ---
        @Test
        @DisplayName("[ERR] width=0 => IllegalArgumentException")
        void testPerimeter_widthZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> MathUtils.perimeterRectangle(0, 3));
        }

        @Test
        @DisplayName("[ERR] height=0 => IllegalArgumentException")
        void testPerimeter_heightZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> MathUtils.perimeterRectangle(3, 0));
        }

        @Test
        @DisplayName("[ERR] width âm => IllegalArgumentException")
        void testPerimeter_negativeWidth() {
            assertThrows(IllegalArgumentException.class,
                    () -> MathUtils.perimeterRectangle(-1, 3));
        }

        @Test
        @DisplayName("[ERR] height âm => IllegalArgumentException")
        void testPerimeter_negativeHeight() {
            assertThrows(IllegalArgumentException.class,
                    () -> MathUtils.perimeterRectangle(3, -1));
        }
    }

    // =======================================================================
    // 2. Diện tích hình chữ nhật
    // =======================================================================
    @Nested
    @DisplayName("2. Diện tích hình chữ nhật")
    class AreaRectangleTest {

        // --- Issue #1 ---
        @Test
        @DisplayName("[HP] Diện tích width=5, height=3 => 15.0")
        void testArea_valid() {
            assertEquals(15.0, MathUtils.areaRectangle(5, 3), 1e-9);
        }

        @Test
        @DisplayName("[HP] Diện tích hình vuông 4x4 => 16.0")
        void testArea_square() {
            assertEquals(16.0, MathUtils.areaRectangle(4, 4), 1e-9);
        }

        @Test
        @DisplayName("[HP] Diện tích số thực 2.5 x 4.0 => 10.0")
        void testArea_decimal() {
            assertEquals(10.0, MathUtils.areaRectangle(2.5, 4.0), 1e-9);
        }

        // --- Issue #2 ---
        @Test
        @DisplayName("[ERR] width=0 => IllegalArgumentException")
        void testArea_widthZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> MathUtils.areaRectangle(0, 3));
        }

        @Test
        @DisplayName("[ERR] height=0 => IllegalArgumentException")
        void testArea_heightZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> MathUtils.areaRectangle(3, 0));
        }

        @Test
        @DisplayName("[ERR] width âm => IllegalArgumentException")
        void testArea_negativeWidth() {
            assertThrows(IllegalArgumentException.class,
                    () -> MathUtils.areaRectangle(-2, 3));
        }
    }

    // =======================================================================
    // 3. Giải phương trình bậc 2
    // =======================================================================
    @Nested
    @DisplayName("3. Giải phương trình bậc 2")
    class SolveQuadraticTest {

        // --- Issue #1 ---
        @Test
        @DisplayName("[HP] Delta > 0: x²-5x+6=0 => x1=2, x2=3")
        void testSolve_twoDifferentRoots() {
            double[] roots = MathUtils.solveQuadratic(1, -5, 6);
            assertEquals(2, roots.length);
            assertEquals(2.0, roots[0], 1e-9);
            assertEquals(3.0, roots[1], 1e-9);
        }

        @Test
        @DisplayName("[HP] Delta = 0: x²-2x+1=0 => x=-1 (nghiệm kép)")
        void testSolve_doubleRoot() {
            double[] roots = MathUtils.solveQuadratic(1, -2, 1);
            assertEquals(1, roots.length);
            assertEquals(1.0, roots[0], 1e-9);
        }

        // --- Issue #2 ---
        @Test
        @DisplayName("[ERR] Delta < 0: x²+x+1=0 => vô nghiệm")
        void testSolve_noRoots() {
            double[] roots = MathUtils.solveQuadratic(1, 1, 1);
            assertEquals(0, roots.length);
        }

        @Test
        @DisplayName("[ERR] a=0 => IllegalArgumentException")
        void testSolve_aIsZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> MathUtils.solveQuadratic(0, 2, 1));
        }

        @Test
        @DisplayName("[HP] Nghiệm âm: x²+5x+6=0 => x1=-3, x2=-2")
        void testSolve_negativeRoots() {
            double[] roots = MathUtils.solveQuadratic(1, 5, 6);
            assertEquals(2, roots.length);
            assertEquals(-3.0, roots[0], 1e-9);
            assertEquals(-2.0, roots[1], 1e-9);
        }

        @Test
        @DisplayName("[HP] a âm: -x²+3x-2=0 => x1=1, x2=2")
        void testSolve_negativeA() {
            double[] roots = MathUtils.solveQuadratic(-1, 3, -2);
            assertEquals(2, roots.length);
            assertEquals(1.0, roots[0], 1e-9);
            assertEquals(2.0, roots[1], 1e-9);
        }
    }

    // =======================================================================
    // 4. Số ngày trong tháng
    // =======================================================================
    @Nested
    @DisplayName("4. Số ngày trong tháng")
    class DaysInMonthTest {

        // --- Issue #1: tháng 31 ngày ---
        @Test @DisplayName("[HP] Tháng 1 => 31") void testJan() { assertEquals(31, MathUtils.daysInMonth(1, 2023)); }
        @Test @DisplayName("[HP] Tháng 3 => 31") void testMar() { assertEquals(31, MathUtils.daysInMonth(3, 2023)); }
        @Test @DisplayName("[HP] Tháng 5 => 31") void testMay() { assertEquals(31, MathUtils.daysInMonth(5, 2023)); }
        @Test @DisplayName("[HP] Tháng 7 => 31") void testJul() { assertEquals(31, MathUtils.daysInMonth(7, 2023)); }
        @Test @DisplayName("[HP] Tháng 8 => 31") void testAug() { assertEquals(31, MathUtils.daysInMonth(8, 2023)); }
        @Test @DisplayName("[HP] Tháng 10 => 31") void testOct() { assertEquals(31, MathUtils.daysInMonth(10, 2023)); }
        @Test @DisplayName("[HP] Tháng 12 => 31") void testDec() { assertEquals(31, MathUtils.daysInMonth(12, 2023)); }

        // 30 ngày
        @Test @DisplayName("[HP] Tháng 4 => 30") void testApr() { assertEquals(30, MathUtils.daysInMonth(4, 2023)); }
        @Test @DisplayName("[HP] Tháng 6 => 30") void testJun() { assertEquals(30, MathUtils.daysInMonth(6, 2023)); }
        @Test @DisplayName("[HP] Tháng 9 => 30") void testSep() { assertEquals(30, MathUtils.daysInMonth(9, 2023)); }
        @Test @DisplayName("[HP] Tháng 11 => 30") void testNov() { assertEquals(30, MathUtils.daysInMonth(11, 2023)); }

        // Tháng 2
        @Test @DisplayName("[HP] Tháng 2 năm nhuận (2000) => 29") void testFebLeap() { assertEquals(29, MathUtils.daysInMonth(2, 2000)); }
        @Test @DisplayName("[HP] Tháng 2 năm nhuận (2024) => 29") void testFebLeap2024() { assertEquals(29, MathUtils.daysInMonth(2, 2024)); }
        @Test @DisplayName("[HP] Tháng 2 năm thường (2023) => 28") void testFebNormal() { assertEquals(28, MathUtils.daysInMonth(2, 2023)); }
        @Test @DisplayName("[HP] Tháng 2 năm 1900 (chia hết 100, không chia hết 400) => 28") void testFebCentury() { assertEquals(28, MathUtils.daysInMonth(2, 1900)); }

        // --- Issue #2: Nhánh lỗi ---
        @Test @DisplayName("[ERR] Tháng 0 => IllegalArgumentException") void testMonth0() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.daysInMonth(0, 2023));
        }
        @Test @DisplayName("[ERR] Tháng 13 => IllegalArgumentException") void testMonth13() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.daysInMonth(13, 2023));
        }
        @Test @DisplayName("[ERR] Năm 0 => IllegalArgumentException") void testYear0() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.daysInMonth(1, 0));
        }
        @Test @DisplayName("[ERR] Năm âm => IllegalArgumentException") void testYearNeg() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.daysInMonth(1, -1));
        }
    }

    // =======================================================================
    // 5. Kiểm tra số nguyên tố
    // =======================================================================
    @Nested
    @DisplayName("5. Kiểm tra số nguyên tố")
    class IsPrimeTest {

        // --- Issue #1 ---
        @Test @DisplayName("[HP] 2 là số nguyên tố") void testPrime2() { assertTrue(MathUtils.isPrime(2)); }
        @Test @DisplayName("[HP] 3 là số nguyên tố") void testPrime3() { assertTrue(MathUtils.isPrime(3)); }
        @Test @DisplayName("[HP] 7 là số nguyên tố") void testPrime7() { assertTrue(MathUtils.isPrime(7)); }
        @Test @DisplayName("[HP] 13 là số nguyên tố") void testPrime13() { assertTrue(MathUtils.isPrime(13)); }
        @Test @DisplayName("[HP] 97 là số nguyên tố") void testPrime97() { assertTrue(MathUtils.isPrime(97)); }

        // --- Issue #2: Nhánh lỗi / biên ---
        @Test @DisplayName("[ERR] 1 không phải số nguyên tố") void testNotPrime1() { assertFalse(MathUtils.isPrime(1)); }
        @Test @DisplayName("[ERR] 0 không phải số nguyên tố") void testNotPrime0() { assertFalse(MathUtils.isPrime(0)); }
        @Test @DisplayName("[ERR] Số âm không phải số nguyên tố") void testNotPrimeNeg() { assertFalse(MathUtils.isPrime(-5)); }
        @Test @DisplayName("[ERR] 4 không phải số nguyên tố (chẵn)") void testNotPrime4() { assertFalse(MathUtils.isPrime(4)); }
        @Test @DisplayName("[ERR] 9 không phải số nguyên tố (3x3)") void testNotPrime9() { assertFalse(MathUtils.isPrime(9)); }
        @Test @DisplayName("[ERR] 25 không phải số nguyên tố (5x5)") void testNotPrime25() { assertFalse(MathUtils.isPrime(25)); }
        @Test @DisplayName("[ERR] 100 không phải số nguyên tố") void testNotPrime100() { assertFalse(MathUtils.isPrime(100)); }
    }

    // =======================================================================
    // 6. Tổng xen kẽ S = 1 - 2 + 3 - 4 + ... + n
    // =======================================================================
    @Nested
    @DisplayName("6. Tổng xen kẽ S = 1 - 2 + 3 - 4 + ... + n")
    class AlternatingSumTest {

        // --- Issue #1 ---
        @Test @DisplayName("[HP] n=1 => 1") void testN1() { assertEquals(1, MathUtils.alternatingSum(1)); }
        @Test @DisplayName("[HP] n=2 => -1") void testN2() { assertEquals(-1, MathUtils.alternatingSum(2)); }
        @Test @DisplayName("[HP] n=3 => 2") void testN3() { assertEquals(2, MathUtils.alternatingSum(3)); }
        @Test @DisplayName("[HP] n=4 => -2") void testN4() { assertEquals(-2, MathUtils.alternatingSum(4)); }
        @Test @DisplayName("[HP] n=10 => -5") void testN10() { assertEquals(-5, MathUtils.alternatingSum(10)); }
        @Test @DisplayName("[HP] n=5 => 3") void testN5() { assertEquals(3, MathUtils.alternatingSum(5)); }

        // --- Issue #2 ---
        @Test @DisplayName("[ERR] n=0 => IllegalArgumentException") void testN0() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.alternatingSum(0));
        }
        @Test @DisplayName("[ERR] n=-1 => IllegalArgumentException") void testNNeg() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.alternatingSum(-1));
        }
    }

    // =======================================================================
    // 7. UCLN (GCD)
    // =======================================================================
    @Nested
    @DisplayName("7. Tìm UCLN của a và b")
    class GcdTest {

        // --- Issue #1 ---
        @Test @DisplayName("[HP] gcd(12, 8) = 4") void testGcd_12_8() { assertEquals(4, MathUtils.gcd(12, 8)); }
        @Test @DisplayName("[HP] gcd(7, 5) = 1") void testGcd_7_5() { assertEquals(1, MathUtils.gcd(7, 5)); }
        @Test @DisplayName("[HP] gcd(100, 75) = 25") void testGcd_100_75() { assertEquals(25, MathUtils.gcd(100, 75)); }
        @Test @DisplayName("[HP] gcd(a, a) = a") void testGcd_same() { assertEquals(6, MathUtils.gcd(6, 6)); }
        @Test @DisplayName("[HP] gcd(1, n) = 1") void testGcd_one() { assertEquals(1, MathUtils.gcd(1, 9)); }
        @Test @DisplayName("[HP] gcd(36, 48) = 12") void testGcd_36_48() { assertEquals(12, MathUtils.gcd(36, 48)); }

        // --- Issue #2 ---
        @Test @DisplayName("[ERR] a=0 => IllegalArgumentException") void testGcdA0() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.gcd(0, 5));
        }
        @Test @DisplayName("[ERR] b=0 => IllegalArgumentException") void testGcdB0() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.gcd(5, 0));
        }
        @Test @DisplayName("[ERR] a âm => IllegalArgumentException") void testGcdANeg() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.gcd(-3, 5));
        }
        @Test @DisplayName("[ERR] b âm => IllegalArgumentException") void testGcdBNeg() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.gcd(3, -5));
        }
    }

    // =======================================================================
    // 8. Giai thừa & Tổng giai thừa
    // =======================================================================
    @Nested
    @DisplayName("8a. Giai thừa n!")
    class FactorialTest {

        // --- Issue #1 ---
        @Test @DisplayName("[HP] 0! = 1") void testFact0() { assertEquals(1, MathUtils.factorial(0)); }
        @Test @DisplayName("[HP] 1! = 1") void testFact1() { assertEquals(1, MathUtils.factorial(1)); }
        @Test @DisplayName("[HP] 5! = 120") void testFact5() { assertEquals(120, MathUtils.factorial(5)); }
        @Test @DisplayName("[HP] 10! = 3628800") void testFact10() { assertEquals(3628800L, MathUtils.factorial(10)); }

        // --- Issue #2 ---
        @Test @DisplayName("[ERR] n âm => IllegalArgumentException") void testFactNeg() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.factorial(-1));
        }
    }

    @Nested
    @DisplayName("8b. Tổng S = 1! + 2! + ... + n!")
    class SumOfFactorialsTest {

        // --- Issue #1 ---
        @Test @DisplayName("[HP] n=1 => 1")  void testSum1() { assertEquals(1,   MathUtils.sumOfFactorials(1)); }
        @Test @DisplayName("[HP] n=2 => 3")  void testSum2() { assertEquals(3,   MathUtils.sumOfFactorials(2)); }
        @Test @DisplayName("[HP] n=3 => 9")  void testSum3() { assertEquals(9,   MathUtils.sumOfFactorials(3)); }
        @Test @DisplayName("[HP] n=4 => 33") void testSum4() { assertEquals(33,  MathUtils.sumOfFactorials(4)); }
        @Test @DisplayName("[HP] n=5 => 153") void testSum5() { assertEquals(153, MathUtils.sumOfFactorials(5)); }

        // --- Issue #2 ---
        @Test @DisplayName("[ERR] n=0 => IllegalArgumentException") void testSum0() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.sumOfFactorials(0));
        }
        @Test @DisplayName("[ERR] n âm => IllegalArgumentException") void testSumNeg() {
            assertThrows(IllegalArgumentException.class, () -> MathUtils.sumOfFactorials(-1));
        }
    }
}
