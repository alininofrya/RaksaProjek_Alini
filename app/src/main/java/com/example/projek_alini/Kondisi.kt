package com.example.projek_alini

data class Kondisi(
    val nama: String,
    val kategori: String,
    val deskripsi: String,
    val peringatan: String,
    val daftarLangkah: List<String>
) {
    val langkah: Int get() = daftarLangkah.size
}

object KondisiData {
    val list = listOf(
        Kondisi(
            "Pingsan", "Umum",
            "Pingsan terjadi akibat penurunan aliran darah sementara ke otak. Penanganan yang cepat dan tepat membantu mengembalikan kesadaran serta mencegah cedera akibat jatuh.",
            "Hubungi 119 bila korban tidak sadar lebih dari 1 menit, napas tidak normal, atau pingsan disertai nyeri dada.",
            listOf(
                "Baringkan korban di tempat yang aman dan teduh.",
                "Longgarkan pakaian yang ketat (kerah baju, ikat pinggang).",
                "Tinggikan kaki korban sekitar 20-30 cm di atas posisi jantung.",
                "Beri udara segar. Jika tidak sadar lebih dari 1 menit, hubungi 119."
            )
        ),
        Kondisi(
            "Luka / Pendarahan", "Luka",
            "Luka terbuka dengan pendarahan perlu segera dihentikan untuk mencegah kehilangan darah dan infeksi.",
            "Segera ke IGD bila pendarahan tidak berhenti setelah 10 menit penekanan atau luka sangat dalam.",
            listOf(
                "Cuci tangan atau pakai sarung tangan sebelum menyentuh luka.",
                "Tekan luka dengan kain bersih atau kasa selama 10 menit.",
                "Bila darah merembes, tambahkan kain di atasnya tanpa melepas kain pertama.",
                "Setelah darah berhenti, bersihkan dengan air mengalir lalu tutup dengan perban.",
                "Pendarahan tidak berhenti atau luka dalam: segera ke IGD."
            )
        ),
        Kondisi(
            "Luka Bakar", "Panas",
            "Luka bakar ringan (derajat satu) dapat ditangani mandiri sebelum mendapat bantuan medis. Tindakan cepat meredakan nyeri dan mencegah infeksi.",
            "Segera ke IGD bila luka bakar luas, melepuh besar, mengenai wajah atau sendi, atau akibat listrik atau bahan kimia.",
            listOf(
                "Siram dengan air mengalir yang sejuk selama 10-15 menit.",
                "Jangan memakai es batu, pasta gigi, atau mentega.",
                "Oleskan pelembap atau lidah buaya bila ada.",
                "Tutup dengan kain bersih atau perban steril."
            )
        ),
        Kondisi(
            "Tersedak", "Umum",
            "Tersedak terjadi saat benda asing menyumbat saluran napas. Korban yang tidak dapat bicara atau batuk membutuhkan pertolongan segera.",
            "Hubungi 119 bila korban tidak dapat bernapas, wajah membiru, atau tidak sadar.",
            listOf(
                "Tanyakan apakah korban bisa batuk atau bicara. Jika bisa, minta ia terus batuk.",
                "Jika tidak bisa, berdiri di belakang korban, lalu beri 5 tepukan keras di punggung di antara tulang belikat.",
                "Bila belum keluar, lakukan 5 hentakan perut (Heimlich) dengan tangan di atas pusar.",
                "Ulangi bergantian dan hubungi 119 bila korban tidak sadar."
            )
        ),
        Kondisi(
            "Keseleo", "Sendi",
            "Keseleo adalah cedera pada ligamen sendi akibat terpuntir atau terkilir. Penanganan awal mengikuti prinsip RICE.",
            "Periksakan ke dokter bila sendi tidak bisa digerakkan, berubah bentuk, atau nyeri hebat.",
            listOf(
                "Istirahatkan sendi yang cedera dan hentikan aktivitas.",
                "Kompres dingin selama 15-20 menit, ulangi tiap beberapa jam.",
                "Balut dengan perban elastis, jangan terlalu kencang.",
                "Tinggikan bagian yang cedera di atas jantung bila memungkinkan."
            )
        ),
        Kondisi(
            "Kecelakaan Ringan", "Luka",
            "Kecelakaan ringan seperti jatuh atau tabrakan kecil dapat menimbulkan lecet dan memar. Pastikan lokasi aman sebelum menolong.",
            "Hubungi 119 bila korban tidak sadar, muntah berulang, atau mengalami nyeri hebat.",
            listOf(
                "Pastikan lokasi aman bagi Anda dan korban.",
                "Periksa kesadaran dan napas korban.",
                "Bersihkan lecet dengan air mengalir lalu beri antiseptik.",
                "Kompres dingin pada memar dan tutup lecet dengan plester atau kasa.",
                "Jika korban pusing, muntah, atau nyeri hebat, hubungi 119."
            )
        )
    )

    fun cari(nama: String): Kondisi? = list.firstOrNull { it.nama.equals(nama, ignoreCase = true) }
}
