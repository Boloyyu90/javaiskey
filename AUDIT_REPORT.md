# Code Audit Report — Belajar Java
**Tanggal:** 2026-03-28
**Direktori:** `src/`
**Total file diaudit:** 9

---

## Ringkasan Eksekutif

Kode menunjukkan pemahaman fondasi tipe data primitif yang cukup solid, namun belum menyentuh OOP sama sekali. Ditemukan 3 bug (2 di antaranya menyebabkan kode tidak bisa compile/run), beberapa bad practice penamaan, dan gap besar di area control flow, methods, dan OOP.

---

## 1. Status Pemahaman Saat Ini

| Konsep | Status | Bukti |
|---|---|---|
| Deklarasi `public class` | Dikuasai | Semua file benar |
| `main` method signature | Sebagian besar benar | Bug di `KonversiNumber.java` |
| Primitive types (byte, short, int, long, float, double, boolean, char) | Dikuasai | `TipeDataNumber.java` |
| Literal suffix (L, F, 0x, 0b) | Dikuasai | `TipeDataNumber.java` |
| Underscore separator pada number | Dikuasai | `1_000_000` |
| Widening & Narrowing casting | Dipahami | `KonversiNumber.java` |
| Number overflow (penjelasan biner) | Dipahami | Komentar di `KonversiNumber.java` |
| `final` keyword | Sebagian paham | Miskonsepsi di `Variabel.java` |
| `var` keyword + trade-off-nya | Dikuasai | Komentar di `Variabel.java` |
| String concatenation | Dikuasai | `TipeDataString.java` |
| `System.out.println` vs `print` | Dikuasai | Beberapa file |

---

## 2. Bug & Bad Practices

### Bug #1 — `TipeDataBukanPrimitif.java` (FATAL: Tidak Compile)

```java
// SEBELUM (SALAH)
Byte iniByte;
System.out.println(Byte);   // 'Byte' = nama class, bukan variable!

// SESUDAH (BENAR)
Byte iniByte = 100;
System.out.println(iniByte);
```

**Root cause:** Bingung antara nama variable (`iniByte`) dan nama Wrapper class (`Byte`).

---

### Bug #2 — `KonversiNumber.java` (FATAL: JVM Tidak Bisa Jalankan)

```java
// SEBELUM (SALAH)
static void main(String[] args) { ... }

// SESUDAH (BENAR)
public static void main(String[] args) { ... }
```

**Root cause:** Tanpa `public`, JVM tidak bisa memanggil method ini sebagai entry point program.

---

### Bug #3 — `Variabel.java` (Miskonsepsi `final`)

```java
final String name3 = "Uncle Bolo";
// name3 = "Ubah nama";        // <-- INI yang error (reassignment ke final)
// System.out.println(name3);  // <-- INI TIDAK error! Komentar ini SALAH
```

**Root cause:** `final` hanya melarang reassignment. `println(name3)` tetap valid karena hanya membaca nilai.

---

### Bad Practice #1 — Penamaan Variable Tidak Bermakna

```java
// BURUK
byte iniByte = 100;
int wow = 20;
char b = 'B';

// LEBIH BAIK
byte maxAge = 100;
int userScore = 20;
char initialChar = 'B';
```

Prefix `ini` tidak ada dalam Java naming convention. Nama variable harus menjelaskan **isi/tujuan**, bukan tipenya.

---

### Bad Practice #2 — `TipeDataCharacter.java` : Logika Berbelit

```java
// BURUK - 3 variable untuk print 4 karakter
char b = 'B'; char o = 'O'; char l = 'L';
System.out.print(b); System.out.print(o); System.out.print(l); System.out.print(o);

// LEBIH BAIK - jika tujuannya belajar char
char[] word = {'B', 'O', 'L', 'O'};
for (char c : word) System.out.print(c);
```

---

### Bad Practice #3 — `KonversiTipeDataPrimitif.java` : File Kosong + Typo

- Nama file: `KonversiTipeDataPrimitif` → huruf `I` kapital = typo
- Isi file: kosong
- **Tindakan:** Isi atau hapus. File kosong = bukti pola *start-stop*.

---

## 3. Knowledge Gap Analysis

### Tier 1 — BLOCKER (Harus dikuasai minggu ini)

| Gap | Kenapa Kritis |
|---|---|
| Control Flow (`if/else`, `switch`, `for`, `while`) | Kode tidak bisa membuat keputusan apapun saat ini |
| Methods / Functions | Tidak tahu cara memecah kode menjadi unit reusable |
| Arrays | Struktur data paling dasar, belum ada sama sekali |

### Tier 2 — FUNDAMENTAL OOP (Bulan ini)

| Gap | Kenapa Kritis |
|---|---|
| Constructor | Cara membuat object — belum pernah muncul di kode |
| Instance vs Static | Hanya paham static; OOP berjalan di instance |
| Encapsulation (`private` + getter/setter) | Pilar OOP pertama |
| Access Modifiers (`private`, `protected`, `public`) | Hanya `public` yang digunakan |

### Tier 3 — OOP Lanjut (Bulan 2)

- Inheritance & `super` keyword
- Polymorphism & method overriding (`@Override`)
- Abstract class vs Interface

### Tier 4 — Ekosistem Java (Bulan 3+)

- Exception Handling (`try/catch/finally`)
- Collections (`ArrayList`, `HashMap`, `HashSet`)
- Generics
- Package structure & import

---

## 4. Roadmap Belajar

### Minggu 1 — Control Flow

| Hari | Topik | Target Output |
|---|---|---|
| Senin–Selasa | `if/else`, ternary operator | Program cek bilangan positif/negatif/nol |
| Rabu–Kamis | `switch` statement & switch expression | Kalkulator menu pilihan operasi |
| Jumat–Minggu | `for`, `while`, `do-while` | FizzBuzz 1–100, tabel perkalian |

**Milestone:** Tulis FizzBuzz dari nol tanpa referensi.

---

### Minggu 2 — Methods

| Hari | Topik | Target Output |
|---|---|---|
| Senin–Rabu | Deklarasi method, parameter, return type | Refactor kode minggu 1 jadi method-method kecil |
| Kamis–Jumat | Method overloading | Method `hitung()` untuk int, double, dan String |
| Sabtu–Minggu | Scope variable, rekursi dasar | Method faktorial rekursif |

**Milestone:** Program dengan 5+ method yang saling memanggil.

---

### Minggu 3 — OOP Dasar

| Hari | Topik | Target Output |
|---|---|---|
| Senin–Selasa | Class, fields, constructor, object | Class `Mahasiswa` (nama, nim, ipk) |
| Rabu–Kamis | Encapsulation: private + getter/setter + validation | Setter `setIpk()` yang tolak nilai < 0 atau > 4 |
| Jumat–Minggu | `this` keyword, `toString()` override | Class `BankAccount` dengan deposit/withdraw |

**Milestone:** Class dengan state, behavior, dan encapsulation penuh.

---

### Minggu 4 — OOP Intermediate

| Hari | Topik | Target Output |
|---|---|---|
| Senin–Rabu | Inheritance, `extends`, `super` | `Karyawan` → `Manager extends Karyawan` |
| Kamis–Jumat | Polymorphism, `@Override` | Method `hitungGaji()` berbeda di setiap subclass |
| Sabtu–Minggu | Abstract class vs Interface | Kapan pakai `abstract class`, kapan pakai `interface` |

---

### Bulan 2

| Minggu | Topik |
|---|---|
| 5 | Exception Handling (`try/catch/finally`, custom exception) |
| 6 | Arrays & ArrayList |
| 7 | HashMap, HashSet |
| 8 | Mini project — Sistem manajemen sederhana pakai semua konsep |

---

## 5. Dua Aturan Ketat

### Aturan 1: Zero Forward Movement Without Mastery

> Jangan lanjut ke topik berikutnya sebelum bisa menulis kode dari **nol, tanpa referensi**, DAN bisa menjelaskan setiap barisnya dengan kata-kata sendiri.

Test mandiri: tutup semua referensi → buka file baru → tulis ulang dari nol. Kalau tidak bisa, kamu belum siap lanjut.

### Aturan 2: No Orphan Files

> Setiap file yang dibuat WAJIB selesai — ada output yang berjalan, ada konsep yang didemonstrasikan.

File kosong atau setengah jadi adalah bukti fisik pola *start-stop*. Kalau belum siap nulis topiknya, jangan buat filenya dulu.

---

## 6. Tindakan Pertama (Lakukan Sekarang)

- [ ] Perbaiki `TipeDataBukanPrimitif.java` — ganti `Byte` → `iniByte`
- [ ] Perbaiki `KonversiNumber.java` — tambah `public` ke `main`
- [ ] Perbaiki komentar `Variabel.java` — luruskan miskonsepsi `final`
- [ ] Hapus atau isi `KonversiTipeDataPrimitif.java`
- [ ] Buat `ControlFlow.java` — tulis FizzBuzz dengan `if/else` dan `for` loop

---

*Audit dilakukan oleh: Claude Code (Senior Java Backend Engineer role)*
*Versi berikutnya: Setelah Minggu 1 selesai, lakukan audit ulang pada file-file baru.*
