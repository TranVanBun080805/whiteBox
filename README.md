# Java White Box Testing – Bài thực hành Kiểm thử hộp trắng

## Mô tả
Dự án Java thực hành **kiểm thử hộp trắng** gồm 8 chương trình, mỗi chương trình
được thiết kế để đạt **100% Statement Coverage** và **100% Branch Coverage** thông qua JUnit 5.

---

## Cấu trúc dự án

```
java-white-box/
├── pom.xml
└── src/
    ├── main/java/com/whitebox/
    │   └── MathUtils.java          ← 8 chương trình chính
    └── test/java/com/whitebox/
        └── MathUtilsTest.java      ← Toàn bộ test case JUnit 5
```

---

## Danh sách 8 chương trình

| # | Chương trình | Phương thức |
|---|---|---|
| 1 | Tính chu vi hình chữ nhật | `perimeterRectangle(width, height)` |
| 2 | Tính diện tích hình chữ nhật | `areaRectangle(width, height)` |
| 3 | Giải phương trình bậc 2 | `solveQuadratic(a, b, c)` |
| 4 | Tính số ngày của một tháng | `daysInMonth(month, year)` |
| 5 | Kiểm tra số nguyên tố | `isPrime(n)` |
| 6 | Tính tổng S = 1 - 2 + 3 - 4 + … + n | `alternatingSum(n)` |
| 7 | Tìm UCLN của a và b | `gcd(a, b)` |
| 8 | Tính tổng S = 1! + 2! + … + n! | `sumOfFactorials(n)`, `factorial(n)` |

---

## Yêu cầu

- Java 11+
- Maven 3.8+

---

## Cách chạy

### Chạy toàn bộ test

```bash
mvn test
```

### Chạy và sinh báo cáo coverage (JaCoCo)

```bash
mvn test
# Xem báo cáo tại: target/site/jacoco/index.html
```

---

## Phân tích mã nguồn (White-box analysis)

### MathUtils.java

| Phương thức | Câu lệnh | Nhánh điều kiện | Vòng lặp | Đường đi logic |
|---|---|---|---|---|
| `perimeterRectangle` | if, return | 2 nhánh (hợp lệ / ngoại lệ) | Không | 2 đường |
| `areaRectangle` | if, return | 2 nhánh | Không | 2 đường |
| `solveQuadratic` | if-else if-else | 4 nhánh (a=0, Δ<0, Δ=0, Δ>0) | Không | 4 đường |
| `daysInMonth` | switch, if | nhiều nhánh tháng + nhánh nhuận | Không | 16+ đường |
| `isPrime` | if, for | 5 nhánh | for (tuyến tính) | 5+ đường |
| `alternatingSum` | if, for, if | 3 nhánh | for + if chẵn/lẻ | 4 đường |
| `gcd` | if, while | 2 nhánh chính | while | 3 đường |
| `factorial` | if, for | 2 nhánh | for | 3 đường |
| `sumOfFactorials` | if, for | 2 nhánh | for | 3 đường |

---

## GitHub Issues

### Issue #1 – Viết test JUnit kiểm thử hộp trắng cho các luồng xử lý hợp lệ

**Mô tả:**
Viết các test case JUnit 5 kiểm tra các luồng **happy-path** (dữ liệu hợp lệ, đầu ra đúng)
cho tất cả 8 chương trình trong `MathUtils`.

**Acceptance Criteria:**
- [ ] Mỗi phương thức có ít nhất 2–3 test case với input hợp lệ
- [ ] Tất cả assertions đều pass
- [ ] Statement coverage đạt 100% với các test case này (kết hợp Issue #2)

**Test cases thuộc Issue #1** (đánh dấu `[HP]` trong code):
- `perimeterRectangle(5, 3)` → 16.0
- `areaRectangle(5, 3)` → 15.0
- `solveQuadratic(1, -5, 6)` → {2.0, 3.0} (Δ > 0)
- `solveQuadratic(1, -2, 1)` → {1.0} (Δ = 0)
- `daysInMonth(1..12, year)` → số ngày chính xác
- `isPrime(2, 3, 7, 13, 97)` → true
- `alternatingSum(1..10)` → giá trị đúng
- `gcd(12, 8)` → 4
- `factorial(5)` → 120
- `sumOfFactorials(5)` → 153

---

### Issue #2 – Viết test JUnit kiểm thử hộp trắng cho các nhánh lỗi, điều kiện biên, vòng lặp và ngoại lệ

**Mô tả:**
Viết các test case JUnit 5 kiểm tra:
1. **Nhánh lỗi** – input không hợp lệ gây ra `IllegalArgumentException`
2. **Điều kiện biên** – giá trị tại biên: 0, 1, giá trị tối thiểu/tối đa
3. **Vòng lặp** – vòng lặp không thực thi / thực thi 1 lần / nhiều lần
4. **Ngoại lệ** – xác nhận đúng exception type và message

**Acceptance Criteria:**
- [ ] Mỗi nhánh `if/else/switch` đều có ít nhất 1 test case cho nhánh `false`
- [ ] Tất cả `assertThrows` đều pass đúng exception
- [ ] Branch coverage đạt 100% khi kết hợp với Issue #1

**Test cases thuộc Issue #2** (đánh dấu `[ERR]` trong code):
- `perimeterRectangle(0, 3)`, `(-1, 3)` → exception
- `solveQuadratic(0, 2, 1)` → exception; `(1,1,1)` → Δ < 0, vô nghiệm
- `daysInMonth(0, 2023)`, `(13, 2023)`, `(1, 0)` → exception
- `daysInMonth(2, 1900)` → 28 (năm thế kỷ không nhuận)
- `isPrime(0), isPrime(1), isPrime(-5), isPrime(4), isPrime(9)` → false
- `alternatingSum(0), alternatingSum(-1)` → exception
- `gcd(0, 5), gcd(-3, 5)` → exception
- `factorial(-1)` → exception
- `sumOfFactorials(0), sumOfFactorials(-1)` → exception
