# StepCounter App

Aplikasi sederhana untuk menghitung langkah, jarak tempuh, dan waktu aktivitas pengguna berdasarkan data dari kelas `Activity`.

## 📌 Deskripsi
Program ini menampilkan progres aktivitas berdasarkan jumlah langkah yang dicapai dibandingkan dengan target langkah harian (default: 10.000 langkah).

## ⚙️ Fitur
- Menambahkan data langkah dari aktivitas tertentu.
- Menghitung jarak tempuh dalam kilometer.
- Menampilkan persentase progres terhadap target langkah.
- Reset data langkah dan waktu.
- Output sederhana di konsol.

## 🧮 Rumus Perhitungan
1. Rumus Menghitung Jarak (Distance)

Keterangan:
- **Jumlah Langkah** = total langkah yang dicapai pengguna.
- **Panjang Langkah** = rata-rata panjang satu langkah manusia (0.8 meter).
- **Dibagi 1000** = konversi dari meter ke kilometer.

🔹 **Contoh:**  
Jika pengguna berjalan **3.000 langkah**, maka:
Jarak = (3000 × 0.8) / 1000 = 2.4 km
Artinya, pengguna telah menempuh jarak **2.4 kilometer**.

2. Rumus Menghitung Progres Terhadap Target

Keterangan:
- **Jumlah Langkah** = total langkah yang telah dicapai.
- **Target Langkah** = target langkah harian (default = 10.000).

🔹 **Contoh:**  
Jika pengguna berjalan **3.000 langkah**, maka:
Progres = (3000 / 10000) × 100 = 30%
Artinya, pengguna telah mencapai **30%** dari target hariannya.
