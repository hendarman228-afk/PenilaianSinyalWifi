# PenilaianSinyalWifi

Sistem Penilaian Kualitas Sinyal WiFi/Jaringan — aplikasi console berbasis Java untuk menghitung rata-rata kekuatan sinyal (RSSI), mengategorikan kualitas sinyal, dan menganalisis stabilitas jaringan berdasarkan RSSI dan packet loss.

Proyek UTS Perorangan — Mata Kuliah Algoritma Pemrograman, Program Studi Teknik Elektro.

## Latar Belakang

Perkembangan teknologi jaringan nirkabel (WiFi) telah menjadi bagian penting dalam infrastruktur komunikasi data modern, baik di lingkungan rumah, perkantoran, maupun industri. Kualitas sinyal WiFi sangat memengaruhi kestabilan koneksi, kecepatan transfer data, dan pengalaman pengguna secara keseluruhan. Dalam bidang Teknik Elektro, pemahaman terhadap kekuatan sinyal elektromagnetik — yang pada jaringan nirkabel direpresentasikan melalui parameter *Received Signal Strength Indicator* (RSSI) dalam satuan dBm — merupakan kompetensi dasar yang berkaitan langsung dengan materi propagasi gelombang, pengukuran, dan instrumentasi.

Permasalahan yang sering muncul di lapangan adalah nilai RSSI yang bersifat teknis dan berbentuk angka negatif sulit diinterpretasikan secara langsung oleh pengguna awam maupun teknisi pemula. Sebagai contoh, nilai RSSI −45 dBm tidak secara otomatis memberi informasi apakah sinyal tersebut tergolong baik atau buruk tanpa adanya acuan kategori yang jelas. Selain itu, proses evaluasi kualitas jaringan umumnya memerlukan beberapa kali pengukuran pada titik yang berbeda, kemudian dirata-ratakan untuk memperoleh gambaran kondisi sinyal yang representatif. Apabila dilakukan secara manual, proses ini rentan terhadap kesalahan perhitungan dan memakan waktu, terutama ketika jumlah data pengukuran cukup banyak.

Di sisi lain, penilaian stabilitas suatu jaringan tidak dapat hanya didasarkan pada kekuatan sinyal semata, melainkan juga perlu mempertimbangkan parameter lain seperti *packet loss*, yaitu persentase paket data yang gagal terkirim. Kombinasi antara RSSI dan packet loss memberikan gambaran yang lebih akurat mengenai layak atau tidaknya suatu jaringan digunakan, sehingga diperlukan suatu sistem yang mampu mengolah kedua parameter tersebut secara terintegrasi.

Berdasarkan permasalahan tersebut, dibutuhkan sebuah program yang dapat membantu proses pengukuran dan evaluasi kualitas sinyal WiFi/jaringan secara otomatis, cepat, dan konsisten. Program *Sistem Penilaian Kualitas Sinyal WiFi/Jaringan* ini dikembangkan menggunakan bahasa pemrograman Java dalam bentuk aplikasi console, dengan menerapkan konsep algoritma pemrograman seperti percabangan, perulangan, dan validasi input, sehingga mampu menghitung rata-rata kekuatan sinyal, mengategorikan kualitas sinyal berdasarkan ambang batas tertentu, serta menentukan status stabilitas jaringan berdasarkan kombinasi RSSI dan packet loss. Program ini diharapkan dapat menjadi alat bantu sederhana bagi mahasiswa Teknik Elektro dalam memahami penerapan algoritma pemrograman pada permasalahan nyata di bidang telekomunikasi dan jaringan.

## Algoritma

### 1. Algoritma Utama

```
Mulai
  Ulangi
    Tampilkan menu utama
    Baca pilihan pengguna
    Jika pilihan = 1, maka panggil HitungRataRataRSSI
    Jika pilihan = 2, maka panggil AnalisisKondisiJaringan
    Jika pilihan = 3, maka panggil TampilkanInfoProgram
    Jika pilihan = 4, maka tampilkan pesan selesai
    Jika pilihan selain 1-4, maka tampilkan pesan kesalahan
  Sampai pilihan = 4
Selesai
```

### 2. Algoritma HitungRataRataRSSI (Menu 1)

```
Mulai
  Ulangi
    Baca jumlah sampel (n)
    Jika n < 1 atau n > 20, tampilkan pesan kesalahan
  Sampai n valid
  total ← 0
  Untuk i = 1 sampai n, lakukan
    Ulangi
      Baca nilai RSSI
      Jika RSSI < -100 atau RSSI > 0, tampilkan pesan kesalahan
    Sampai RSSI valid
    total ← total + RSSI
  rata_rata ← total / n
  Jika rata_rata >= -50, kategori = "Sangat baik"
  Sebaliknya jika rata_rata >= -60, kategori = "Baik"
  Sebaliknya jika rata_rata >= -70, kategori = "Cukup"
  Sebaliknya kategori = "Buruk"
  Tampilkan rata_rata dan kategori
Selesai
```

### 3. Algoritma AnalisisKondisiJaringan (Menu 2)

```
Mulai
  Baca RSSI (validasi -100 s.d. 0)
  Baca packet loss (validasi 0 s.d. 100, negatif ditolak)
  Jika RSSI >= -60 DAN packet_loss <= 5, status = "Stabil"
  Sebaliknya jika RSSI >= -70 DAN packet_loss <= 15, status = "Cukup stabil"
  Sebaliknya status = "Tidak stabil"
  Tampilkan RSSI, packet_loss, status
Selesai
```

## Flowchart

### Flowchart Utama (Menu & Routing)

```mermaid
flowchart TD
    classDef default fill:#ffffff,stroke:#000000,color:#000000,font-family:"Times New Roman",Times,serif;
    A(["Mulai"]) --> B["Tampilkan menu utama"]
    B --> C[/"Baca pilihan pengguna"/]
    C --> D{"Pilihan?"}
    D -->|"1"| E["Panggil HitungRataRataRSSI"]
    D -->|"2"| F["Panggil AnalisisKondisiJaringan"]
    D -->|"3"| G["Panggil TampilkanInfoProgram"]
    D -->|"4"| H[\"Tampilkan pesan selesai"\]
    D -->|"Lainnya"| I[\"Tampilkan pesan kesalahan"\]
    H --> J(["Selesai"])
    E --> B
    F --> B
    G --> B
    I --> B
```

### Flowchart Menu 1 - Hitung Rata-rata RSSI

```mermaid
flowchart TD
    classDef default fill:#ffffff,stroke:#000000,color:#000000,font-family:"Times New Roman",Times,serif;
    A(["Mulai"]) --> B[/"Baca jumlah sampel n"/]
    B --> C{"n valid 1-20?"}
    C -->|"Tidak"| D[\"Tampilkan error jumlah data"\]
    D --> B
    C -->|"Ya"| E["total = 0, i = 1"]
    E --> F{"i <= n?"}
    F -->|"Ya"| G[/"Baca nilai RSSI"/]
    G --> H{"RSSI valid -100 s.d. 0?"}
    H -->|"Tidak"| I[\"Tampilkan error RSSI"\]
    I --> G
    H -->|"Ya"| J["total = total + RSSI, i = i + 1"]
    J --> F
    F -->|"Tidak"| K["Hitung rata_rata = total / n"]
    K --> L["Tentukan kategori sinyal"]
    L --> M[\"Tampilkan rata_rata dan kategori"\]
    M --> N(["Selesai"])
```

### Flowchart Menu 2 - Analisis Kondisi Jaringan

```mermaid
flowchart TD
    classDef default fill:#ffffff,stroke:#000000,color:#000000,font-family:"Times New Roman",Times,serif;
    A(["Mulai"]) --> B[/"Baca nilai RSSI"/]
    B --> C{"RSSI valid -100 s.d. 0?"}
    C -->|"Tidak"| D[\"Tampilkan error RSSI"\]
    D --> B
    C -->|"Ya"| E[/"Baca nilai packet loss"/]
    E --> F{"packet_loss valid 0-100?"}
    F -->|"Tidak"| G[\"Tampilkan error packet loss"\]
    G --> E
    F -->|"Ya"| H{"RSSI >= -60 AND packet_loss <= 5?"}
    H -->|"Ya"| I["status = Stabil"]
    H -->|"Tidak"| J{"RSSI >= -70 AND packet_loss <= 15?"}
    J -->|"Ya"| K["status = Cukup stabil"]
    J -->|"Tidak"| L["status = Tidak stabil"]
    I --> M[\"Tampilkan RSSI, packet loss, status"\]
    K --> M
    L --> M
    M --> N(["Selesai"])
```

