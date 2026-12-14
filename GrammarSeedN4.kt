package com.amoreproject.nihongozero.data.seed

import com.amoreproject.nihongozero.model.GrammarExample
import com.amoreproject.nihongozero.model.GrammarItem

object GrammarSeedN4 {
    val items: List<GrammarItem> = listOf(
        GrammarItem(
            id = "g12",
            level = "N4",
            pattern = "〜ることができます",
            title = "Kemampuan / Bisa Melakukan",
            formula = "Kata Kerja (bentuk kamus) + ことができます",
            meaning = "Menyatakan kemampuan atau kemungkinan melakukan suatu tindakan (\"Bisa / dapat...\").",
            examples = listOf(
                GrammarExample("私は漢字を少し読むことができます。", "Watashi wa kanji o sukoshi yomu koto ga dekimasu.", "Saya bisa membaca sedikit kanji.")
            )
        ),
        GrammarItem(
            id = "g13",
            level = "N4",
            pattern = "〜たばかりです",
            title = "Baru Saja Selesai",
            formula = "Kata Kerja (bentuk た) + ばかりです",
            meaning = "Menyatakan sesuatu baru saja terjadi menurut perasaan pembicara (\"Baru saja...\").",
            examples = listOf(
                GrammarExample("さっき昼ごはんを食べたばかりです。", "Sakki hirugohan o tabeta bakari desu.", "Tadi saya baru saja makan siang.")
            )
        ),
        GrammarItem(
            id = "g14",
            level = "N4",
            pattern = "〜そうです (Kabar Angin)",
            title = "Katanya / Mendengar Kabar",
            formula = "Bentuk Biasa (Futsuukei) + そうです",
            meaning = "Menyampaikan informasi yang didengar atau dibaca dari sumber lain (\"Katanya...\").",
            examples = listOf(
                GrammarExample("天気予報によると、明日は寒いそうです。", "Tenkiyohou ni yoru to, ashita wa samui sou desu.", "Menurut prakiraan cuaca, katanya besok dingin.")
            )
        ),
        GrammarItem(
            id = "g15",
            level = "N4",
            pattern = "〜そうです (Kelihatan)",
            title = "Kelihatannya / Tampak",
            formula = "KK (stem) / KS-い (hapus い) / KS-な + そうです",
            meaning = "Menyatakan kesan visual langsung (\"Kelihatannya...\").",
            examples = listOf(
                GrammarExample("このケーキはとても美味しそうですね。", "Kono keeki wa totemo oishisou desu ne.", "Kue ini kelihatannya sangat lezat ya.")
            )
        ),
        GrammarItem(
            id = "g16",
            level = "N4",
            pattern = "〜てしまいます",
            title = "Selesai Tuntas / Penyesalan",
            formula = "Kata Kerja (bentuk て) + しまいます",
            meaning = "Menunjukkan tindakan selesai sepenuhnya atau terjadi tanpa sengaja (penyesalan).",
            examples = listOf(
                GrammarExample("宿題を全部やってしまいました。", "Shukudai o zenbu yatte shimaimashita.", "Saya sudah menyelesaikan semua PR."),
                GrammarExample("電車に傘を忘れてしまいました。", "Densha ni kasa o wasurete shimaimashita.", "Saya tidak sengaja melupakan payung di kereta.")
            )
        ),
        GrammarItem(
            id = "g17",
            level = "N4",
            pattern = "〜ておきます",
            title = "Melakukan Persiapan Terlebih Dahulu",
            formula = "Kata Kerja (bentuk て) + おきます",
            meaning = "Melakukan sesuatu sebelumnya sebagai persiapan untuk masa mendatang.",
            examples = listOf(
                GrammarExample("旅行の前にホテルを予約しておきます。", "Ryokou no mae ni hoteru o yoyaku shite okimasu.", "Sebelum liburan, saya memesan hotel terlebih dahulu.")
            )
        ),
        GrammarItem(
            id = "g18",
            level = "N4",
            pattern = "〜ようにしています",
            title = "Berusaha Membiasakan Diri",
            formula = "KK (bentuk kamus / ない) + ようにしています",
            meaning = "Menyatakan upaya rutin untuk menjaga kebiasaan baik (\"Berusaha untuk selalu...\").",
            examples = listOf(
                GrammarExample("毎日野菜を食べるようにしています。", "Mainichi yasai o taberu you ni shite imasu.", "Saya berusaha untuk makan sayur setiap hari.")
            )
        ),
        GrammarItem(
            id = "g19",
            level = "N4",
            pattern = "〜ようになります",
            title = "Perubahan Kemampuan / Keadaan",
            formula = "KK (bentuk kamus / ない) + ようになります",
            meaning = "Menunjukkan perubahan dari tidak bisa menjadi bisa (\"Menjadi bisa / mulai...\").",
            examples = listOf(
                GrammarExample("日本語が話せるようになりました。", "Nihongo ga hanaseru you ni narimashita.", "Saya sudah menjadi bisa berbicara bahasa Jepang.")
            )
        ),
        GrammarItem(
            id = "g20",
            level = "N4",
            pattern = "〜かもしれません",
            title = "Mungkin / Barangkali",
            formula = "KK/KS-い (biasa) | KS-な/KB (tanpa だ) + かもしれません",
            meaning = "Menyatakan kemungkinan sekitar 50% (\"Mungkin saja...\").",
            examples = listOf(
                GrammarExample("道が混んでいるので、遅れるかもしれません。", "Michi ga konde iru node, okureru kamoshiremasen.", "Karena jalan macet, mungkin saya akan terlambat.")
            )
        ),
        GrammarItem(
            id = "g21",
            level = "N4",
            pattern = "〜ながら",
            title = "Sambil Melakukan Dua Hal",
            formula = "KK1 (stem ます) + ながら + KK2",
            meaning = "Melakukan dua kegiatan secara bersamaan (\"Sambil melakukan A, melakukan B\").",
            examples = listOf(
                GrammarExample("音楽を聞きながら勉強します。", "Ongaku o kikinagara benkyou shimasu.", "Saya belajar sambil mendengarkan musik.")
            )
        ),
        GrammarItem(
            id = "g22",
            level = "N4",
            pattern = "〜てみます",
            title = "Mencoba Melakukan",
            formula = "Kata Kerja (bentuk て) + みます",
            meaning = "Mencoba melakukan sesuatu untuk melihat hasilnya (\"Mencoba...\").",
            examples = listOf(
                GrammarExample("この服を着てみてもいいですか。", "Kono fuku o kite mite mo ii desu ka.", "Bolehkah saya mencoba memakai baju ini?")
            )
        ),
        GrammarItem(
            id = "gx054",
            level = "N4",
            pattern = "〜んです / 〜のです",
            title = "Penjelasan / Latar Belakang",
            formula = "Bentuk biasa + んです; N/な形 + なんです",
            meaning = "Memberi penjelasan, latar belakang, atau meminta penjelasan.",
            examples = listOf(
                GrammarExample("どうして遅れたんですか。", "Doushite okureta n desu ka.", "Kenapa kamu terlambat?")
            )
        ),
        GrammarItem(
            id = "gx055",
            level = "N4",
            pattern = "〜ので",
            title = "Alasan yang Lebih Halus",
            formula = "Bentuk biasa + ので; N/な形 + なので",
            meaning = "Menyatakan alasan dengan nuansa lebih lembut atau objektif.",
            examples = listOf(
                GrammarExample("用事があるので、先に帰ります。", "Youji ga aru node, saki ni kaerimasu.", "Karena ada urusan, saya pulang lebih dulu.")
            )
        ),
        GrammarItem(
            id = "gx056",
            level = "N4",
            pattern = "〜のに",
            title = "Padahal / Meskipun",
            formula = "Bentuk biasa + のに; N/な形 + なのに",
            meaning = "Menunjukkan hasil yang berlawanan dengan harapan.",
            examples = listOf(
                GrammarExample("薬を飲んだのに、まだ熱があります。", "Kusuri o nonda noni, mada netsu ga arimasu.", "Padahal sudah minum obat, saya masih demam.")
            )
        ),
        GrammarItem(
            id = "gx057",
            level = "N4",
            pattern = "〜ても",
            title = "Walaupun / Sekalipun",
            formula = "Bentuk て + も",
            meaning = "Menyatakan hasil tidak berubah meskipun kondisi tertentu terjadi.",
            examples = listOf(
                GrammarExample("忙しくても、毎日運動します。", "Isogashikute mo, mainichi undou shimasu.", "Walaupun sibuk, saya berolahraga setiap hari.")
            )
        ),
        GrammarItem(
            id = "gx058",
            level = "N4",
            pattern = "〜ば",
            title = "Pengandaian -ば",
            formula = "Kata Kerja bentuk ば",
            meaning = "Menyatakan syarat: jika ... maka ....",
            examples = listOf(
                GrammarExample("時間があれば、手伝います。", "Jikan ga areba, tetsudaimasu.", "Kalau ada waktu, saya akan membantu.")
            )
        ),
        GrammarItem(
            id = "gx059",
            level = "N4",
            pattern = "〜たら",
            title = "Jika / Setelah",
            formula = "Kata Kerja/Kata Sifat bentuk た + ら",
            meaning = "Menyatakan syarat atau kejadian setelah sesuatu terjadi.",
            examples = listOf(
                GrammarExample("駅に着いたら、電話してください。", "Eki ni tsuitara, denwa shite kudasai.", "Kalau sudah sampai stasiun, tolong telepon.")
            )
        ),
        GrammarItem(
            id = "gx060",
            level = "N4",
            pattern = "〜なら",
            title = "Kalau Memang / Mengenai",
            formula = "Kata Benda / bentuk biasa + なら",
            meaning = "Mengangkat topik atau memberi saran berdasarkan informasi yang ada.",
            examples = listOf(
                GrammarExample("日本へ行くなら、春がいいです。", "Nihon e iku nara, haru ga ii desu.", "Kalau pergi ke Jepang, musim semi bagus.")
            )
        ),
        GrammarItem(
            id = "gx061",
            level = "N4",
            pattern = "〜と",
            title = "Jika (Akibat Alami)",
            formula = "Bentuk kamus + と",
            meaning = "Menyatakan akibat otomatis atau kebiasaan ketika suatu kondisi terjadi.",
            examples = listOf(
                GrammarExample("このボタンを押すと、ドアが開きます。", "Kono botan o osu to, doa ga akimasu.", "Jika tombol ini ditekan, pintunya terbuka.")
            )
        ),
        GrammarItem(
            id = "gx062",
            level = "N4",
            pattern = "〜場合は",
            title = "Dalam Hal / Jika Terjadi",
            formula = "Bentuk biasa + 場合は; N/な形 + の/な場合は",
            meaning = "Menjelaskan tindakan dalam situasi tertentu.",
            examples = listOf(
                GrammarExample("地震の場合は、外へ出てください。", "Jishin no baai wa, soto e dete kudasai.", "Jika terjadi gempa, silakan keluar.")
            )
        ),
        GrammarItem(
            id = "gx063",
            level = "N4",
            pattern = "〜てもらいます",
            title = "Menerima Bantuan",
            formula = "Orang に + Kata Kerja bentuk て + もらう",
            meaning = "Menyatakan menerima bantuan atau kebaikan dari orang lain.",
            examples = listOf(
                GrammarExample("先生に漢字を教えてもらいました。", "Sensei ni kanji o oshiete moraimashita.", "Saya diajari kanji oleh guru.")
            )
        ),
        GrammarItem(
            id = "gx064",
            level = "N4",
            pattern = "〜てくれます",
            title = "Orang Melakukan untuk Saya",
            formula = "Orang が + Kata Kerja bentuk て + くれる",
            meaning = "Menyatakan orang lain melakukan sesuatu yang menguntungkan pembicara.",
            examples = listOf(
                GrammarExample("友達が駅まで送ってくれました。", "Tomodachi ga eki made okutte kuremashita.", "Teman mengantar saya sampai stasiun.")
            )
        ),
        GrammarItem(
            id = "gx065",
            level = "N4",
            pattern = "〜てあげます",
            title = "Melakukan untuk Orang Lain",
            formula = "Kata Kerja bentuk て + あげる",
            meaning = "Menyatakan melakukan sesuatu untuk orang lain.",
            examples = listOf(
                GrammarExample("妹に日本語を教えてあげます。", "Imouto ni Nihongo o oshiete agemasu.", "Saya mengajari adik bahasa Jepang.")
            )
        ),
        GrammarItem(
            id = "gx066",
            level = "N4",
            pattern = "〜ていただきます",
            title = "Menerima Bantuan (Sopan)",
            formula = "Orang に + Kata Kerja bentuk て + いただく",
            meaning = "Bentuk rendah hati/sopan untuk menerima bantuan.",
            examples = listOf(
                GrammarExample("部長に説明していただきました。", "Buchou ni setsumei shite itadakimashita.", "Saya mendapat penjelasan dari kepala bagian.")
            )
        ),
        GrammarItem(
            id = "gx067",
            level = "N4",
            pattern = "〜てくださいます",
            title = "Melakukan untuk Saya (Hormat)",
            formula = "Orang が + Kata Kerja bentuk て + くださる",
            meaning = "Bentuk hormat ketika seseorang melakukan sesuatu untuk pembicara.",
            examples = listOf(
                GrammarExample("先生が教えてくださいました。", "Sensei ga oshiete kudasaimashita.", "Guru berkenan mengajari saya.")
            )
        ),
        GrammarItem(
            id = "gx068",
            level = "N4",
            pattern = "〜てほしいです",
            title = "Berharap Orang Melakukan",
            formula = "Orang に + Kata Kerja bentuk て + ほしい",
            meaning = "Menyatakan keinginan agar orang lain melakukan sesuatu.",
            examples = listOf(
                GrammarExample("早く返事をしてほしいです。", "Hayaku henji o shite hoshii desu.", "Saya ingin kamu segera membalas.")
            )
        ),
        GrammarItem(
            id = "gx069",
            level = "N4",
            pattern = "〜ないほうがいい",
            title = "Sebaiknya Jangan",
            formula = "Kata Kerja bentuk ない + ほうがいい",
            meaning = "Memberi saran agar tidak melakukan sesuatu.",
            examples = listOf(
                GrammarExample("夜遅くコーヒーを飲まないほうがいいです。", "Yoru osoku koohii o nomanai hou ga ii desu.", "Sebaiknya jangan minum kopi larut malam.")
            )
        ),
        GrammarItem(
            id = "gx070",
            level = "N4",
            pattern = "〜たほうがいい",
            title = "Sebaiknya",
            formula = "Kata Kerja bentuk た + ほうがいい",
            meaning = "Memberi saran untuk melakukan sesuatu.",
            examples = listOf(
                GrammarExample("病院へ行ったほうがいいです。", "Byouin e itta hou ga ii desu.", "Sebaiknya pergi ke rumah sakit.")
            )
        ),
        GrammarItem(
            id = "gx071",
            level = "N4",
            pattern = "〜ことにする",
            title = "Memutuskan Sendiri",
            formula = "Kata Kerja bentuk kamus / ない + ことにする",
            meaning = "Menyatakan keputusan yang dibuat pembicara.",
            examples = listOf(
                GrammarExample("毎日漢字を ten 個覚えることにしました。", "Mainichi kanji o jukko oboeru koto ni shimashita.", "Saya memutuskan menghafal sepuluh kanji setiap hari.")
            )
        ),
        GrammarItem(
            id = "gx072",
            level = "N4",
            pattern = "〜ことになる",
            title = "Telah Diputuskan",
            formula = "Kata Kerja bentuk kamus / ない + ことになる",
            meaning = "Menyatakan keputusan atau ketentuan yang ditetapkan pihak lain/keadaan.",
            examples = listOf(
                GrammarExample("来月、大阪へ転勤することになりました。", "Raigetsu, Oosaka e tenkin suru koto ni narimashita.", "Diputuskan bahwa bulan depan saya pindah tugas ke Osaka.")
            )
        ),
        GrammarItem(
            id = "gx073",
            level = "N4",
            pattern = "〜ように言う",
            title = "Menyuruh / Meminta agar",
            formula = "Orang に + bentuk kamus/ない + ように言う",
            meaning = "Menyampaikan instruksi atau pesan agar seseorang melakukan sesuatu.",
            examples = listOf(
                GrammarExample("医者にお酒を飲まないように言われました。", "Isha ni osake o nomanai you ni iwaremashita.", "Saya diberi tahu dokter agar tidak minum alkohol.")
            )
        ),
        GrammarItem(
            id = "gx074",
            level = "N4",
            pattern = "〜ように",
            title = "Agar / Supaya",
            formula = "Bentuk potensial / ない + ように",
            meaning = "Menyatakan tujuan atau harapan agar suatu keadaan tercapai.",
            examples = listOf(
                GrammarExample("忘れないようにメモします。", "Wasurenai you ni memo shimasu.", "Saya mencatat agar tidak lupa.")
            )
        ),
        GrammarItem(
            id = "gx075",
            level = "N4",
            pattern = "〜ために",
            title = "Demi / Untuk Tujuan",
            formula = "Kata Kerja bentuk kamus / Kata Benda + の + ために",
            meaning = "Menyatakan tujuan atau manfaat yang ingin dicapai.",
            examples = listOf(
                GrammarExample("家族のために働いています。", "Kazoku no tame ni hataraite imasu.", "Saya bekerja demi keluarga.")
            )
        ),
        GrammarItem(
            id = "gx076",
            level = "N4",
            pattern = "〜ようと思います",
            title = "Berniat / Berpikir Akan",
            formula = "Kata Kerja bentuk volisional + と思います",
            meaning = "Menyatakan niat atau rencana yang baru dipikirkan.",
            examples = listOf(
                GrammarExample("週末は部屋を掃除しようと思います。", "Shuumatsu wa heya o souji shiyou to omoimasu.", "Saya pikir akhir pekan ini akan membersihkan kamar.")
            )
        ),
        GrammarItem(
            id = "gx077",
            level = "N4",
            pattern = "〜ていきます",
            title = "Perubahan Berlanjut ke Depan",
            formula = "Kata Kerja bentuk て + いく",
            meaning = "Menunjukkan tindakan/perubahan berlanjut menjauh dari saat ini.",
            examples = listOf(
                GrammarExample("これから日本語を勉強していきます。", "Kore kara Nihongo o benkyou shite ikimasu.", "Mulai sekarang saya akan terus belajar bahasa Jepang.")
            )
        ),
        GrammarItem(
            id = "gx078",
            level = "N4",
            pattern = "〜てきます",
            title = "Perubahan Sampai Sekarang / Kembali",
            formula = "Kata Kerja bentuk て + くる",
            meaning = "Menunjukkan perubahan sampai sekarang atau pergi melakukan lalu kembali.",
            examples = listOf(
                GrammarExample("日本語が少し分かってきました。", "Nihongo ga sukoshi wakatte kimashita.", "Saya mulai sedikit memahami bahasa Jepang.")
            )
        ),
        GrammarItem(
            id = "gx079",
            level = "N4",
            pattern = "〜続けます",
            title = "Terus Melakukan",
            formula = "Kata Kerja bentuk ます (hapus ます) + 続ける",
            meaning = "Menyatakan tindakan berlangsung terus-menerus.",
            examples = listOf(
                GrammarExample("三年間日本語を勉強し続けています。", "San-nenkan Nihongo o benkyou shi-tsuzukete imasu.", "Saya terus belajar bahasa Jepang selama tiga tahun.")
            )
        ),
        GrammarItem(
            id = "gx080",
            level = "N4",
            pattern = "〜始めます",
            title = "Mulai Melakukan",
            formula = "Kata Kerja bentuk ます (hapus ます) + 始める",
            meaning = "Menyatakan awal suatu tindakan.",
            examples = listOf(
                GrammarExample("雨が降り始めました。", "Ame ga furi-hajimemashita.", "Hujan mulai turun.")
            )
        ),
        GrammarItem(
            id = "gx081",
            level = "N4",
            pattern = "〜終わります",
            title = "Selesai Melakukan",
            formula = "Kata Kerja bentuk ます (hapus ます) + 終わる",
            meaning = "Menyatakan suatu kegiatan selesai dilakukan.",
            examples = listOf(
                GrammarExample("レポートを書き終わりました。", "Repooto o kaki-owarimashita.", "Saya selesai menulis laporan.")
            )
        ),
        GrammarItem(
            id = "gx082",
            level = "N4",
            pattern = "〜出します",
            title = "Tiba-tiba Mulai",
            formula = "Kata Kerja bentuk ます (hapus ます) + 出す",
            meaning = "Menunjukkan tindakan mulai secara tiba-tiba.",
            examples = listOf(
                GrammarExample("子供が急に泣き出しました。", "Kodomo ga kyuu ni nakidashimashita.", "Anak itu tiba-tiba mulai menangis.")
            )
        ),
        GrammarItem(
            id = "gx083",
            level = "N4",
            pattern = "〜やすい",
            title = "Mudah Dilakukan",
            formula = "Kata Kerja bentuk ます (hapus ます) + やすい",
            meaning = "Menyatakan tindakan mudah dilakukan.",
            examples = listOf(
                GrammarExample("このペンは書きやすいです。", "Kono pen wa kakiyasui desu.", "Pulpen ini mudah digunakan untuk menulis.")
            )
        ),
        GrammarItem(
            id = "gx084",
            level = "N4",
            pattern = "〜にくい",
            title = "Sulit Dilakukan",
            formula = "Kata Kerja bentuk ます (hapus ます) + にくい",
            meaning = "Menyatakan tindakan sulit dilakukan.",
            examples = listOf(
                GrammarExample("この漢字は覚えにくいです。", "Kono kanji wa oboenikui desu.", "Kanji ini sulit dihafal.")
            )
        ),
        GrammarItem(
            id = "gx085",
            level = "N4",
            pattern = "〜すぎます",
            title = "Terlalu",
            formula = "Kata Kerja bentuk ます / Kata Sifat (bentuk tertentu) + すぎる",
            meaning = "Menyatakan sesuatu berlebihan atau melewati batas.",
            examples = listOf(
                GrammarExample("昨日は食べすぎました。", "Kinou wa tabesugimashita.", "Kemarin saya makan terlalu banyak.")
            )
        ),
        GrammarItem(
            id = "gx086",
            level = "N4",
            pattern = "〜くします / 〜にします",
            title = "Membuat Menjadi",
            formula = "Kata Sifat -い → くする; -な/N → にする",
            meaning = "Menyatakan tindakan mengubah sesuatu menjadi keadaan tertentu.",
            examples = listOf(
                GrammarExample("部屋をきれいにします。", "Heya o kirei ni shimasu.", "Saya membuat kamar menjadi bersih.")
            )
        ),
        GrammarItem(
            id = "gx087",
            level = "N4",
            pattern = "〜くなります / 〜になります",
            title = "Menjadi / Berubah",
            formula = "Kata Sifat -い → くなる; -な/N → になる",
            meaning = "Menyatakan perubahan keadaan.",
            examples = listOf(
                GrammarExample("日本語が上手になりました。", "Nihongo ga jouzu ni narimashita.", "Kemampuan bahasa Jepang saya menjadi lebih baik.")
            )
        ),
        GrammarItem(
            id = "gx088",
            level = "N4",
            pattern = "〜そうに",
            title = "Dengan Tampak ...",
            formula = "Kata Sifat -い hapus い / -な + そうに",
            meaning = "Menggambarkan cara melakukan sesuatu berdasarkan tampilan/ekspresi.",
            examples = listOf(
                GrammarExample("子供は楽しそうに遊んでいます。", "Kodomo wa tanoshisou ni asonde imasu.", "Anak itu bermain dengan tampak gembira.")
            )
        ),
        GrammarItem(
            id = "gx089",
            level = "N4",
            pattern = "〜みたいです",
            title = "Seperti / Tampaknya (Kasual)",
            formula = "Bentuk biasa + みたい; N + みたい",
            meaning = "Menyatakan kemiripan atau dugaan berdasarkan kesan.",
            examples = listOf(
                GrammarExample("あの人は先生みたいです。", "Ano hito wa sensei mitai desu.", "Orang itu sepertinya guru.")
            )
        ),
        GrammarItem(
            id = "gx090",
            level = "N4",
            pattern = "〜らしいです",
            title = "Katanya / Sepertinya",
            formula = "Bentuk biasa + らしいです",
            meaning = "Menyampaikan kabar atau dugaan berdasarkan informasi tidak langsung.",
            examples = listOf(
                GrammarExample("田中さんは来ないらしいです。", "Tanaka-san wa konai rashii desu.", "Katanya Tanaka tidak datang.")
            )
        ),
        GrammarItem(
            id = "gx091",
            level = "N4",
            pattern = "〜ようです",
            title = "Sepertinya / Mirip",
            formula = "Bentuk biasa + ようです; N + のようです",
            meaning = "Menyatakan dugaan atau perbandingan dengan nuansa lebih formal.",
            examples = listOf(
                GrammarExample("外は寒いようです。", "Soto wa samui you desu.", "Di luar sepertinya dingin.")
            )
        ),
        GrammarItem(
            id = "gx092",
            level = "N4",
            pattern = "〜はずです",
            title = "Seharusnya / Pasti Menurut Dasar",
            formula = "Bentuk biasa + はず; N/な形 + の/なはず",
            meaning = "Menyatakan keyakinan berdasarkan alasan atau informasi.",
            examples = listOf(
                GrammarExample("彼はもう家に着いたはずです。", "Kare wa mou ie ni tsuita hazu desu.", "Seharusnya dia sudah sampai rumah.")
            )
        ),
        GrammarItem(
            id = "gx093",
            level = "N4",
            pattern = "〜はずがありません",
            title = "Tidak Mungkin",
            formula = "Bentuk biasa + はずがない",
            meaning = "Menyatakan keyakinan kuat bahwa sesuatu tidak mungkin terjadi.",
            examples = listOf(
                GrammarExample("彼がそんなことをするはずがありません。", "Kare ga sonna koto o suru hazu ga arimasen.", "Tidak mungkin dia melakukan hal seperti itu.")
            )
        ),
        GrammarItem(
            id = "gx094",
            level = "N4",
            pattern = "〜かどうか",
            title = "Apakah ... atau Tidak",
            formula = "Kalimat biasa + かどうか",
            meaning = "Menyatakan ketidakpastian atau pertanyaan ya/tidak sebagai bagian kalimat.",
            examples = listOf(
                GrammarExample("店が開いているかどうか分かりません。", "Mise ga aite iru ka douka wakarimasen.", "Saya tidak tahu apakah tokonya buka atau tidak.")
            )
        ),
        GrammarItem(
            id = "gx095",
            level = "N4",
            pattern = "疑問詞 + 〜か",
            title = "Kata Tanya Tidak Langsung",
            formula = "Kata tanya + bentuk biasa + か",
            meaning = "Menyisipkan pertanyaan tidak langsung dalam kalimat.",
            examples = listOf(
                GrammarExample("何を買うか決めましたか。", "Nani o kau ka kimemashita ka.", "Sudah memutuskan akan membeli apa?")
            )
        ),
        GrammarItem(
            id = "gx096",
            level = "N4",
            pattern = "〜という",
            title = "Bernama / Yang Disebut",
            formula = "Kata Benda + という + Kata Benda",
            meaning = "Memperkenalkan nama atau menjelaskan sesuatu yang disebut ....",
            examples = listOf(
                GrammarExample("「さくら」という店を知っていますか。", "Sakura to iu mise o shitte imasu ka.", "Apakah kamu tahu toko bernama Sakura?")
            )
        ),
        GrammarItem(
            id = "gx097",
            level = "N4",
            pattern = "〜と言っていました",
            title = "Mengatakan Bahwa",
            formula = "Kalimat kutipan + と言っていました",
            meaning = "Melaporkan perkataan seseorang.",
            examples = listOf(
                GrammarExample("田中さんは明日休むと言っていました。", "Tanaka-san wa ashita yasumu to itte imashita.", "Tanaka bilang besok dia libur.")
            )
        ),
        GrammarItem(
            id = "gx098",
            level = "N4",
            pattern = "〜かもしれない",
            title = "Mungkin (Kasual)",
            formula = "Bentuk biasa + かもしれない",
            meaning = "Menyatakan kemungkinan dengan gaya kasual.",
            examples = listOf(
                GrammarExample("彼はもう帰ったかもしれない。", "Kare wa mou kaetta kamoshirenai.", "Mungkin dia sudah pulang.")
            )
        ),
        GrammarItem(
            id = "gx099",
            level = "N4",
            pattern = "〜でしょう / だろう",
            title = "Mungkin / Perkiraan",
            formula = "Bentuk biasa + でしょう / だろう",
            meaning = "Menyatakan perkiraan atau dugaan.",
            examples = listOf(
                GrammarExample("週末は混むでしょう。", "Shuumatsu wa komu deshou.", "Akhir pekan mungkin akan ramai.")
            )
        ),
        GrammarItem(
            id = "gx100",
            level = "N4",
            pattern = "〜しか〜ない",
            title = "Hanya ... (Selain Itu Tidak)",
            formula = "Kata Benda + しか + bentuk negatif",
            meaning = "Menekankan bahwa hanya itu yang ada/dilakukan.",
            examples = listOf(
                GrammarExample("千円しかありません。", "Sen-en shika arimasen.", "Saya hanya punya seribu yen.")
            )
        ),
        GrammarItem(
            id = "gx101",
            level = "N4",
            pattern = "〜だけ",
            title = "Hanya / Sebatas",
            formula = "Kata Benda / bentuk biasa + だけ",
            meaning = "Membatasi jumlah atau ruang lingkup: hanya.",
            examples = listOf(
                GrammarExample("水だけ飲みました。", "Mizu dake nomimashita.", "Saya hanya minum air.")
            )
        ),
        GrammarItem(
            id = "gx102",
            level = "N4",
            pattern = "〜ばかり",
            title = "Hanya / Terus-Menerus",
            formula = "Kata Benda + ばかり",
            meaning = "Menyatakan sesuatu didominasi oleh satu hal.",
            examples = listOf(
                GrammarExample("弟はゲームばかりしています。", "Otouto wa geemu bakari shite imasu.", "Adik laki-laki saya main game terus.")
            )
        ),
        GrammarItem(
            id = "gx103",
            level = "N4",
            pattern = "〜ずつ",
            title = "Masing-masing / Sedikit Demi Sedikit",
            formula = "Jumlah + ずつ",
            meaning = "Menyatakan pembagian dalam jumlah yang sama atau bertahap.",
            examples = listOf(
                GrammarExample("毎日二ページずつ読みます。", "Mainichi ni-peeji zutsu yomimasu.", "Saya membaca dua halaman setiap hari.")
            )
        ),
        GrammarItem(
            id = "gx104",
            level = "N4",
            pattern = "〜ほど〜ない",
            title = "Tidak Sebegitu ...",
            formula = "A は B ほど + negatif",
            meaning = "Menyatakan A tidak sampai tingkat B.",
            examples = listOf(
                GrammarExample("今日は昨日ほど寒くないです。", "Kyou wa kinou hodo samukunai desu.", "Hari ini tidak sedingin kemarin.")
            )
        ),
        GrammarItem(
            id = "gx105",
            level = "N4",
            pattern = "〜くらい / ぐらい",
            title = "Kira-kira / Sekitar",
            formula = "Jumlah / durasi + くらい",
            meaning = "Menyatakan perkiraan jumlah, durasi, atau tingkat.",
            examples = listOf(
                GrammarExample("駅まで十分ぐらいかかります。", "Eki made juppun gurai kakarimasu.", "Memakan waktu sekitar sepuluh menit ke stasiun.")
            )
        ),
        GrammarItem(
            id = "gx106",
            level = "N4",
            pattern = "〜など",
            title = "Seperti / Dan Sebagainya",
            formula = "Kata Benda + など",
            meaning = "Memberi contoh atau merendahkan/mengecilkan sesuatu sesuai konteks.",
            examples = listOf(
                GrammarExample("休みの日は本などを読みます。", "Yasumi no hi wa hon nado o yomimasu.", "Saat libur saya membaca buku dan semacamnya.")
            )
        ),
        GrammarItem(
            id = "gx107",
            level = "N4",
            pattern = "〜について",
            title = "Tentang / Mengenai",
            formula = "Kata Benda + について",
            meaning = "Menunjukkan topik yang dibicarakan atau dipelajari.",
            examples = listOf(
                GrammarExample("日本の文化について勉強しています。", "Nihon no bunka ni tsuite benkyou shite imasu.", "Saya sedang belajar tentang budaya Jepang.")
            )
        ),
        GrammarItem(
            id = "gx108",
            level = "N4",
            pattern = "〜によると",
            title = "Menurut Sumber",
            formula = "Sumber + によると",
            meaning = "Memperkenalkan sumber informasi yang dikutip.",
            examples = listOf(
                GrammarExample("ニュースによると、台風が来るそうです。", "Nyuusu ni yoru to, taifuu ga kuru sou desu.", "Menurut berita, katanya topan akan datang.")
            )
        ),
        GrammarItem(
            id = "gx109",
            level = "N4",
            pattern = "〜によって",
            title = "Oleh / Bergantung pada",
            formula = "Kata Benda + によって",
            meaning = "Menyatakan pelaku pasif, cara, atau perbedaan berdasarkan sesuatu.",
            examples = listOf(
                GrammarExample("国によって習慣が違います。", "Kuni ni yotte shuukan ga chigaimasu.", "Kebiasaan berbeda-beda tergantung negara.")
            )
        ),
        GrammarItem(
            id = "gx110",
            level = "N4",
            pattern = "〜として",
            title = "Sebagai",
            formula = "Kata Benda + として",
            meaning = "Menyatakan peran, status, atau posisi sebagai ....",
            examples = listOf(
                GrammarExample("会社員として働いています。", "Kaishain toshite hataraite imasu.", "Saya bekerja sebagai pegawai perusahaan.")
            )
        ),
        GrammarItem(
            id = "gx111",
            level = "N4",
            pattern = "〜間 / 〜間に",
            title = "Selama / Ketika",
            formula = "Kata Kerja bentuk kamus/ている + 間(に)",
            meaning = "間 menunjukkan selama rentang; 間に untuk kejadian di dalam rentang itu.",
            examples = listOf(
                GrammarExample("母が料理している間、テレビを見ました。", "Haha ga ryouri shite iru aida, terebi o mimashita.", "Saya menonton TV selama ibu memasak.")
            )
        ),
        GrammarItem(
            id = "gx112",
            level = "N4",
            pattern = "〜ところです",
            title = "Baru Akan / Sedang / Baru Saja",
            formula = "Kamus + ところ; ている + ところ; た + ところ",
            meaning = "Menunjukkan tahap waktu suatu tindakan: akan, sedang, atau baru selesai.",
            examples = listOf(
                GrammarExample("今から出かけるところです。", "Ima kara dekakeru tokoro desu.", "Saya baru akan berangkat sekarang.")
            )
        ),
        GrammarItem(
            id = "gx113",
            level = "N4",
            pattern = "〜ばかりです",
            title = "Baru Saja (Hasil Terbaru)",
            formula = "Kata Kerja bentuk た + ばかり",
            meaning = "Menyatakan sesuatu baru saja terjadi menurut persepsi pembicara.",
            examples = listOf(
                GrammarExample("日本に来たばかりです。", "Nihon ni kita bakari desu.", "Saya baru saja datang ke Jepang.")
            )
        ),
        GrammarItem(
            id = "gx114",
            level = "N4",
            pattern = "〜まま",
            title = "Tetap dalam Keadaan",
            formula = "Kata Kerja bentuk た/ない; Kata Benda + の + まま",
            meaning = "Menyatakan keadaan dibiarkan tetap seperti semula.",
            examples = listOf(
                GrammarExample("電気をつけたまま寝ました。", "Denki o tsuketa mama nemashita.", "Saya tidur dengan lampu tetap menyala.")
            )
        ),
        GrammarItem(
            id = "gx115",
            level = "N4",
            pattern = "〜ないで",
            title = "Tanpa / Jangan (Konteks)",
            formula = "Kata Kerja bentuk ない + で",
            meaning = "Menyatakan tanpa melakukan sesuatu atau permintaan untuk tidak melakukan.",
            examples = listOf(
                GrammarExample("傘を持たないで出かけました。", "Kasa o motanaide dekakemashita.", "Saya pergi tanpa membawa payung.")
            )
        ),
        GrammarItem(
            id = "gx116",
            level = "N4",
            pattern = "〜ずに",
            title = "Tanpa Melakukan (Lebih Formal)",
            formula = "Kata Kerja bentuk ない (hapus ない) + ずに",
            meaning = "Menyatakan melakukan sesuatu tanpa tindakan lain; する menjadi せずに.",
            examples = listOf(
                GrammarExample("朝ご飯を食べずに出ました。", "Asagohan o tabezu ni demashita.", "Saya keluar tanpa sarapan.")
            )
        ),
        GrammarItem(
            id = "gx117",
            level = "N4",
            pattern = "〜おかげで",
            title = "Berkat",
            formula = "Kata Benda + の / bentuk biasa + おかげで",
            meaning = "Menyatakan hasil baik yang terjadi berkat sesuatu/seseorang.",
            examples = listOf(
                GrammarExample("先生のおかげで合格できました。", "Sensei no okage de goukaku dekimashita.", "Berkat guru, saya bisa lulus.")
            )
        ),
        GrammarItem(
            id = "gx118",
            level = "N4",
            pattern = "〜せいで",
            title = "Gara-gara",
            formula = "Kata Benda + の / bentuk biasa + せいで",
            meaning = "Menyatakan penyebab yang menghasilkan akibat buruk.",
            examples = listOf(
                GrammarExample("雨のせいで試合が中止になりました。", "Ame no sei de shiai ga chuushi ni narimashita.", "Pertandingan dibatalkan gara-gara hujan.")
            )
        ),
        GrammarItem(
            id = "gx119",
            level = "N4",
            pattern = "〜ようにする",
            title = "Mengusahakan agar",
            formula = "Kata Kerja bentuk kamus / ない + ようにする",
            meaning = "Menyatakan usaha sadar untuk membentuk kebiasaan atau memastikan sesuatu.",
            examples = listOf(
                GrammarExample("毎日早く寝るようにしています。", "Mainichi hayaku neru you ni shite imasu.", "Saya berusaha tidur lebih awal setiap hari.")
            )
        ),
        GrammarItem(
            id = "gx120",
            level = "N4",
            pattern = "〜ことがある",
            title = "Kadang-kadang",
            formula = "Kata Kerja bentuk kamus + ことがある",
            meaning = "Menyatakan sesuatu kadang terjadi atau dilakukan.",
            examples = listOf(
                GrammarExample("朝ご飯を食べないことがあります。", "Asagohan o tabenai koto ga arimasu.", "Kadang-kadang saya tidak sarapan.")
            )
        ),
        GrammarItem(
            id = "gx121",
            level = "N4",
            pattern = "〜たことがない",
            title = "Belum Pernah",
            formula = "Kata Kerja bentuk た + ことがない",
            meaning = "Menyatakan belum pernah memiliki pengalaman melakukan sesuatu.",
            examples = listOf(
                GrammarExample("富士山に登ったことがありません。", "Fujisan ni nobotta koto ga arimasen.", "Saya belum pernah mendaki Gunung Fuji.")
            )
        ),
        GrammarItem(
            id = "gx122",
            level = "N4",
            pattern = "〜てもかまいません",
            title = "Tidak Masalah Jika",
            formula = "Kata Kerja bentuk て + もかまいません",
            meaning = "Memberi izin atau menyatakan tidak keberatan.",
            examples = listOf(
                GrammarExample("ここに座ってもかまいません。", "Koko ni suwatte mo kamaimasen.", "Tidak masalah kalau duduk di sini.")
            )
        ),
        GrammarItem(
            id = "gx123",
            level = "N4",
            pattern = "〜てはいけない",
            title = "Tidak Boleh (Kasual)",
            formula = "Kata Kerja bentuk て + はいけない",
            meaning = "Menyatakan larangan dalam gaya biasa.",
            examples = listOf(
                GrammarExample("ここで写真を撮ってはいけない。", "Koko de shashin o totte wa ikenai.", "Tidak boleh mengambil foto di sini.")
            )
        ),
        GrammarItem(
            id = "gx124",
            level = "N4",
            pattern = "〜なくてはいけない",
            title = "Harus / Wajib",
            formula = "Kata Kerja bentuk ない (hapus い) + くてはいけない",
            meaning = "Menyatakan kewajiban atau keharusan.",
            examples = listOf(
                GrammarExample("薬を飲まなくてはいけません。", "Kusuri o nomanakute wa ikemasen.", "Saya harus minum obat.")
            )
        ),
        GrammarItem(
            id = "gx125",
            level = "N4",
            pattern = "〜ないといけない",
            title = "Harus (Percakapan)",
            formula = "Kata Kerja bentuk ない (hapus い) + ないといけない",
            meaning = "Bentuk percakapan untuk menyatakan kewajiban.",
            examples = listOf(
                GrammarExample("もう帰らないといけません。", "Mou kaeranai to ikemasen.", "Saya harus pulang sekarang.")
            )
        ),
        GrammarItem(
            id = "gx126",
            level = "N4",
            pattern = "〜ことができる",
            title = "Dapat / Mampu",
            formula = "Kata Kerja bentuk kamus + ことができる",
            meaning = "Menyatakan kemampuan atau kemungkinan melakukan sesuatu.",
            examples = listOf(
                GrammarExample("ここでカードを使うことができます。", "Koko de kaado o tsukau koto ga dekimasu.", "Di sini bisa menggunakan kartu.")
            )
        ),
        GrammarItem(
            id = "gx127",
            level = "N4",
            pattern = "〜のが好き / 上手",
            title = "Suka / Mahir Melakukan",
            formula = "Kata Kerja bentuk kamus + のが + 好き/上手",
            meaning = "Mengubah kata kerja menjadi frasa benda sebagai hal yang disukai/dikuasai.",
            examples = listOf(
                GrammarExample("私は料理をするのが好きです。", "Watashi wa ryouri o suru no ga suki desu.", "Saya suka memasak.")
            )
        ),
        GrammarItem(
            id = "gx128",
            level = "N4",
            pattern = "〜のは〜です",
            title = "Menekankan Subjek",
            formula = "Kata Kerja bentuk biasa + のは + ... です",
            meaning = "Menjadikan aktivitas sebagai topik untuk menekankan informasi tertentu.",
            examples = listOf(
                GrammarExample("私が好きなのは日本料理です。", "Watashi ga suki na no wa Nihon ryouri desu.", "Yang saya sukai adalah masakan Jepang.")
            )
        ),
        GrammarItem(
            id = "gx129",
            level = "N4",
            pattern = "〜という意味です",
            title = "Artinya ...",
            formula = "Kutipan / Kata + という意味です",
            meaning = "Menjelaskan arti sebuah kata atau ungkapan.",
            examples = listOf(
                GrammarExample("「予約」は先に席を取るという意味です。", "Yoyaku wa saki ni seki o toru to iu imi desu.", "“Yoyaku” berarti memesan tempat terlebih dahulu.")
            )
        ),
        GrammarItem(
            id = "gx130",
            level = "N4",
            pattern = "〜てもらえませんか",
            title = "Bisakah Tolong ...?",
            formula = "Kata Kerja bentuk て + もらえませんか",
            meaning = "Meminta bantuan dengan sopan.",
            examples = listOf(
                GrammarExample("もう一度説明してもらえませんか。", "Mou ichido setsumei shite moraemasen ka.", "Bisakah tolong jelaskan sekali lagi?")
            )
        ),
        GrammarItem(
            id = "gx131",
            level = "N4",
            pattern = "〜ていただけませんか",
            title = "Bisakah Mohon ...? (Sangat Sopan)",
            formula = "Kata Kerja bentuk て + いただけませんか",
            meaning = "Permintaan bantuan dengan tingkat kesopanan lebih tinggi.",
            examples = listOf(
                GrammarExample("ここに名前を書いていただけませんか。", "Koko ni namae o kaite itadakemasen ka.", "Bisakah Anda menuliskan nama di sini?")
            )
        ),
        GrammarItem(
            id = "gx132",
            level = "N4",
            pattern = "〜ないかな",
            title = "Berharap / Semoga",
            formula = "Kata Kerja bentuk ない + かな",
            meaning = "Mengungkapkan harapan atau keinginan secara kasual.",
            examples = listOf(
                GrammarExample("明日は晴れないかな。", "Ashita wa harenai kana.", "Semoga besok cerah.")
            )
        ),
        GrammarItem(
            id = "gx133",
            level = "N4",
            pattern = "〜かな",
            title = "Bertanya-tanya",
            formula = "Kalimat biasa + かな",
            meaning = "Mengungkapkan pertanyaan pada diri sendiri atau keraguan.",
            examples = listOf(
                GrammarExample("間に合うかな。", "Maniau kana.", "Kira-kira sempat tidak ya?")
            )
        ),
        GrammarItem(
            id = "gx134",
            level = "N4",
            pattern = "〜し〜し",
            title = "Alasan Berderet",
            formula = "Bentuk biasa + し + bentuk biasa + し",
            meaning = "Menyebutkan beberapa alasan atau ciri sebagai pendukung kesimpulan.",
            examples = listOf(
                GrammarExample("この店は安いし、おいしいし、よく来ます。", "Kono mise wa yasui shi, oishii shi, yoku kimasu.", "Toko ini murah dan enak, jadi saya sering datang.")
            )
        ),
        GrammarItem(
            id = "gx135",
            level = "N4",
            pattern = "〜一方",
            title = "Di Sisi Lain",
            formula = "Bentuk biasa + 一方(で)",
            meaning = "Membandingkan dua keadaan yang berbeda atau berlawanan.",
            examples = listOf(
                GrammarExample("兄は背が高い一方、弟は低いです。", "Ani wa se ga takai ippou, otouto wa hikui desu.", "Kakak tinggi, sedangkan adik pendek.")
            )
        ),
        GrammarItem(
            id = "gx136",
            level = "N4",
            pattern = "〜それに",
            title = "Selain Itu",
            formula = "Kalimat + それに + Kalimat",
            meaning = "Menambahkan informasi atau alasan lain.",
            examples = listOf(
                GrammarExample("この店は安いです。それに、おいしいです。", "Kono mise wa yasui desu. Sore ni, oishii desu.", "Toko ini murah. Selain itu, rasanya enak.")
            )
        ),
        GrammarItem(
            id = "gx137",
            level = "N4",
            pattern = "〜それで",
            title = "Karena Itu / Lalu",
            formula = "Kalimat sebab + それで + akibat",
            meaning = "Menghubungkan sebab dengan akibat atau kelanjutan.",
            examples = listOf(
                GrammarExample("電車が遅れました。それで、遅刻しました。", "Densha ga okuremashita. Sore de, chikoku shimashita.", "Kereta terlambat. Karena itu, saya terlambat.")
            )
        ),
        GrammarItem(
            id = "gx138",
            level = "N4",
            pattern = "〜ところが",
            title = "Namun Ternyata",
            formula = "Kalimat + ところが + hasil berlawanan",
            meaning = "Memperkenalkan hasil yang tidak sesuai dugaan.",
            examples = listOf(
                GrammarExample("簡単だと思いました。ところが、とても難しかったです。", "Kantan da to omoimashita. Tokoroga, totemo muzukashikatta desu.", "Saya kira mudah. Namun ternyata sangat sulit.")
            )
        ),
        GrammarItem(
            id = "gx139",
            level = "N4",
            pattern = "〜それでも",
            title = "Meskipun Begitu",
            formula = "Kalimat + それでも + kalimat",
            meaning = "Menunjukkan bahwa tindakan/keadaan tetap berlangsung walau ada hambatan.",
            examples = listOf(
                GrammarExample("雨が降っています。それでも出かけます。", "Ame ga futte imasu. Soredemo dekakemasu.", "Sedang hujan. Meskipun begitu, saya tetap pergi.")
            )
        ),
        GrammarItem(
            id = "gx140",
            level = "N4",
            pattern = "〜または",
            title = "Atau (Pilihan Formal)",
            formula = "A + または + B",
            meaning = "Menghubungkan pilihan alternatif.",
            examples = listOf(
                GrammarExample("電話またはメールで連絡してください。", "Denwa matawa meeru de renraku shite kudasai.", "Silakan hubungi melalui telepon atau email.")
            )
        ),
        GrammarItem(
            id = "gx141",
            level = "N4",
            pattern = "〜しかたがない / しょうがない",
            title = "Tidak Ada Pilihan",
            formula = "Bentuk biasa + しかたがない",
            meaning = "Menyatakan tidak ada cara lain atau menerima keadaan.",
            examples = listOf(
                GrammarExample("電車がないので、歩くしかたがありません。", "Densha ga nai node, aruku shikata ga arimasen.", "Karena tidak ada kereta, tidak ada pilihan selain berjalan.")
            )
        ),
        GrammarItem(
            id = "gx142",
            level = "N4",
            pattern = "〜に気をつける",
            title = "Berhati-hati terhadap",
            formula = "Kata Benda + に気をつける",
            meaning = "Menyatakan kewaspadaan terhadap sesuatu.",
            examples = listOf(
                GrammarExample("車に気をつけてください。", "Kuruma ni ki o tsukete kudasai.", "Tolong berhati-hati terhadap mobil.")
            )
        ),
        GrammarItem(
            id = "gx143",
            level = "N4",
            pattern = "〜に興味がある",
            title = "Tertarik pada",
            formula = "Kata Benda + に興味がある",
            meaning = "Menyatakan ketertarikan terhadap topik atau hal tertentu.",
            examples = listOf(
                GrammarExample("日本の歴史に興味があります。", "Nihon no rekishi ni kyoumi ga arimasu.", "Saya tertarik pada sejarah Jepang.")
            )
        ),
        GrammarItem(
            id = "gx144",
            level = "N4",
            pattern = "〜に似ている",
            title = "Mirip dengan",
            formula = "Kata Benda + に似ている",
            meaning = "Menyatakan kemiripan antara dua hal.",
            examples = listOf(
                GrammarExample("私は母に似ています。", "Watashi wa haha ni nite imasu.", "Saya mirip ibu.")
            )
        ),
        GrammarItem(
            id = "gx145",
            level = "N4",
            pattern = "〜に慣れる",
            title = "Terbiasa dengan",
            formula = "Kata Benda + に慣れる",
            meaning = "Menyatakan proses menjadi terbiasa dengan sesuatu.",
            examples = listOf(
                GrammarExample("日本の生活に慣れました。", "Nihon no seikatsu ni naremashita.", "Saya sudah terbiasa dengan kehidupan di Jepang.")
            )
        ),
        GrammarItem(
            id = "gx146",
            level = "N4",
            pattern = "〜がする",
            title = "Tercium / Terdengar / Terasa",
            formula = "Bau/suara/rasa + がする",
            meaning = "Menyatakan sensasi yang ditangkap oleh indra.",
            examples = listOf(
                GrammarExample("いい匂いがします。", "Ii nioi ga shimasu.", "Tercium aroma yang enak.")
            )
        ),
        GrammarItem(
            id = "gx147",
            level = "N4",
            pattern = "〜てある",
            title = "Keadaan Hasil yang Disiapkan",
            formula = "Kata Kerja transitif bentuk て + ある",
            meaning = "Menyatakan hasil tindakan yang sengaja dilakukan dan dibiarkan dalam keadaan itu.",
            examples = listOf(
                GrammarExample("壁に予定が書いてあります。", "Kabe ni yotei ga kaite arimasu.", "Jadwal sudah tertulis di dinding.")
            )
        ),
        GrammarItem(
            id = "gx148",
            level = "N4",
            pattern = "〜ている (Keadaan Hasil)",
            title = "Keadaan yang Berlangsung",
            formula = "Kata Kerja bentuk て + いる",
            meaning = "Selain progresif, menunjukkan keadaan hasil dari perubahan/tindakan.",
            examples = listOf(
                GrammarExample("窓が開いています。", "Mado ga aite imasu.", "Jendelanya terbuka.")
            )
        ),
        GrammarItem(
            id = "gx149",
            level = "N4",
            pattern = "〜られる (Potensial)",
            title = "Bentuk Bisa / Mampu",
            formula = "Kata Kerja bentuk potensial",
            meaning = "Mengubah kata kerja menjadi bentuk kemampuan atau kemungkinan.",
            examples = listOf(
                GrammarExample("私は辛い物が食べられます。", "Watashi wa karai mono ga taberaremasu.", "Saya bisa makan makanan pedas.")
            )
        ),
        GrammarItem(
            id = "gx150",
            level = "N4",
            pattern = "〜られる (Pasif)",
            title = "Bentuk Pasif",
            formula = "Kata Kerja bentuk pasif",
            meaning = "Menunjukkan subjek menerima tindakan dari pihak lain.",
            examples = listOf(
                GrammarExample("私は先生にほめられました。", "Watashi wa sensei ni homeraremashita.", "Saya dipuji oleh guru.")
            )
        ),
        GrammarItem(
            id = "gx151",
            level = "N4",
            pattern = "〜させる",
            title = "Bentuk Kausatif",
            formula = "Kata Kerja bentuk kausatif",
            meaning = "Menyatakan membuat atau membiarkan seseorang melakukan sesuatu.",
            examples = listOf(
                GrammarExample("母は子供に野菜を食べさせます。", "Haha wa kodomo ni yasai o tabesasemasu.", "Ibu menyuruh anak makan sayur.")
            )
        ),
        GrammarItem(
            id = "gx152",
            level = "N4",
            pattern = "〜てくる (Datang sambil)",
            title = "Melakukan lalu Datang Kembali",
            formula = "Kata Kerja bentuk て + くる",
            meaning = "Menyatakan pergi melakukan sesuatu lalu kembali ke tempat asal.",
            examples = listOf(
                GrammarExample("ちょっと飲み物を買ってきます。", "Chotto nomimono o katte kimasu.", "Saya pergi membeli minuman sebentar lalu kembali.")
            )
        ),
        GrammarItem(
            id = "gx153",
            level = "N4",
            pattern = "〜ていく (Membawa Pergi)",
            title = "Melakukan lalu Pergi",
            formula = "Kata Kerja bentuk て + いく",
            meaning = "Menyatakan melakukan sesuatu lalu bergerak menjauh atau membawa hasilnya.",
            examples = listOf(
                GrammarExample("傘を持っていきます。", "Kasa o motte ikimasu.", "Saya akan membawa payung.")
            )
        ),
        GrammarItem(
            id = "gx154",
            level = "N4",
            pattern = "〜てもいい",
            title = "Boleh",
            formula = "Kata Kerja bentuk て + もいい",
            meaning = "Memberi izin atau menyatakan sesuatu diperbolehkan.",
            examples = listOf(
                GrammarExample("ここに座ってもいいです。", "Koko ni suwatte mo ii desu.", "Boleh duduk di sini.")
            )
        ),
        GrammarItem(
            id = "gx155",
            level = "N4",
            pattern = "〜こと",
            title = "Nominalisasi / Hal",
            formula = "Kata Kerja bentuk biasa + こと",
            meaning = "Mengubah tindakan menjadi konsep atau hal yang dibicarakan.",
            examples = listOf(
                GrammarExample("私の趣味は本を読むことです。", "Watashi no shumi wa hon o yomu koto desu.", "Hobi saya adalah membaca buku.")
            )
        ),
        GrammarItem(
            id = "gx156",
            level = "N4",
            pattern = "〜のに (Tujuan Penggunaan)",
            title = "Untuk / Dalam rangka",
            formula = "Kata Kerja bentuk kamus + のに",
            meaning = "Menyatakan kegunaan atau waktu/biaya yang diperlukan untuk melakukan sesuatu.",
            examples = listOf(
                GrammarExample("このはさみは紙を切るのに使います。", "Kono hasami wa kami o kiru noni tsukaimasu.", "Gunting ini digunakan untuk memotong kertas.")
            )
        )
    )
}
