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
    val ikon = mapOf(
        "Pingsan" to R.drawable.pg_baringkan,
        "Luka / Pendarahan" to R.drawable.pg_tekan_luka,
        "Luka Bakar" to R.drawable.pg_air_mengalir,
        "Tersedak" to R.drawable.pg_heimlich,
        "Keseleo" to R.drawable.pg_istirahat,
        "Kecelakaan Ringan" to R.drawable.pg_cek_sadar,
        "Mimisan" to R.drawable.pg_jepit_hidung,
        "Patah Tulang" to R.drawable.pg_bidai,
        "Sengatan Lebah" to R.drawable.pg_sengat,
        "Tenggelam" to R.drawable.pg_pelampung,
        "Kejang" to R.drawable.pg_alas_kepala,
        "Sengatan Panas" to R.drawable.pg_teduh,
        "Gigitan Ular" to R.drawable.pg_ular,
        "Nyeri Dada" to R.drawable.pg_duduk,
        "Benda Asing di Mata" to R.drawable.pg_bilas_mata
    )

    val list = listOf(
        Kondisi(
            "Pingsan", "Umum",
            "Pingsan terjadi akibat penurunan aliran darah sementara ke otak. Penanganan yang cepat dan tepat membantu mengembalikan kesadaran serta mencegah cedera akibat jatuh.",
            "Hubungi 119 bila korban tidak sadar lebih dari 1 menit, napas tidak normal, atau pingsan disertai nyeri dada.",
            listOf(
                Langkah("Baringkan korban di tempat yang aman dan teduh.", R.drawable.pg_baringkan),
                Langkah("Longgarkan pakaian yang ketat (kerah baju, ikat pinggang).", R.drawable.pg_longgarkan),
                Langkah("Tinggikan kaki korban sekitar 20-30 cm di atas posisi jantung.", R.drawable.pg_kaki_tinggi),
                Langkah("Beri udara segar. Jika tidak sadar lebih dari 1 menit, hubungi 119.", R.drawable.pg_telepon)
            )
        ),
        Kondisi(
            "Luka / Pendarahan", "Luka",
            "Luka terbuka dengan pendarahan perlu segera dihentikan untuk mencegah kehilangan darah dan infeksi.",
            "Segera ke IGD bila pendarahan tidak berhenti setelah 10 menit penekanan atau luka sangat dalam.",
            listOf(
                Langkah("Cuci tangan atau pakai sarung tangan sebelum menyentuh luka.", R.drawable.pg_sarung_tangan),
                Langkah("Tekan luka dengan kain bersih atau kasa selama 10 menit.", R.drawable.pg_tekan_luka),
                Langkah("Bila darah merembes, tambahkan kain di atasnya tanpa melepas kain pertama.", R.drawable.pg_tekan_luka),
                Langkah("Setelah darah berhenti, bersihkan dengan air mengalir lalu tutup dengan perban.", R.drawable.pg_perban),
                Langkah("Pendarahan tidak berhenti atau luka dalam: segera ke IGD.", R.drawable.pg_rumah_sakit)
            )
        ),
        Kondisi(
            "Luka Bakar", "Panas",
            "Luka bakar ringan (derajat satu) dapat ditangani mandiri sebelum mendapat bantuan medis. Tindakan cepat meredakan nyeri dan mencegah infeksi.",
            "Segera ke IGD bila luka bakar luas, melepuh besar, mengenai wajah atau sendi, atau akibat listrik atau bahan kimia.",
            listOf(
                Langkah("Siram dengan air mengalir yang sejuk selama 10-15 menit.", R.drawable.pg_air_mengalir),
                Langkah("Jangan memakai es batu, pasta gigi, atau mentega.", R.drawable.pg_larang),
                Langkah("Oleskan pelembap atau lidah buaya bila ada.", R.drawable.pf_antiseptik),
                Langkah("Tutup dengan kain bersih atau perban steril.", R.drawable.pg_perban)
            )
        ),
        Kondisi(
            "Tersedak", "Umum",
            "Tersedak terjadi saat benda asing menyumbat saluran napas. Korban yang tidak dapat bicara atau batuk membutuhkan pertolongan segera.",
            "Hubungi 119 bila korban tidak dapat bernapas, wajah membiru, atau tidak sadar.",
            listOf(
                Langkah("Tanyakan apakah korban bisa batuk atau bicara. Jika bisa, minta ia terus batuk.", R.drawable.pg_cek_napas),
                Langkah("Jika tidak bisa, berdiri di belakang korban, lalu beri 5 tepukan keras di punggung di antara tulang belikat.", R.drawable.pg_tepuk_punggung),
                Langkah("Bila belum keluar, lakukan 5 hentakan perut (Heimlich) dengan tangan di atas pusar.", R.drawable.pg_heimlich),
                Langkah("Ulangi bergantian dan hubungi 119 bila korban tidak sadar.", R.drawable.pg_telepon)
            )
        ),
        Kondisi(
            "Keseleo", "Sendi",
            "Keseleo adalah cedera pada ligamen sendi akibat terpuntir atau terkilir. Penanganan awal mengikuti prinsip RICE.",
            "Periksakan ke dokter bila sendi tidak bisa digerakkan, berubah bentuk, atau nyeri hebat.",
            listOf(
                Langkah("Istirahatkan sendi yang cedera dan hentikan aktivitas.", R.drawable.pg_istirahat),
                Langkah("Kompres dingin selama 15-20 menit, ulangi tiap beberapa jam.", R.drawable.pg_kompres_es),
                Langkah("Balut dengan perban elastis, jangan terlalu kencang.", R.drawable.pg_perban),
                Langkah("Tinggikan bagian yang cedera di atas jantung bila memungkinkan.", R.drawable.pg_tinggikan)
            )
        ),
        Kondisi(
            "Kecelakaan Ringan", "Luka",
            "Kecelakaan ringan seperti jatuh atau tabrakan kecil dapat menimbulkan lecet dan memar. Pastikan lokasi aman sebelum menolong.",
            "Hubungi 119 bila korban tidak sadar, muntah berulang, atau mengalami nyeri hebat.",
            listOf(
                Langkah("Pastikan lokasi aman bagi Anda dan korban.", R.drawable.pg_aman),
                Langkah("Periksa kesadaran dan napas korban.", R.drawable.pg_cek_sadar),
                Langkah("Bersihkan lecet dengan air mengalir lalu beri antiseptik.", R.drawable.pg_air_mengalir),
                Langkah("Kompres dingin pada memar dan tutup lecet dengan plester atau kasa.", R.drawable.pg_kompres_es),
                Langkah("Jika korban pusing, muntah, atau nyeri hebat, hubungi 119.", R.drawable.pg_telepon)
            )
        ),
        Kondisi(
            "Mimisan", "Luka",
            "Mimisan umumnya berasal dari pembuluh darah kecil di bagian depan hidung dan biasanya berhenti dengan penekanan.",
            "Ke IGD bila mimisan tidak berhenti setelah 20 menit atau terjadi setelah benturan keras di kepala.",
            listOf(
                Langkah("Dudukkan korban dan condongkan badan ke depan. Jangan menengadahkan kepala.", R.drawable.pg_duduk),
                Langkah("Jepit bagian lunak hidung selama 10 menit tanpa dilepas, bernapas lewat mulut.", R.drawable.pg_jepit_hidung),
                Langkah("Kompres dingin pada batang hidung atau pipi.", R.drawable.pg_kompres_es),
                Langkah("Bila tidak berhenti setelah 20 menit, bawa ke IGD.", R.drawable.pg_rumah_sakit)
            )
        ),
        Kondisi(
            "Patah Tulang", "Sendi",
            "Patah tulang ditandai nyeri hebat, bengkak, dan bagian tubuh yang sulit digerakkan atau berubah bentuk. Tujuan pertolongan awal adalah mencegah gerakan.",
            "Hubungi 119 bila tulang menonjol keluar, cedera di leher, punggung, atau kepala, atau korban pucat dan lemas.",
            listOf(
                Langkah("Jangan menggerakkan atau meluruskan paksa bagian yang cedera.", R.drawable.pg_larang),
                Langkah("Bila berdarah, tekan dengan kain bersih di sekitar luka, bukan pada tulang yang menonjol.", R.drawable.pg_tekan_luka),
                Langkah("Pasang bidai (papan atau kayu) yang melewati sendi di atas dan di bawah patahan, lalu ikat longgar.", R.drawable.pg_bidai),
                Langkah("Kompres dingin yang dibungkus kain di sekitar cedera.", R.drawable.pg_kompres_es),
                Langkah("Hubungi 119 atau bawa korban ke IGD.", R.drawable.pg_telepon)
            )
        ),
        Kondisi(
            "Sengatan Lebah", "Umum",
            "Sengatan lebah biasanya hanya menimbulkan nyeri dan bengkak lokal, namun dapat memicu reaksi alergi berat pada sebagian orang.",
            "Hubungi 119 bila muncul sesak napas, bengkak di wajah, bibir, atau lidah, pusing, atau gatal di seluruh tubuh.",
            listOf(
                Langkah("Pindahkan korban menjauh dari lebah ke tempat yang aman.", R.drawable.pg_aman),
                Langkah("Lepaskan sengat dengan menggores menyamping memakai tepi kartu. Jangan dijepit.", R.drawable.pg_sengat),
                Langkah("Cuci area sengatan dengan sabun dan air mengalir.", R.drawable.pg_air_mengalir),
                Langkah("Kompres dingin untuk mengurangi bengkak dan nyeri.", R.drawable.pg_kompres_es),
                Langkah("Pantau 30 menit. Bila muncul tanda alergi berat, hubungi 119.", R.drawable.pg_telepon)
            )
        ),
        Kondisi(
            "Tenggelam", "Umum",
            "Korban tenggelam kekurangan oksigen sehingga penanganan harus cepat. Keselamatan penolong tetap yang utama.",
            "Semua korban tenggelam perlu diperiksa tenaga medis, walaupun tampak sudah pulih.",
            listOf(
                Langkah("Jangan terjun bila tidak terlatih. Lemparkan pelampung, tali, atau benda terapung.", R.drawable.pg_pelampung),
                Langkah("Setelah korban di darat, minta bantuan dan hubungi 119.", R.drawable.pg_telepon),
                Langkah("Periksa kesadaran dan napas korban.", R.drawable.pg_cek_napas),
                Langkah("Bila tidak bernapas, mulai CPR: tekan tengah dada 100-120 kali per menit hingga bantuan datang.", R.drawable.pg_cpr),
                Langkah("Bila bernapas tetapi tidak sadar, miringkan korban dan selimuti agar hangat.", R.drawable.pg_miring)
            )
        ),
        Kondisi(
            "Kejang", "Umum",
            "Kejang adalah gerakan tubuh tidak terkendali akibat gangguan aktivitas listrik otak. Sebagian besar kejang berhenti sendiri dalam beberapa menit.",
            "Hubungi 119 bila kejang lebih dari 5 menit, berulang, korban tidak sadar kembali, sedang hamil, atau terluka.",
            listOf(
                Langkah("Tetap tenang dan catat waktu mulai kejang.", R.drawable.pg_waktu),
                Langkah("Singkirkan benda berbahaya di sekitar korban.", R.drawable.pg_singkirkan),
                Langkah("Alasi kepala dengan bantal atau kain lembut, longgarkan pakaian di leher.", R.drawable.pg_alas_kepala),
                Langkah("Jangan menahan gerakan dan jangan memasukkan apa pun ke dalam mulut korban.", R.drawable.pg_larang),
                Langkah("Setelah kejang berhenti, miringkan korban dan temani sampai sadar penuh.", R.drawable.pg_miring)
            )
        ),
        Kondisi(
            "Sengatan Panas", "Panas",
            "Sengatan panas adalah suhu tubuh yang naik sangat tinggi akibat paparan panas dan merupakan keadaan darurat yang dapat mengancam nyawa.",
            "Hubungi 119 segera bila korban bingung, pingsan, kejang, atau kulit panas dan kering.",
            listOf(
                Langkah("Hubungi 119 segera.", R.drawable.pg_telepon),
                Langkah("Pindahkan korban ke tempat teduh dan sejuk.", R.drawable.pg_teduh),
                Langkah("Longgarkan atau lepas pakaian yang berlebihan.", R.drawable.pg_longgarkan),
                Langkah("Dinginkan tubuh dengan kompres dingin di leher, ketiak, dan selangkangan.", R.drawable.pg_kompres_es),
                Langkah("Bila korban sadar penuh, beri minum air putih sedikit demi sedikit.", R.drawable.pg_minum)
            )
        ),
        Kondisi(
            "Gigitan Ular", "Luka",
            "Gigitan ular dapat memasukkan bisa ke dalam tubuh. Tujuan pertolongan awal adalah memperlambat penyebaran bisa dan segera mendapat perawatan medis.",
            "Segera ke IGD walaupun gigitan tampak kecil. Jangan menunggu gejala muncul.",
            listOf(
                Langkah("Jauhkan korban dari ular, tenangkan, dan minta ia tidak banyak bergerak.", R.drawable.pg_istirahat),
                Langkah("Lepas cincin, jam, atau pakaian ketat di dekat gigitan sebelum bengkak.", R.drawable.pg_cincin),
                Langkah("Imobilisasi anggota tubuh yang tergigit dengan bidai dan posisikan tidak lebih tinggi dari jantung.", R.drawable.pg_bidai),
                Langkah("Jangan menyayat luka, menghisap bisa, atau mengikat terlalu kencang.", R.drawable.pg_larang),
                Langkah("Segera bawa ke rumah sakit atau hubungi 119.", R.drawable.pg_rumah_sakit)
            )
        ),
        Kondisi(
            "Nyeri Dada", "Umum",
            "Nyeri dada seperti tertekan atau terasa berat dapat menjadi tanda serangan jantung dan harus ditangani sebagai keadaan darurat.",
            "Jangan biarkan korban berjalan atau mengemudi sendiri ke rumah sakit.",
            listOf(
                Langkah("Hubungi 119 segera.", R.drawable.pg_telepon),
                Langkah("Dudukkan korban dalam posisi bersandar yang nyaman dan tenangkan.", R.drawable.pg_duduk),
                Langkah("Longgarkan pakaian yang ketat.", R.drawable.pg_longgarkan),
                Langkah("Bila tidak alergi, korban dapat mengunyah 1 tablet aspirin sesuai arahan petugas 119.", R.drawable.pg_pil),
                Langkah("Bila korban tidak sadar dan tidak bernapas, mulai CPR dengan menekan tengah dada.", R.drawable.pg_cpr)
            )
        ),
        Kondisi(
            "Benda Asing di Mata", "Luka",
            "Debu, pasir, atau serpihan di mata menimbulkan perih dan air mata berlebih. Sebagian besar dapat keluar dengan dibilas.",
            "Ke IGD bila benda menancap, nyeri hebat, penglihatan terganggu, atau benda tidak hilang setelah dibilas.",
            listOf(
                Langkah("Jangan menggosok mata.", R.drawable.pg_larang),
                Langkah("Bilas mata dengan air bersih mengalir selama 10-15 menit.", R.drawable.pg_bilas_mata),
                Langkah("Bila benda menancap, jangan dicabut. Tutup mata dengan longgar tanpa menekan.", R.drawable.pg_perban),
                Langkah("Bila tidak hilang atau mata tetap nyeri, bawa ke IGD.", R.drawable.pg_rumah_sakit)
            )
        )
    )

    fun cari(nama: String): Kondisi? = list.firstOrNull { it.nama.equals(nama, ignoreCase = true) }
}
