package com.amoreproject.nihongozero.data.seed

import com.amoreproject.nihongozero.model.GrammarExample
import com.amoreproject.nihongozero.model.GrammarItem

object GrammarSeedN5 {
    val items: List<GrammarItem> = listOf(
        GrammarItem(
            id = "g1",
            level = "N5",
            pattern = "〜は〜です",
            title = "Kalimat Positif Dasar",
            formula = "Kata Benda A + は + Kata Benda B / Kata Sifat + です",
            meaning = "Menyatakan identitas atau keadaan secara sopan (\"A adalah B\"). Partikel は dibaca \"wa\".",
            examples = listOf(
                GrammarExample("私はインドネシア人です。", "Watashi wa Indoneshia-jin desu.", "Saya adalah orang Indonesia."),
                GrammarExample("今日はいい天気ですね。", "Kyou wa ii tenki desu ne.", "Hari ini cuacanya cerah ya.")
            )
        ),
        GrammarItem(
            id = "g2",
            level = "N5",
            pattern = "〜たいです",
            title = "Menyatakan Keinginan",
            formula = "Kata Kerja (bentuk ます dihilangkan) + たいです",
            meaning = "Menyatakan keinginan pembicara untuk melakukan sesuatu (\"Ingin melakukan...\").",
            examples = listOf(
                GrammarExample("来年、日本へ行きたいです。", "Rainen, Nihon e ikitai desu.", "Tahun depan saya ingin pergi ke Jepang."),
                GrammarExample("冷たいお茶が飲みたいです。", "Tsumetai ocha ga nomitai desu.", "Saya ingin minum teh dingin.")
            )
        ),
        GrammarItem(
            id = "g3",
            level = "N5",
            pattern = "〜ています",
            title = "Sedang Berlangsung / Kebiasaan",
            formula = "Kata Kerja (bentuk て) + います",
            meaning = "Menunjukkan aktivitas yang sedang berlangsung saat ini atau keadaan yang berlanjut.",
            examples = listOf(
                GrammarExample("今、日本語を勉強しています。", "Ima, Nihongo o benkyou shite imasu.", "Sekarang saya sedang belajar bahasa Jepang."),
                GrammarExample("東京に住んでいます。", "Toukyou ni sunde imasu.", "Saya tinggal di Tokyo.")
            )
        ),
        GrammarItem(
            id = "g4",
            level = "N5",
            pattern = "〜てもいいですか",
            title = "Meminta Izin",
            formula = "Kata Kerja (bentuk て) + もいいですか",
            meaning = "Digunakan untuk meminta izin secara sopan (\"Bolehkah saya...?\").",
            examples = listOf(
                GrammarExample("ここで写真を撮ってもいいですか。", "Koko de shashin o totte mo ii desu ka.", "Bolehkah saya mengambil foto di sini?"),
                GrammarExample("このペンを使ってもいいですか。", "Kono pen o tsukatte mo ii desu ka.", "Bolehkah saya memakai pulpen ini?")
            )
        ),
        GrammarItem(
            id = "g5",
            level = "N5",
            pattern = "〜てはいけません",
            title = "Larangan Keras",
            formula = "Kata Kerja (bentuk て) + はいけません",
            meaning = "Menyatakan larangan atau aturan (\"Tidak boleh melakukan...\").",
            examples = listOf(
                GrammarExample("美術館の中で話してはいけません。", "Bijutsukan no naka de hanashite wa ikemasen.", "Tidak boleh berbicara di dalam museum seni.")
            )
        ),
        GrammarItem(
            id = "g6",
            level = "N5",
            pattern = "〜ないでください",
            title = "Permintaan Jangan Melakukan",
            formula = "Kata Kerja (bentuk ない) + でください",
            meaning = "Meminta seseorang secara halus untuk tidak melakukan sesuatu (\"Tolong jangan...\").",
            examples = listOf(
                GrammarExample("ここに車を止めないでください。", "Koko ni kuruma o tomenaide kudasai.", "Tolong jangan memarkir mobil di sini.")
            )
        ),
        GrammarItem(
            id = "g7",
            level = "N5",
            pattern = "〜たことがあります",
            title = "Pengalaman Masa Lampau",
            formula = "Kata Kerja (bentuk た) + ことがあります",
            meaning = "Menyatakan pernah memiliki pengalaman melakukan sesuatu (\"Pernah...\").",
            examples = listOf(
                GrammarExample("富士山に登ったことがあります。", "Fujisan ni nobotta koto ga arimasu.", "Saya pernah mendaki Gunung Fuji.")
            )
        ),
        GrammarItem(
            id = "g8",
            level = "N5",
            pattern = "〜たり〜たりします",
            title = "Menyebutkan Beberapa Aktivitas",
            formula = "KK1 (bentuk た) + り + KK2 (bentuk た) + りします",
            meaning = "Menyebutkan contoh beberapa kegiatan secara tidak berurutan (\"Melakukan A, B, dan lain-lain\").",
            examples = listOf(
                GrammarExample("休みの日は本を読んだり、音楽を聞いたりします。", "Yasumi no hi wa hon o yondari, ongaku o kiitari shimasu.", "Pada hari libur saya membaca buku, mendengarkan musik, dll.")
            )
        ),
        GrammarItem(
            id = "g9",
            level = "N5",
            pattern = "〜と思います",
            title = "Menyatakan Pendapat",
            formula = "Bentuk Biasa (Futsuukei) + と思います",
            meaning = "Menyampaikan opini, dugaan, atau pemikiran pembicara (\"Saya pikir / menurut saya...\").",
            examples = listOf(
                GrammarExample("明日は雨が降ると思います。", "Ashita wa ame ga furu to omoimasu.", "Saya pikir besok akan turun hujan.")
            )
        ),
        GrammarItem(
            id = "g10",
            level = "N5",
            pattern = "〜なければなりません",
            title = "Kewajiban / Keharusan",
            formula = "Kata Kerja (bentuk ない → hilangkan い) + ければなりません",
            meaning = "Menyatakan sesuatu yang wajib atau harus dilakukan (\"Harus...\").",
            examples = listOf(
                GrammarExample("毎日薬を飲まなければなりません。", "Mainichi kusuri o nomanakereba narimasen.", "Setiap hari harus minum obat.")
            )
        ),
        GrammarItem(
            id = "g11",
            level = "N5",
            pattern = "〜から / 〜ので",
            title = "Menyatakan Alasan / Sebab",
            formula = "Kalimat Sebab + から / ので + Kalimat Akibat",
            meaning = "Menghubungkan sebab dan akibat (\"Karena...\"). ので terdengar lebih lembut dan objektif.",
            examples = listOf(
                GrammarExample("風邪を引いたので、会社を休みます。", "Kaze o hiita node, kaisha o yasumimasu.", "Karena masuk angin, saya libur kerja.")
            )
        ),
        GrammarItem(
            id = "gx001",
            level = "N5",
            pattern = "〜も",
            title = "Juga",
            formula = "Kata Benda + も",
            meaning = "Menandai bahwa sesuatu juga berlaku: juga.",
            examples = listOf(
                GrammarExample("私も学生です。", "Watashi mo gakusei desu.", "Saya juga pelajar.")
            )
        ),
        GrammarItem(
            id = "gx002",
            level = "N5",
            pattern = "〜の",
            title = "Kepemilikan / Penjelas",
            formula = "Kata Benda A + の + Kata Benda B",
            meaning = "Menghubungkan dua kata benda untuk kepemilikan atau keterangan.",
            examples = listOf(
                GrammarExample("これは私の本です。", "Kore wa watashi no hon desu.", "Ini buku saya.")
            )
        ),
        GrammarItem(
            id = "gx003",
            level = "N5",
            pattern = "〜か",
            title = "Pertanyaan",
            formula = "Kalimat + か",
            meaning = "Partikel di akhir kalimat untuk membentuk pertanyaan sopan.",
            examples = listOf(
                GrammarExample("田中さんは先生ですか。", "Tanaka-san wa sensei desu ka.", "Apakah Tanaka seorang guru?")
            )
        ),
        GrammarItem(
            id = "gx004",
            level = "N5",
            pattern = "〜ね",
            title = "Meminta Persetujuan",
            formula = "Kalimat + ね",
            meaning = "Meminta persetujuan atau menunjukkan kedekatan: ya/kan.",
            examples = listOf(
                GrammarExample("今日は暑いですね。", "Kyou wa atsui desu ne.", "Hari ini panas ya.")
            )
        ),
        GrammarItem(
            id = "gx005",
            level = "N5",
            pattern = "〜よ",
            title = "Penegasan Informasi",
            formula = "Kalimat + よ",
            meaning = "Menekankan informasi yang ingin disampaikan kepada lawan bicara.",
            examples = listOf(
                GrammarExample("この店は安いですよ。", "Kono mise wa yasui desu yo.", "Toko ini murah, lho.")
            )
        ),
        GrammarItem(
            id = "gx006",
            level = "N5",
            pattern = "〜が",
            title = "Subjek / Penekanan",
            formula = "Kata Benda + が",
            meaning = "Menandai subjek, terutama informasi baru atau yang ditekankan.",
            examples = listOf(
                GrammarExample("猫がいます。", "Neko ga imasu.", "Ada kucing.")
            )
        ),
        GrammarItem(
            id = "gx007",
            level = "N5",
            pattern = "〜を",
            title = "Penanda Objek",
            formula = "Kata Benda + を + Kata Kerja",
            meaning = "Menandai objek langsung dari suatu tindakan.",
            examples = listOf(
                GrammarExample("水を飲みます。", "Mizu o nomimasu.", "Saya minum air.")
            )
        ),
        GrammarItem(
            id = "gx008",
            level = "N5",
            pattern = "〜に",
            title = "Waktu / Tujuan / Keberadaan",
            formula = "Waktu/Tempat + に",
            meaning = "Menandai waktu tertentu, tujuan, atau lokasi keberadaan.",
            examples = listOf(
                GrammarExample("七時に起きます。", "Shichi-ji ni okimasu.", "Saya bangun pukul tujuh.")
            )
        ),
        GrammarItem(
            id = "gx009",
            level = "N5",
            pattern = "〜へ",
            title = "Arah / Tujuan",
            formula = "Tempat + へ + Kata Kerja gerak",
            meaning = "Menunjukkan arah atau tujuan pergerakan; dibaca e.",
            examples = listOf(
                GrammarExample("日本へ行きます。", "Nihon e ikimasu.", "Saya pergi ke Jepang.")
            )
        ),
        GrammarItem(
            id = "gx010",
            level = "N5",
            pattern = "〜で",
            title = "Tempat Aktivitas / Alat",
            formula = "Tempat/Alat + で + Kata Kerja",
            meaning = "Menunjukkan tempat berlangsungnya aktivitas atau alat yang digunakan.",
            examples = listOf(
                GrammarExample("図書館で勉強します。", "Toshokan de benkyou shimasu.", "Saya belajar di perpustakaan.")
            )
        ),
        GrammarItem(
            id = "gx011",
            level = "N5",
            pattern = "〜と",
            title = "Dengan / Dan / Kutipan",
            formula = "Kata Benda + と",
            meaning = "Menghubungkan kata benda, menyatakan bersama, atau mengutip ucapan sederhana.",
            examples = listOf(
                GrammarExample("友達と映画を見ます。", "Tomodachi to eiga o mimasu.", "Saya menonton film bersama teman.")
            )
        ),
        GrammarItem(
            id = "gx012",
            level = "N5",
            pattern = "〜や〜など",
            title = "Daftar Tidak Lengkap",
            formula = "Kata Benda + や + Kata Benda + など",
            meaning = "Menyebutkan beberapa contoh tanpa menyatakan daftar lengkap.",
            examples = listOf(
                GrammarExample("机の上に本やノートなどがあります。", "Tsukue no ue ni hon ya nooto nado ga arimasu.", "Di atas meja ada buku, buku catatan, dan lain-lain.")
            )
        ),
        GrammarItem(
            id = "gx013",
            level = "N5",
            pattern = "〜から〜まで",
            title = "Dari ... sampai ...",
            formula = "Waktu/Tempat + から + Waktu/Tempat + まで",
            meaning = "Menunjukkan rentang waktu atau jarak dari titik awal sampai akhir.",
            examples = listOf(
                GrammarExample("九時から五時まで働きます。", "Ku-ji kara go-ji made hatarakimasu.", "Saya bekerja dari jam sembilan sampai jam lima.")
            )
        ),
        GrammarItem(
            id = "gx014",
            level = "N5",
            pattern = "〜は〜が〜",
            title = "Topik dan Ciri",
            formula = "Topik + は + Ciri/Objek + が + Predikat",
            meaning = "Menyatakan ciri, kemampuan, kesukaan, atau bagian dari topik.",
            examples = listOf(
                GrammarExample("私は日本語が好きです。", "Watashi wa Nihongo ga suki desu.", "Saya suka bahasa Jepang.")
            )
        ),
        GrammarItem(
            id = "gx015",
            level = "N5",
            pattern = "〜が好きです",
            title = "Menyatakan Kesukaan",
            formula = "Kata Benda + が + 好きです",
            meaning = "Menyatakan sesuatu yang disukai.",
            examples = listOf(
                GrammarExample("私は音楽が好きです。", "Watashi wa ongaku ga suki desu.", "Saya suka musik.")
            )
        ),
        GrammarItem(
            id = "gx016",
            level = "N5",
            pattern = "〜が上手です / 下手です",
            title = "Kemampuan / Ketidakmampuan",
            formula = "Kata Benda + が + 上手/下手です",
            meaning = "Menyatakan mahir atau kurang mahir dalam sesuatu.",
            examples = listOf(
                GrammarExample("妹は料理が上手です。", "Imouto wa ryouri ga jouzu desu.", "Adik perempuan saya pandai memasak.")
            )
        ),
        GrammarItem(
            id = "gx017",
            level = "N5",
            pattern = "〜があります",
            title = "Keberadaan Benda",
            formula = "Benda + があります",
            meaning = "Menyatakan keberadaan benda mati atau tanaman.",
            examples = listOf(
                GrammarExample("机の下にかばんがあります。", "Tsukue no shita ni kaban ga arimasu.", "Ada tas di bawah meja.")
            )
        ),
        GrammarItem(
            id = "gx018",
            level = "N5",
            pattern = "〜がいます",
            title = "Keberadaan Makhluk Hidup",
            formula = "Makhluk hidup + がいます",
            meaning = "Menyatakan keberadaan manusia atau hewan.",
            examples = listOf(
                GrammarExample("公園に子供がいます。", "Kouen ni kodomo ga imasu.", "Ada anak-anak di taman.")
            )
        ),
        GrammarItem(
            id = "gx019",
            level = "N5",
            pattern = "〜に〜があります / います",
            title = "Lokasi Keberadaan",
            formula = "Tempat + に + Benda/Makhluk + が + あります/います",
            meaning = "Menjelaskan sesuatu berada di suatu tempat.",
            examples = listOf(
                GrammarExample("部屋にテレビがあります。", "Heya ni terebi ga arimasu.", "Ada televisi di kamar.")
            )
        ),
        GrammarItem(
            id = "gx020",
            level = "N5",
            pattern = "〜の中 / 上 / 下 / 前 / 後ろ",
            title = "Posisi / Letak",
            formula = "Kata Benda + の + Kata Posisi",
            meaning = "Menunjukkan posisi suatu benda terhadap benda lain.",
            examples = listOf(
                GrammarExample("銀行の前に郵便局があります。", "Ginkou no mae ni yuubinkyoku ga arimasu.", "Ada kantor pos di depan bank.")
            )
        ),
        GrammarItem(
            id = "gx021",
            level = "N5",
            pattern = "〜い形容詞 + です",
            title = "Kata Sifat -い",
            formula = "Kata Sifat -い + です",
            meaning = "Menyatakan sifat atau keadaan dengan kata sifat berakhiran い.",
            examples = listOf(
                GrammarExample("この本はおもしろいです。", "Kono hon wa omoshiroi desu.", "Buku ini menarik.")
            )
        ),
        GrammarItem(
            id = "gx022",
            level = "N5",
            pattern = "〜な形容詞 + です",
            title = "Kata Sifat -な",
            formula = "Kata Sifat -な + です",
            meaning = "Menyatakan sifat menggunakan kata sifat -な; な tidak dipakai sebelum です.",
            examples = listOf(
                GrammarExample("この町は静かです。", "Kono machi wa shizuka desu.", "Kota ini tenang.")
            )
        ),
        GrammarItem(
            id = "gx023",
            level = "N5",
            pattern = "〜くないです",
            title = "Negatif Kata Sifat -い",
            formula = "Kata Sifat -い (hapus い) + くないです",
            meaning = "Mengubah kata sifat -い menjadi bentuk negatif.",
            examples = listOf(
                GrammarExample("今日は寒くないです。", "Kyou wa samukunai desu.", "Hari ini tidak dingin.")
            )
        ),
        GrammarItem(
            id = "gx024",
            level = "N5",
            pattern = "〜じゃありません / ではありません",
            title = "Negatif Kata Benda / -な",
            formula = "Kata Benda/Kata Sifat -な + じゃありません",
            meaning = "Menyatakan bukan atau tidak dalam bentuk sopan.",
            examples = listOf(
                GrammarExample("私は医者じゃありません。", "Watashi wa isha ja arimasen.", "Saya bukan dokter.")
            )
        ),
        GrammarItem(
            id = "gx025",
            level = "N5",
            pattern = "〜くて",
            title = "Menghubungkan Kata Sifat -い",
            formula = "Kata Sifat -い (hapus い) + くて",
            meaning = "Menghubungkan sifat atau alasan secara berurutan.",
            examples = listOf(
                GrammarExample("この店は安くておいしいです。", "Kono mise wa yasukute oishii desu.", "Restoran ini murah dan enak.")
            )
        ),
        GrammarItem(
            id = "gx026",
            level = "N5",
            pattern = "〜で",
            title = "Menghubungkan Kata Benda / -な",
            formula = "Kata Benda/Kata Sifat -な + で",
            meaning = "Menghubungkan dua keterangan atau keadaan.",
            examples = listOf(
                GrammarExample("父は会社員で、母は先生です。", "Chichi wa kaishain de, haha wa sensei desu.", "Ayah pegawai kantor dan ibu guru.")
            )
        ),
        GrammarItem(
            id = "gx027",
            level = "N5",
            pattern = "〜ましょう",
            title = "Ajakan",
            formula = "Kata Kerja bentuk ます (hapus ます) + ましょう",
            meaning = "Mengajak melakukan sesuatu bersama secara sopan.",
            examples = listOf(
                GrammarExample("一緒に昼ご飯を食べましょう。", "Issho ni hirugohan o tabemashou.", "Mari makan siang bersama.")
            )
        ),
        GrammarItem(
            id = "gx028",
            level = "N5",
            pattern = "〜ませんか",
            title = "Ajakan / Tawaran",
            formula = "Kata Kerja bentuk ます (hapus ます) + ませんか",
            meaning = "Mengajak dengan nuansa lebih halus: maukah...?",
            examples = listOf(
                GrammarExample("週末、映画を見ませんか。", "Shuumatsu, eiga o mimasen ka.", "Akhir pekan, mau menonton film?")
            )
        ),
        GrammarItem(
            id = "gx029",
            level = "N5",
            pattern = "〜ましょうか",
            title = "Menawarkan Bantuan",
            formula = "Kata Kerja bentuk ます (hapus ます) + ましょうか",
            meaning = "Menawarkan diri untuk melakukan sesuatu.",
            examples = listOf(
                GrammarExample("荷物を持ちましょうか。", "Nimotsu o mochimashou ka.", "Biar saya bawakan barangnya?")
            )
        ),
        GrammarItem(
            id = "gx030",
            level = "N5",
            pattern = "〜てください",
            title = "Permintaan / Instruksi",
            formula = "Kata Kerja bentuk て + ください",
            meaning = "Meminta seseorang melakukan sesuatu dengan sopan.",
            examples = listOf(
                GrammarExample("名前を書いてください。", "Namae o kaite kudasai.", "Tolong tulis nama.")
            )
        ),
        GrammarItem(
            id = "gx031",
            level = "N5",
            pattern = "〜てから",
            title = "Setelah Melakukan",
            formula = "Kata Kerja bentuk て + から",
            meaning = "Menunjukkan bahwa tindakan kedua dilakukan setelah tindakan pertama.",
            examples = listOf(
                GrammarExample("手を洗ってから、ご飯を食べます。", "Te o aratte kara, gohan o tabemasu.", "Saya makan setelah mencuci tangan.")
            )
        ),
        GrammarItem(
            id = "gx032",
            level = "N5",
            pattern = "〜ても",
            title = "Meskipun / Walaupun",
            formula = "Kata Kerja bentuk て + も",
            meaning = "Menyatakan bahwa hasil tetap sama meskipun ada kondisi tertentu.",
            examples = listOf(
                GrammarExample("雨が降っても、行きます。", "Ame ga futte mo, ikimasu.", "Meskipun hujan, saya tetap pergi.")
            )
        ),
        GrammarItem(
            id = "gx033",
            level = "N5",
            pattern = "〜なくてもいいです",
            title = "Tidak Harus",
            formula = "Kata Kerja bentuk ない (hapus い) + くてもいいです",
            meaning = "Menyatakan sesuatu tidak wajib dilakukan.",
            examples = listOf(
                GrammarExample("明日は来なくてもいいです。", "Ashita wa konakute mo ii desu.", "Besok tidak perlu datang.")
            )
        ),
        GrammarItem(
            id = "gx034",
            level = "N5",
            pattern = "〜ないで",
            title = "Tanpa Melakukan",
            formula = "Kata Kerja bentuk ない (hapus い) + で",
            meaning = "Menyatakan melakukan sesuatu tanpa melakukan tindakan lain.",
            examples = listOf(
                GrammarExample("朝ご飯を食べないで学校へ行きました。", "Asagohan o tabenaide gakkou e ikimashita.", "Saya pergi ke sekolah tanpa sarapan.")
            )
        ),
        GrammarItem(
            id = "gx035",
            level = "N5",
            pattern = "〜たあとで",
            title = "Setelah (Lampau)",
            formula = "Kata Kerja bentuk た + あとで",
            meaning = "Menunjukkan tindakan dilakukan setelah suatu kegiatan selesai.",
            examples = listOf(
                GrammarExample("仕事が終わったあとで、買い物します。", "Shigoto ga owatta ato de, kaimono shimasu.", "Setelah pekerjaan selesai, saya berbelanja.")
            )
        ),
        GrammarItem(
            id = "gx036",
            level = "N5",
            pattern = "〜前に",
            title = "Sebelum",
            formula = "Kata Kerja bentuk kamus / Kata Benda + の + 前に",
            meaning = "Menunjukkan sesuatu dilakukan sebelum kegiatan atau waktu tertentu.",
            examples = listOf(
                GrammarExample("寝る前に歯を磨きます。", "Neru mae ni ha o migakimasu.", "Saya menyikat gigi sebelum tidur.")
            )
        ),
        GrammarItem(
            id = "gx037",
            level = "N5",
            pattern = "〜たいですか",
            title = "Menanyakan Keinginan",
            formula = "Kata Kerja bentuk ます (hapus ます) + たいですか",
            meaning = "Menanyakan apakah lawan bicara ingin melakukan sesuatu.",
            examples = listOf(
                GrammarExample("何を食べたいですか。", "Nani o tabetai desu ka.", "Kamu ingin makan apa?")
            )
        ),
        GrammarItem(
            id = "gx038",
            level = "N5",
            pattern = "〜に行きます / 来ます",
            title = "Pergi untuk Tujuan",
            formula = "Tempat/Tujuan + に + 行く/来る",
            meaning = "Menyatakan pergi atau datang untuk tujuan tertentu; sering dengan kata kerja bentuk ます tanpa ます.",
            examples = listOf(
                GrammarExample("本を買いに行きます。", "Hon o kai ni ikimasu.", "Saya pergi untuk membeli buku.")
            )
        ),
        GrammarItem(
            id = "gx039",
            level = "N5",
            pattern = "〜方",
            title = "Cara Melakukan",
            formula = "Kata Kerja bentuk ます (hapus ます) + 方",
            meaning = "Membentuk kata benda yang berarti cara melakukan sesuatu.",
            examples = listOf(
                GrammarExample("この漢字の読み方を教えてください。", "Kono kanji no yomikata o oshiete kudasai.", "Tolong ajari cara membaca kanji ini.")
            )
        ),
        GrammarItem(
            id = "gx040",
            level = "N5",
            pattern = "〜まえに / うしろに",
            title = "Posisi Depan / Belakang",
            formula = "Kata Benda + の + 前/後ろ + に",
            meaning = "Menunjukkan letak di depan atau belakang sesuatu.",
            examples = listOf(
                GrammarExample("車の後ろに立たないでください。", "Kuruma no ushiro ni tatanai de kudasai.", "Tolong jangan berdiri di belakang mobil.")
            )
        ),
        GrammarItem(
            id = "gx041",
            level = "N5",
            pattern = "〜より〜のほうが",
            title = "Perbandingan",
            formula = "A + より + B + のほうが + sifat",
            meaning = "Membandingkan dua hal: B lebih ... daripada A.",
            examples = listOf(
                GrammarExample("電車よりバスのほうが安いです。", "Densha yori basu no hou ga yasui desu.", "Bus lebih murah daripada kereta.")
            )
        ),
        GrammarItem(
            id = "gx042",
            level = "N5",
            pattern = "〜の中で〜が一番",
            title = "Paling / Ter-",
            formula = "Kelompok + の中で + X + が一番 + sifat",
            meaning = "Menyatakan yang paling dalam suatu kelompok.",
            examples = listOf(
                GrammarExample("果物の中で、りんごが一番好きです。", "Kudamono no naka de, ringo ga ichiban suki desu.", "Di antara buah-buahan, saya paling suka apel.")
            )
        ),
        GrammarItem(
            id = "gx043",
            level = "N5",
            pattern = "〜つもりです",
            title = "Niat / Rencana",
            formula = "Kata Kerja bentuk kamus / ない + つもりです",
            meaning = "Menyatakan niat atau rencana pribadi.",
            examples = listOf(
                GrammarExample("来年、日本へ行くつもりです。", "Rainen, Nihon e iku tsumori desu.", "Saya berniat pergi ke Jepang tahun depan.")
            )
        ),
        GrammarItem(
            id = "gx044",
            level = "N5",
            pattern = "〜でしょう",
            title = "Dugaan / Konfirmasi",
            formula = "Kalimat biasa + でしょう",
            meaning = "Menyatakan dugaan atau meminta persetujuan.",
            examples = listOf(
                GrammarExample("明日は晴れるでしょう。", "Ashita wa hareru deshou.", "Besok mungkin cerah.")
            )
        ),
        GrammarItem(
            id = "gx045",
            level = "N5",
            pattern = "〜ですね",
            title = "Reaksi / Kesepakatan",
            formula = "Kalimat + ですね",
            meaning = "Menunjukkan reaksi, kesan, atau persetujuan dengan lembut.",
            examples = listOf(
                GrammarExample("きれいな景色ですね。", "Kirei na keshiki desu ne.", "Pemandangannya indah ya.")
            )
        ),
        GrammarItem(
            id = "gx046",
            level = "N5",
            pattern = "〜ませんでした",
            title = "Negatif Lampau",
            formula = "Kata Kerja bentuk ます → ませんでした",
            meaning = "Menyatakan tindakan yang tidak dilakukan di masa lampau.",
            examples = listOf(
                GrammarExample("昨日、勉強しませんでした。", "Kinou, benkyou shimasen deshita.", "Kemarin saya tidak belajar.")
            )
        ),
        GrammarItem(
            id = "gx047",
            level = "N5",
            pattern = "〜でした",
            title = "Lampau Kata Benda / -な",
            formula = "Kata Benda/Kata Sifat -な + でした",
            meaning = "Menyatakan keadaan atau identitas di masa lampau.",
            examples = listOf(
                GrammarExample("昨日は休みでした。", "Kinou wa yasumi deshita.", "Kemarin adalah hari libur.")
            )
        ),
        GrammarItem(
            id = "gx048",
            level = "N5",
            pattern = "〜かったです",
            title = "Lampau Kata Sifat -い",
            formula = "Kata Sifat -い (hapus い) + かったです",
            meaning = "Menyatakan sifat atau keadaan di masa lampau.",
            examples = listOf(
                GrammarExample("旅行は楽しかったです。", "Ryokou wa tanoshikatta desu.", "Perjalanannya menyenangkan.")
            )
        ),
        GrammarItem(
            id = "gx049",
            level = "N5",
            pattern = "〜くなかったです",
            title = "Negatif Lampau -い",
            formula = "Kata Sifat -い (hapus い) + くなかったです",
            meaning = "Menyatakan sesuatu tidak memiliki sifat tertentu di masa lampau.",
            examples = listOf(
                GrammarExample("昨日は暑くなかったです。", "Kinou wa atsukunakatta desu.", "Kemarin tidak panas.")
            )
        ),
        GrammarItem(
            id = "gx050",
            level = "N5",
            pattern = "〜なかったです",
            title = "Negatif Lampau Kata Kerja",
            formula = "Kata Kerja bentuk ない → なかったです",
            meaning = "Menyatakan tindakan tidak terjadi di masa lampau.",
            examples = listOf(
                GrammarExample("日曜日は働かなかったです。", "Nichiyoubi wa hatarakanakatta desu.", "Hari Minggu saya tidak bekerja.")
            )
        ),
        GrammarItem(
            id = "gx051",
            level = "N5",
            pattern = "〜にする",
            title = "Memilih / Memutuskan",
            formula = "Kata Benda + にします",
            meaning = "Menyatakan pilihan atau keputusan.",
            examples = listOf(
                GrammarExample("飲み物はお茶にします。", "Nomimono wa ocha ni shimasu.", "Untuk minuman, saya pilih teh.")
            )
        ),
        GrammarItem(
            id = "gx052",
            level = "N5",
            pattern = "〜がほしいです",
            title = "Menginginkan Benda",
            formula = "Kata Benda + が + ほしいです",
            meaning = "Menyatakan keinginan memiliki suatu benda.",
            examples = listOf(
                GrammarExample("新しい自転車がほしいです。", "Atarashii jitensha ga hしい desu.", "Saya ingin sepeda baru.")
            )
        ),
        GrammarItem(
            id = "gx053",
            level = "N5",
            pattern = "〜ましょう / 〜よう",
            title = "Ajakan Santai",
            formula = "Kata Kerja bentuk volisional",
            meaning = "Mengajak atau menyatakan tekad dalam gaya kasual.",
            examples = listOf(
                GrammarExample("そろそろ帰ろう。", "Sorosoro kaerou.", "Ayo, sebentar lagi kita pulang.")
            )
        )
    )
}
