package com.example.projek_alini

import androidx.annotation.DrawableRes

// Satu langkah pertolongan: teks instruksi + piktogram yang menggambarkan tindakannya
data class Langkah(val teks: String, @DrawableRes val gambar: Int)

data class Kondisi(
    val nama: String,
    val kategori: String,
    val deskripsi: String,
    val peringatan: String,
    val daftarLangkahGambar: List<Langkah>
) {
    val daftarLangkah: List<String> get() = daftarLangkahGambar.map { it.teks }
    val langkah: Int get() = daftarLangkahGambar.size

    // Piktogram pewakil kondisi untuk kartu di Beranda
    @get:DrawableRes
    val ikon: Int get() = KondisiData.ikon[nama] ?: daftarLangkahGambar.first().gambar
}

object KondisiData {
    // Ilustrasi utama tiap kondisi (dipakai di Beranda, Cari, dan Detail)
    val ikon = mapOf(
        "Pingsan" to R.drawable.kondisi_pingsan,
        "Luka / Pendarahan" to R.drawable.kondisi_luka_pendarahan,
        "Luka Bakar" to R.drawable.kondisi_luka_bakar,
        "Tersedak" to R.drawable.kondisi_tersedak,
        "Keseleo" to R.drawable.kondisi_keseleo,
        "Kecelakaan Ringan" to R.drawable.kondisi_kecelakaan_ringan,
        "Mimisan" to R.drawable.kondisi_mimisan,
        "Patah Tulang" to R.drawable.kondisi_patah_tulang,
        "Sengatan Lebah" to R.drawable.kondisi_sengatan_lebah,
        "Tenggelam" to R.drawable.kondisi_tenggelam,
        "Kejang" to R.drawable.kondisi_kejang,
        "Sengatan Panas" to R.drawable.kondisi_sengatan_panas,
        "Gigitan Ular" to R.drawable.kondisi_gigitan_ular,
        "Nyeri Dada" to R.drawable.kondisi_nyeri_dada,
        "Benda Asing di Mata" to R.drawable.kondisi_benda_asing_di_mata
    )

    val list = listOf(
        Kondisi(
            "Pingsan", "Umum",
            "Pingsan terjadi akibat penurunan aliran darah sementara ke otak. Penanganan yang cepat dan tepat membantu mengembalikan kesadaran serta mencegah cedera akibat jatuh.",
            "Hubungi 119 bila korban tidak sadar lebih dari 1 menit, napas tidak normal, atau pingsan disertai nyeri dada.",
            listOf(
                Langkah("Baringkan korban di tempat yang aman dan teduh.", R.drawable.panduan_pingsan_1),
                Langkah("Longgarkan pakaian yang ketat (kerah baju, ikat pinggang).", R.drawable.panduan_pingsan_2),
                Langkah("Tinggikan kaki korban sekitar 20-30 cm di atas posisi jantung.", R.drawable.panduan_pingsan_3),
                Langkah("Beri udara segar. Jika tidak sadar lebih dari 1 menit, hubungi 119.", R.drawable.panduan_pingsan_4)
            )
        ),
        Kondisi(
            "Luka / Pendarahan", "Luka",
            "Luka terbuka dengan pendarahan perlu segera dihentikan untuk mencegah kehilangan darah dan infeksi.",
            "Segera ke IGD bila pendarahan tidak berhenti setelah 10 menit penekanan atau luka sangat dalam.",
            listOf(
                Langkah("Cuci tangan atau pakai sarung tangan sebelum menyentuh luka.", R.drawable.panduan_luka_pendarahan_1),
                Langkah("Tekan luka dengan kain bersih atau kasa selama 10 menit.", R.drawable.panduan_luka_pendarahan_2),
                Langkah("Bila darah merembes, tambahkan kain di atasnya tanpa melepas kain pertama.", R.drawable.panduan_luka_pendarahan_3),
                Langkah("Setelah darah berhenti, bersihkan dengan air mengalir lalu tutup dengan perban.", R.drawable.panduan_luka_pendarahan_4),
                Langkah("Pendarahan tidak berhenti atau luka dalam: segera ke IGD.", R.drawable.panduan_luka_pendarahan_5)
            )
        ),
        Kondisi(
            "Luka Bakar", "Panas",
            "Luka bakar ringan (derajat satu) dapat ditangani mandiri sebelum mendapat bantuan medis. Tindakan cepat meredakan nyeri dan mencegah infeksi.",
            "Segera ke IGD bila luka bakar luas, melepuh besar, mengenai wajah atau sendi, atau akibat listrik atau bahan kimia.",
            listOf(
                Langkah("Siram dengan air mengalir yang sejuk selama 10-15 menit.", R.drawable.panduan_luka_bakar_1),
                Langkah("Jangan memakai es batu, pasta gigi, atau mentega.", R.drawable.panduan_luka_bakar_2),
                Langkah("Oleskan pelembap atau lidah buaya bila ada.", R.drawable.panduan_luka_bakar_3),
                Langkah("Tutup dengan kain bersih atau perban steril.", R.drawable.panduan_luka_bakar_4)
            )
        ),
        Kondisi(
            "Tersedak", "Umum",
            "Tersedak terjadi saat benda asing menyumbat saluran napas. Korban yang tidak dapat bicara atau batuk membutuhkan pertolongan segera.",
            "Hubungi 119 bila korban tidak dapat bernapas, wajah membiru, atau tidak sadar.",
            listOf(
                Langkah("Tanyakan apakah korban bisa batuk atau bicara. Jika bisa, minta ia terus batuk.", R.drawable.panduan_tersedak_1),
                Langkah("Jika tidak bisa, berdiri di belakang korban, lalu beri 5 tepukan keras di punggung di antara tulang belikat.", R.drawable.panduan_tersedak_2),
                Langkah("Bila belum keluar, lakukan 5 hentakan perut (Heimlich) dengan tangan di atas pusar.", R.drawable.panduan_tersedak_3),
                Langkah("Ulangi bergantian dan hubungi 119 bila korban tidak sadar.", R.drawable.panduan_tersedak_4)
            )
        ),
        Kondisi(
            "Keseleo", "Sendi",
            "Keseleo adalah cedera pada ligamen sendi akibat terpuntir atau terkilir. Penanganan awal mengikuti prinsip RICE.",
            "Periksakan ke dokter bila sendi tidak bisa digerakkan, berubah bentuk, atau nyeri hebat.",
            listOf(
                Langkah("Istirahatkan sendi yang cedera dan hentikan aktivitas.", R.drawable.panduan_keseleo_1),
                Langkah("Kompres dingin selama 15-20 menit, ulangi tiap beberapa jam.", R.drawable.panduan_keseleo_2),
                Langkah("Balut dengan perban elastis, jangan terlalu kencang.", R.drawable.panduan_keseleo_3),
                Langkah("Tinggikan bagian yang cedera di atas jantung bila memungkinkan.", R.drawable.panduan_keseleo_4)
            )
        ),
        Kondisi(
            "Kecelakaan Ringan", "Luka",
            "Kecelakaan ringan seperti jatuh atau tabrakan kecil dapat menimbulkan lecet dan memar. Pastikan lokasi aman sebelum menolong.",
            "Hubungi 119 bila korban tidak sadar, muntah berulang, atau mengalami nyeri hebat.",
            listOf(
                Langkah("Pastikan lokasi aman bagi Anda dan korban.", R.drawable.panduan_kecelakaan_ringan_1),
                Langkah("Periksa kesadaran dan napas korban.", R.drawable.panduan_kecelakaan_ringan_2),
                Langkah("Bersihkan lecet dengan air mengalir lalu beri antiseptik.", R.drawable.panduan_kecelakaan_ringan_3),
                Langkah("Kompres dingin pada memar dan tutup lecet dengan plester atau kasa.", R.drawable.panduan_kecelakaan_ringan_4),
                Langkah("Jika korban pusing, muntah, atau nyeri hebat, hubungi 119.", R.drawable.panduan_kecelakaan_ringan_5)
            )
        ),
        Kondisi(
            "Mimisan", "Luka",
            "Mimisan umumnya berasal dari pembuluh darah kecil di bagian depan hidung dan biasanya berhenti dengan penekanan.",
            "Ke IGD bila mimisan tidak berhenti setelah 20 menit atau terjadi setelah benturan keras di kepala.",
            listOf(
                Langkah("Dudukkan korban dan condongkan badan ke depan. Jangan menengadahkan kepala.", R.drawable.panduan_mimisan_1),
                Langkah("Jepit bagian lunak hidung selama 10 menit tanpa dilepas, bernapas lewat mulut.", R.drawable.panduan_mimisan_2),
                Langkah("Kompres dingin pada batang hidung atau pipi.", R.drawable.panduan_mimisan_3),
                Langkah("Bila tidak berhenti setelah 20 menit, bawa ke IGD.", R.drawable.panduan_mimisan_4)
            )
        ),
        Kondisi(
            "Patah Tulang", "Sendi",
            "Patah tulang ditandai nyeri hebat, bengkak, dan bagian tubuh yang sulit digerakkan atau berubah bentuk. Tujuan pertolongan awal adalah mencegah gerakan.",
            "Hubungi 119 bila tulang menonjol keluar, cedera di leher, punggung, atau kepala, atau korban pucat dan lemas.",
            listOf(
                Langkah("Jangan menggerakkan atau meluruskan paksa bagian yang cedera.", R.drawable.panduan_patah_tulang_1),
                Langkah("Bila berdarah, tekan dengan kain bersih di sekitar luka, bukan pada tulang yang menonjol.", R.drawable.panduan_patah_tulang_2),
                Langkah("Pasang bidai (papan atau kayu) yang melewati sendi di atas dan di bawah patahan, lalu ikat longgar.", R.drawable.panduan_patah_tulang_3),
                Langkah("Kompres dingin yang dibungkus kain di sekitar cedera.", R.drawable.panduan_patah_tulang_4),
                Langkah("Hubungi 119 atau bawa korban ke IGD.", R.drawable.panduan_patah_tulang_5)
            )
        ),
        Kondisi(
            "Sengatan Lebah", "Umum",
            "Sengatan lebah biasanya hanya menimbulkan nyeri dan bengkak lokal, namun dapat memicu reaksi alergi berat pada sebagian orang.",
            "Hubungi 119 bila muncul sesak napas, bengkak di wajah, bibir, atau lidah, pusing, atau gatal di seluruh tubuh.",
            listOf(
                Langkah("Pindahkan korban menjauh dari lebah ke tempat yang aman.", R.drawable.panduan_sengatan_lebah_1),
                Langkah("Lepaskan sengat dengan menggores menyamping memakai tepi kartu. Jangan dijepit.", R.drawable.panduan_sengatan_lebah_2),
                Langkah("Cuci area sengatan dengan sabun dan air mengalir.", R.drawable.panduan_sengatan_lebah_3),
                Langkah("Kompres dingin untuk mengurangi bengkak dan nyeri.", R.drawable.panduan_sengatan_lebah_4),
                Langkah("Pantau 30 menit. Bila muncul tanda alergi berat, hubungi 119.", R.drawable.panduan_sengatan_lebah_5)
            )
        ),
        Kondisi(
            "Tenggelam", "Umum",
            "Korban tenggelam kekurangan oksigen sehingga penanganan harus cepat. Keselamatan penolong tetap yang utama.",
            "Semua korban tenggelam perlu diperiksa tenaga medis, walaupun tampak sudah pulih.",
            listOf(
                Langkah("Jangan terjun bila tidak terlatih. Lemparkan pelampung, tali, atau benda terapung.", R.drawable.panduan_tenggelam_1),
                Langkah("Setelah korban di darat, minta bantuan dan hubungi 119.", R.drawable.panduan_tenggelam_2),
                Langkah("Periksa kesadaran dan napas korban.", R.drawable.panduan_tenggelam_3),
                Langkah("Bila tidak bernapas, mulai CPR: tekan tengah dada 100-120 kali per menit hingga bantuan datang.", R.drawable.panduan_tenggelam_4),
                Langkah("Bila bernapas tetapi tidak sadar, miringkan korban dan selimuti agar hangat.", R.drawable.panduan_tenggelam_5)
            )
        ),
        Kondisi(
            "Kejang", "Umum",
            "Kejang adalah gerakan tubuh tidak terkendali akibat gangguan aktivitas listrik otak. Sebagian besar kejang berhenti sendiri dalam beberapa menit.",
            "Hubungi 119 bila kejang lebih dari 5 menit, berulang, korban tidak sadar kembali, sedang hamil, atau terluka.",
            listOf(
                Langkah("Tetap tenang dan catat waktu mulai kejang.", R.drawable.panduan_kejang_1),
                Langkah("Singkirkan benda berbahaya di sekitar korban.", R.drawable.panduan_kejang_2),
                Langkah("Alasi kepala dengan bantal atau kain lembut, longgarkan pakaian di leher.", R.drawable.panduan_kejang_3),
                Langkah("Jangan menahan gerakan dan jangan memasukkan apa pun ke dalam mulut korban.", R.drawable.panduan_kejang_4),
                Langkah("Setelah kejang berhenti, miringkan korban dan temani sampai sadar penuh.", R.drawable.panduan_kejang_5)
            )
        ),
        Kondisi(
            "Sengatan Panas", "Panas",
            "Sengatan panas adalah suhu tubuh yang naik sangat tinggi akibat paparan panas dan merupakan keadaan darurat yang dapat mengancam nyawa.",
            "Sengatan panas adalah keadaan darurat, hubungi 119 segera. Waspada bila korban bingung, pingsan, kejang, atau kulit panas dan kering.",
            listOf(
                Langkah("Pindahkan korban ke tempat teduh dan sejuk.", R.drawable.panduan_sengatan_panas_1),
                Langkah("Longgarkan atau lepas pakaian yang berlebihan.", R.drawable.panduan_sengatan_panas_2),
                Langkah("Dinginkan tubuh dengan kompres dingin di leher, ketiak, dan selangkangan.", R.drawable.panduan_sengatan_panas_3),
                Langkah("Bila korban sadar penuh, beri minum air putih sedikit demi sedikit.", R.drawable.panduan_sengatan_panas_4)
            )
        ),
        Kondisi(
            "Gigitan Ular", "Luka",
            "Gigitan ular dapat memasukkan bisa ke dalam tubuh. Tujuan pertolongan awal adalah memperlambat penyebaran bisa dan segera mendapat perawatan medis.",
            "Segera ke IGD walaupun gigitan tampak kecil. Jangan menunggu gejala muncul.",
            listOf(
                Langkah("Jauhkan korban dari ular, tenangkan, dan minta ia tidak banyak bergerak.", R.drawable.panduan_gigitan_ular_1),
                Langkah("Lepas cincin, jam, atau pakaian ketat di dekat gigitan sebelum bengkak.", R.drawable.panduan_gigitan_ular_2),
                Langkah("Imobilisasi anggota tubuh yang tergigit dengan bidai dan posisikan tidak lebih tinggi dari jantung.", R.drawable.panduan_gigitan_ular_3),
                Langkah("Jangan menyayat luka, menghisap bisa, atau mengikat terlalu kencang.", R.drawable.panduan_gigitan_ular_4),
                Langkah("Segera bawa ke rumah sakit atau hubungi 119.", R.drawable.panduan_gigitan_ular_5)
            )
        ),
        Kondisi(
            "Nyeri Dada", "Umum",
            "Nyeri dada seperti tertekan atau terasa berat dapat menjadi tanda serangan jantung dan harus ditangani sebagai keadaan darurat.",
            "Hubungi 119 segera. Jangan biarkan korban berjalan atau mengemudi sendiri ke rumah sakit.",
            listOf(
                Langkah("Dudukkan korban dalam posisi bersandar yang nyaman dan tenangkan.", R.drawable.panduan_nyeri_dada_1),
                Langkah("Longgarkan pakaian yang ketat.", R.drawable.panduan_nyeri_dada_2),
                Langkah("Bila tidak alergi, korban dapat mengunyah 1 tablet aspirin sesuai arahan petugas 119.", R.drawable.panduan_nyeri_dada_3),
                Langkah("Bila korban tidak sadar dan tidak bernapas, mulai CPR dengan menekan tengah dada.", R.drawable.panduan_nyeri_dada_4)
            )
        ),
        Kondisi(
            "Benda Asing di Mata", "Luka",
            "Debu, pasir, atau serpihan di mata menimbulkan perih dan air mata berlebih. Sebagian besar dapat keluar dengan dibilas.",
            "Ke IGD bila benda menancap, nyeri hebat, penglihatan terganggu, atau benda tidak hilang setelah dibilas.",
            listOf(
                Langkah("Jangan menggosok mata.", R.drawable.panduan_benda_asing_di_mata_1),
                Langkah("Bilas mata dengan air bersih mengalir selama 10-15 menit.", R.drawable.panduan_benda_asing_di_mata_2),
                Langkah("Bila benda menancap, jangan dicabut. Tutup mata dengan longgar tanpa menekan.", R.drawable.panduan_benda_asing_di_mata_3),
                Langkah("Bila tidak hilang atau mata tetap nyeri, bawa ke IGD.", R.drawable.panduan_benda_asing_di_mata_4)
            )
        )
    )

    fun cari(nama: String): Kondisi? = list.firstOrNull { it.nama.equals(nama, ignoreCase = true) }
}
