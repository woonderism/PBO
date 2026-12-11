# Pertemuan 11 — Exception Handling (Java)

**Mata Kuliah:** Pemrograman Berbasis Objek (PBO)  
**Nama:** Nisa Azzahra Abdullah (20250803065)  
**Universitas Esa Unggul — Fakultas Ilmu Komputer**

---

## 📚 Ringkasan Kegiatan Pembelajaran

Pada pertemuan hari ini, saya mempelajari cara menangani error dalam program Java menggunakan exception handling. Materi yang dipelajari meliputi penggunaan `try-catch`, `finally`, `throw`, dan `throws`. Selain itu, saya juga belajar menggunakan `while(true)` untuk mengulang input ketika terjadi kesalahan, serta multi-catch untuk menangani beberapa jenis exception. Dari latihan yang diberikan, saya jadi lebih memahami bagaimana program tetap bisa berjalan dan memberikan pesan yang sesuai ketika pengguna memasukkan data yang tidak valid.

---

## 📝 Jawaban Soal

### Soal 1 — Tebak Output (`try`, `catch`, `finally`)

**Kode Program:**

```java
package PT11;

public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};

        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }

        System.out.println("E");
    }
}
```

**Output:**

```text
A
C
D
E
```

**Penjelasan:**

Program mencetak `A`, kemudian mencoba mengakses `angka[3]`. Karena array hanya memiliki indeks 0, 1, dan 2, terjadi error sehingga program masuk ke `catch` dan mencetak `C`. Setelah itu, `finally` tetap dijalankan dan mencetak `D`, lalu program melanjutkan proses dengan mencetak `E`.

Huruf `B` tidak muncul karena program sudah mengalami error sebelum perintah tersebut dijalankan.

---

### Soal 2 — Identifikasi Jenis Exception

1. **ArithmeticException**

   Terjadi pada kode `int hasil = 15 / 0;` karena program melakukan pembagian dengan angka nol.

2. **NullPointerException**

   Terjadi pada kode `String nama = null; nama.length();` karena program mencoba menggunakan method `length()` pada variabel yang bernilai `null`.

3. **NumberFormatException**

   Terjadi pada kode `Integer.parseInt("sepuluh");` karena teks `"sepuluh"` bukan angka sehingga tidak bisa diubah menjadi integer.

4. **ArrayIndexOutOfBoundsException**

   Terjadi pada kode `int[] data = {1, 2}; data[5];` karena program mencoba mengakses indeks ke-5, sedangkan array hanya memiliki indeks 0 dan 1.

---

### Soal 3 — Cari dan Perbaiki Bug (Debugging)

**Kode Sebelum Perbaikan (Before):**

```java
package PT11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
            }
        }
    }
}
```

**Kesalahan pada Kode:**

Pada kode awal, urutan `catch` kurang tepat karena `catch (Exception e)` ditulis sebelum `catch (InputMismatchException e)`. Akibatnya, program mengalami error saat kompilasi karena `InputMismatchException` sudah tercakup oleh `Exception`.

Selain itu, input yang salah belum dibersihkan. Hal ini bisa membuat program terus membaca input yang sama ketika terjadi kesalahan.

**Kode Setelah Perbaikan (After):**

```java
package PT11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine();
            }
        }
    }
}
```

**Penjelasan:**

Perbaikannya dilakukan dengan memindahkan `InputMismatchException` menjadi catch yang digunakan dan menambahkan `sc.nextLine()` untuk membersihkan input yang salah. Dengan begitu, pengguna bisa memasukkan ulang umur sampai data yang dimasukkan benar.

**Output:**

```text
Masukkan umur: dua tiga
Harus berupa angka!
Masukkan umur: 23
Umur: 23
```

---

### Soal 4 — Penggunaan `throw` dan `throws`

**Kode Program:**

```java
package PT11;

import java.util.Scanner;

public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah)
            throws Exception {

        if (jumlah <= 0) {
            throw new Exception(
                "Jumlah penarikan harus lebih dari 0"
            );
        }

        if (jumlah > saldo) {
            throw new Exception(
                "Saldo tidak mencukupi"
            );
        }

        System.out.println(
            "Penarikan berhasil. Sisa saldo: "
            + (saldo - jumlah)
        );
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan saldo: ");
        int saldo = sc.nextInt();

        System.out.print("Masukkan jumlah penarikan: ");
        int jumlah = sc.nextInt();

        try {
            tarikSaldo(saldo, jumlah);

        } catch (Exception e) {
            System.out.println(
                "Terjadi kesalahan: " + e.getMessage()
            );
        }

        sc.close();
    }
}
```

**Penjelasan:**

Program meminta pengguna memasukkan saldo dan jumlah penarikan. Method `tarikSaldo()` akan memeriksa apakah jumlah penarikan valid. Jika jumlahnya kurang dari atau sama dengan nol atau melebihi saldo, program akan melempar exception menggunakan `throw`. Jika penarikan berhasil, program menampilkan sisa saldo. Sementara itu, `throws` digunakan pada method untuk menandakan bahwa method tersebut bisa menghasilkan exception, yang kemudian ditangani dengan `try-catch` di `main()`.

**Output (Penarikan Berhasil):**

```text
Masukkan saldo: 35000
Masukkan jumlah penarikan: 5000
Penarikan berhasil. Sisa saldo: 30000
```

**Output (Saldo Tidak Mencukupi):**

```text
Masukkan saldo: 50000
Masukkan jumlah penarikan: 75000
Terjadi kesalahan: Saldo tidak mencukupi
```

**Output (Jumlah Penarikan 0):**

```text
Masukkan saldo: 40000
Masukkan jumlah penarikan: 0
Terjadi kesalahan: Jumlah penarikan harus lebih dari 0
```

---

### Soal 5 — Praktik Ngoding (Multi-catch + Loop + `finally`)

**Kode Program:**

```java
package PT11;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan pertama (a): ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan kedua (b): ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException | ArithmeticException e) {

                if (e instanceof InputMismatchException) {
                    System.out.println(
                        "Input harus berupa bilangan bulat!"
                    );
                    sc.nextLine();

                } else {
                    System.out.println(
                        "Bilangan kedua tidak boleh 0!"
                    );
                }

            } finally {
                System.out.println(
                    "--- Proses pengecekan selesai ---"
                );
            }
        }

        sc.close();
    }
}
```

**Penjelasan:**

Program meminta dua bilangan bulat untuk dihitung hasil pembagiannya. Jika input bukan angka, program menampilkan pesan kesalahan. Jika bilangan kedua bernilai nol, program juga menampilkan pesan kesalahan karena tidak bisa melakukan pembagian dengan nol.

Penggunaan `while(true)` membuat program mengulang input sampai pembagian berhasil. Setelah berhasil, `break` menghentikan perulangan. Sementara itu, `finally` akan selalu menampilkan pesan bahwa proses pengecekan selesai pada setiap percobaan.

**Output:**

```text
Masukkan bilangan pertama (a): sepuluh
Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan pertama (a): 50
Masukkan bilangan kedua (b): 5
Hasil pembagian: 10
--- Proses pengecekan selesai ---
```

---

## ▶️ Cara Menjalankan

Dari folder induk package `PT11`, jalankan perintah berikut melalui terminal:

```bash
javac PT11/Soal1.java
java PT11.Soal1
```

Ganti `Soal1` dengan `Soal3`, `Soal4`, atau `Soal5` untuk menjalankan soal lainnya.

---

## Kesimpulan

Dari praktikum hari ini, saya belajar bahwa exception handling berguna untuk menangani kesalahan saat program dijalankan. Saya juga mencoba menerapkan `try-catch`, `finally`, `throw`, `throws`, dan perulangan agar program bisa menangani input yang salah dengan lebih baik.
