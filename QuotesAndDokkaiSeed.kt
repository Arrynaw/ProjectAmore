package com.amoreproject.nihongozero.data.seed

import com.amoreproject.nihongozero.model.DokkaiParagraph
import com.amoreproject.nihongozero.model.DokkaiStory
import com.amoreproject.nihongozero.model.MotivationQuote

object QuotesAndDokkaiSeed {
    val quotes: List<MotivationQuote> = listOf(
        MotivationQuote("BABYMETAL — Road of Resistance", "信じる道を進め", "しんじるみちを すすめ", "Shinjiru michi o susume", "Melangkahlah terus di jalan yang kamu yakini — jangan ragu menembus setiap rintangan."),
        MotivationQuote("BABYMETAL — Akatsuki (紅月)", "紅に染まる空へ、命燃やし続けろ", "くれないにそまるそらへ、いのちもやしつづけろ", "Kurenai ni somaru sora e, inochi moyashi tsuzukero", "Menuju langit fajar yang memerah, teruslah nyalakan semangat hidupmu tanpa padam!"),
        MotivationQuote("BABYMETAL — No Rain, No Rainbow", "雨が止まなければ、虹は出ないから", "あめがやまなければ、にじはでないから", "Ame ga yamanakereba, niji wa denai kara", "Jika hujan tidak pernah turun dan reda, pelangi yang indah pun tak akan pernah muncul."),
        MotivationQuote("BABYMETAL — KARATE", "押忍！セイヤソイヤ戦うんだ", "おす！せいやそいや たたかうんだ", "Osu! Seiya soiya tatakau nda", "Osu! Teruslah berjuang dan bangkit setiap kali terjatuh demi menaklukkan rasa takut di hatimu."),
        MotivationQuote("BABYMETAL — Ijime, Dame, Zettai", "もう逃げない、立ち向かうよ", "もうにげない、たちむかうよ", "Mou nigenai, tachimukau yo", "Aku tak akan lari lagi, aku akan menghadapinya dengan berani untuk melindungi mimpi."),
        MotivationQuote("BABYMETAL — Megitsune (メギツネ)", "女は女優よ、笑顔で前を向く", "おんなはじょゆうよ、えがおでまえをむく", "Onna wa joyuu yo, egao de mae o muku", "Melangkah tegar ke depan dengan senyuman meski menyimpan perjuangan berat di balik layar."),
        MotivationQuote("BABYMETAL — Amore (蒼星)", "蒼い星のように、遠くまで輝け", "あおいほしのように、とおくまでかがやけ", "Aoi hoshi no you ni, tooku made kagayake", "Bagaikan bintang biru yang menyala terang, pancarkan sinarmu sejauh mungkin."),
        MotivationQuote("BABYMETAL — Syncopation (シンコペーション)", "心の鼓動に合わせて、今すぐ走り出せ", "こころのこどうにあわせて、いますぐはしりだせ", "Kokoro no kodou ni awasete, ima sugu hashiridase", "Selaraskan langkah dengan detak jantungmu, lalu berlarilah menuju tujuan sekarang juga!"),
        MotivationQuote("BABYMETAL — GJ!", "今日も一日よく頑張ったね、グッジョブ！", "きょうもいちにち よくがんばったね、ぐっじょぶ！", "Kyou mo ichinichi yoku ganbatta ne, gujjobu!", "Hari ini pun kamu sudah berjuang keras dengan luar biasa — Good Job!"),
        MotivationQuote("BABYMETAL — Tales of The Destinies", "運命さえも自分の力で変えてみせる", "うんめいさえも じぶんのちからで かえてみせる", "Unmei sae mo jibun no chikara de kaete miseru", "Bahkan takdir sekalipun akan kubuktikan bisa diubah dengan kekuatan usaha sendiri."),
        MotivationQuote("BABYMETAL — THE ONE", "心はひとつ、ずっと一緒だ", "こころはひとつ、ずっといっしょだ", "Kokoro wa hitotsu, zutto issho da", "Hati kita menyatu menjadi satu — kita tidak pernah berjuang sendirian."),
        MotivationQuote("BABYMETAL — Distortion", "歪んだ世界を打ち破り、真実を掴め", "ゆがんだせかいを うちやぶり、しんじつをつかめ", "Yuganda sekai o uchiyaburi, shinjitsu o tsukame", "Hancurkan keraguan yang membelenggu dan genggam erat impian sejatimu."),
        MotivationQuote("BABYMETAL — Elevator Girl", "上へ上へと、迷わず昇っていこう", "うえへうえへと、まよわずのぼっていこう", "Ue e ue e to, mayowazu nobotte ikou", "Terus naik ke level berikutnya tanpa ragu, selangkah demi selangkah menuju puncak!"),
        MotivationQuote("BABYMETAL — Shanti Shanti Shanti", "心の平和を胸に、笑顔で踊ろう", "こころのへいわをむねに、えがおでおどろう", "Kokoro no heiwa o mune ni, egao de odorou", "Simpan ketenangan di dalam hati dan hadapi hari dengan senyuman ceria."),
        MotivationQuote("BABYMETAL — Kagerou (陽炎)", "陽炎のように揺れても、熱い想いは消えない", "かげろうのようにゆれても、あついおもいはきえない", "Kagerou no you ni yurete mo, atsui omoi wa kienai", "Meski kadang goyah seperti fatamorgana panas, tekad yang membara tak akan pernah padam."),
        MotivationQuote("BABYMETAL — Brand New Day", "昨日と違う新しい自分が待っている", "きのうとちがう あたらしいじぶんが まっている", "Kinou to chigau atarashii jibun ga matte iru", "Dirimu yang baru dan lebih kuat dari hari kemarin sedang menanti di depan sana."),
        MotivationQuote("BABYMETAL — Oh! MAJINAI", "難しいことは忘れて、楽しく続けよう！", "むずかしいことはわすれて、たのしくつづけよう！", "Muzukashii koto wa wasurete, tanoshiku tsuzukeyou!", "Lupakan rasa stres yang rumit — mari terus belajar dengan hati riang gembira!"),
        MotivationQuote("BABYMETAL — Shine", "闇の中でこそ、小さな光が輝く", "やみのなかでこそ、ちいさなひかりがかがやく", "Yami no naka de koso, chiisana hikari ga kagayaku", "Justru di saat sulit sekalipun, cahaya kecil usahamu akan bersinar paling terang."),
        MotivationQuote("BABYMETAL — Arkadia", "夢の彼方へ、翼を広げて", "ゆめのかなたへ、つばさをひろげて", "Yume no kanata e, tsubasa o hirogete", "Bentangkan sayapmu dan terbanglah melampaui batas menuju impian sejati."),
        MotivationQuote("BABYMETAL — Starlight", "星屑のように輝き続けよう", "ほしくずのように かがやきつづけよう", "Hoshikuzu no you ni kagayaki tsuzukeyou", "Teruslah bersinar terang seperti cahaya bintang yang menuntun arah dalam gelap."),
        MotivationQuote("BABYMETAL — Divine Attack (神撃)", "限界を超えて、未来へ突き進め！", "げんかいをこえて、みらいへつきすすめ！", "Genkai o koete, mirai e tsukisusume!", "Lampaui batas kemampuanmu dan melesatlah maju menembus masa depan!"),
        MotivationQuote("BABYMETAL — Mirror Mirror", "鏡の中の自分に負けないで", "かがみのなかのじぶんに まけないで", "Kagami no naka no jibun ni makenaide", "Jangan pernah kalah melawan rasa ragu dari dirimu sendiri di dalam cermin."),
        MotivationQuote("BABYMETAL — MAYA", "迷いの霧を晴らし、自分の答えを見つけろ", "まよいのきりをはらし、じぶんのこたえをみつけろ", "Mayoi no kiri o harashi, jibun no kotae o mitsukero", "Singkirkan kabut kebimbangan dan temukan jawabanmu sendiri dengan yakin."),
        MotivationQuote("BABYMETAL — Time Wave", "時の波に乗って、今この瞬間を駆け抜けろ", "ときのなみにのって、いまこのしゅんかんを かけぬけろ", "Toki no nami ni notte, ima kono shunkan o kakenukero", "Kendarai gelombang waktu dan taklukkan setiap momen belajar hari ini!"),
        MotivationQuote("BABYMETAL — Believing", "自分を信じる力が奇跡を起こす", "じぶんをしんじるちからが きせきをおこす", "Jibun o shinjiru chikara ga kiseki o okosu", "Kekuatan untuk percaya pada diri sendiri itulah yang menciptakan keajaiban."),
        MotivationQuote("BABYMETAL — Light and Darkness", "光と影があるから、前に進める", "ひかりとかげがあるから、まえにすすめる", "Hikari to kage ga aru kara, mae ni susumeru", "Karena ada terang dan bayangan dalam hidup, kita selalu bisa melangkah maju lebih dewasa."),
        MotivationQuote("BABYMETAL — Monochrome", "モノクロの夜空に希望の光を探そう", "ものくろのよぞらに きぼうのひかりを さがそう", "Monokuro no yozora ni kibou no hikari o sagasou", "Di langit malam yang kelabu sekalipun, mari temukan cahaya harapan yang bersinar."),
        MotivationQuote("BABYMETAL × Electric Callboy — RATATATA", "全開のエネルギーで、最高に楽しもう！", "ぜんかいのえねるぎーで、さいこうにたのしもう！", "Zenkai no enerugii de, saikou ni tanoshimou!", "Dengan energi penuh seratus persen, mari nikmati prosesnya dengan luar biasa seru!"),
        MotivationQuote("BABYMETAL — METALI!! (メタり！！)", "気合を入れて、みんな一緒に盛り上がろう！", "きあいをいれて、みんないっしょに もりあがろう！", "Kiai o irete, minna issho ni moriagarou!", "Kumpulkan seluruh semangatmu dan gas pol tanpa ragu sedikit pun!"),
        MotivationQuote("BABYMETAL × Slaughter to Prevail — Song 3", "一、二、三！何度でも立ち上がれ！", "いち、に、さん！なんどでもたちあがれ！", "Ichi, ni, san! Nando demo tachiagare!", "Satu, dua, tiga! Bangkitlah kembali berapa kali pun kamu terjatuh!"),
        MotivationQuote("BABYMETAL — Headbangeeeeerrrrr!!!!!", "今しかないこの瞬間を全力で生きろ", "いましかない このしゅんかんを ぜんりょくでいきろ", "Ima shika nai kono shunkan o zenryoku de ikiro", "Jalani detik ini dengan segenap tenaga—karena kesempatan sekarang tak akan terulang dua kali!"),
        MotivationQuote("BABYMETAL — PA PA YA!!", "迷わず飛び込め、祭りだ騒げ！", "まよわずとびこめ、まつりださわげ！", "Mayowazu tobikome, matsuri da sawage!", "Terjunlah tanpa ragu dan nikmati setiap proses belajar dengan penuh semangat!"),
        MotivationQuote("BABYMETAL — METAL KINGDOM", "新たな時代を自分の手で切り開け", "あらたなじだいを じぶんのてで きりひらけ", "Arata na jidai o jibun no te de kirihirake", "Buka lembaran masa depan yang baru dengan kekuatan tangan dan usahamu sendiri."),
        MotivationQuote("BABYMETAL — Gimme Chocolate!!", "頑張った自分にご褒美をあげよう", "がんばったじぶんに ごほうびをあげよう", "Ganbatta jibun ni gohoubi o ageyou", "Setelah belajar keras hari ini, jangan lupa beri hadiah manis untuk dirimu sendiri!"),
        MotivationQuote("BABYMETAL — Doki Doki ☆ Morning", "新しい朝が来た、今日も一歩踏み出そう", "あたらしいあさがきた、きょうもいっぽふみだそう", "Atarashii asa ga kita, kyou mo ippo fumidasou", "Pagi yang baru telah tiba—ayo langkahkan kaki penuh semangat hari ini!")
    )

    val dokkaiStories: List<DokkaiStory> = listOf(
        DokkaiStory(
            id = "DK-N5-01",
            title = "私の一日",
            level = "N5",
            genre = "日常",
            description = "Rutinitas sederhana dari pagi sampai malam.",
            paragraphs = listOf(
                DokkaiParagraph("私(わたし)は毎朝(まいあさ)六時(ろくじ)に起(お)きます。", "Saya bangun pukul enam setiap pagi."),
                DokkaiParagraph("顔(かお)を洗(あら)って、朝(あさ)ご飯(はん)を食(た)べます。", "Saya mencuci muka lalu sarapan."),
                DokkaiParagraph("七時(しちじ)に家(いえ)を出(で)て、学校(がっこう)へ行(い)きます。", "Pukul tujuh saya berangkat dari rumah dan pergi ke sekolah."),
                DokkaiParagraph("夜(よる)は本(ほん)を読(よ)んで、十時(じゅうじ)に寝(ね)ます。", "Malam hari saya membaca buku lalu tidur pukul sepuluh.")
            )
        ),
        DokkaiStory(
            id = "DK-N5-02",
            title = "週末の買い物",
            level = "N5",
            genre = "Kehidupan sehari-hari",
            description = "Pergi berbelanja bersama ibu.",
            paragraphs = listOf(
                DokkaiParagraph("土曜日(どようび)に母(はは)とスーパーへ行(い)きました。", "Hari Sabtu saya pergi ke supermarket bersama ibu."),
                DokkaiParagraph("店(みせ)で野菜(やさい)と魚(さかな)を買(か)いました。", "Di toko kami membeli sayur dan ikan."),
                DokkaiParagraph("りんごは五(いつ)つで三百円(さんびゃくえん)でした。", "Lima buah apel harganya 300 yen."),
                DokkaiParagraph("買(か)い物(もの)の後(あと)、喫茶店(きっさてん)でお茶(ちゃ)を飲(の)みました。", "Setelah berbelanja, kami minum teh di kafe.")
            )
        ),
        DokkaiStory(
            id = "DK-N5-03",
            title = "私の家族",
            level = "N5",
            genre = "Keluarga",
            description = "Memperkenalkan anggota keluarga.",
            paragraphs = listOf(
                DokkaiParagraph("私(わたし)の家族(かぞく)は四人(よにん)です。", "Keluarga saya terdiri dari empat orang."),
                DokkaiParagraph("父(ちち)と母(はは)と妹(いもうと)と私(わたし)がいます。", "Ada ayah, ibu, adik perempuan, dan saya."),
                DokkaiParagraph("父(ちち)は会社(かいしゃ)で働(はたら)いています。", "Ayah bekerja di perusahaan."),
                DokkaiParagraph("日曜日(にちようび)は家族(かぞく)みんなで晩(ばん)ご飯(はん)を食(た)べます。", "Hari Minggu kami semua makan malam bersama.")
            )
        ),
        DokkaiStory(
            id = "DK-N5-04",
            title = "図書館で",
            level = "N5",
            genre = "Sekolah",
            description = "Belajar dan meminjam buku di perpustakaan.",
            paragraphs = listOf(
                DokkaiParagraph("今日(きょう)は学校(がっこう)の後(あと)で図書館(としょかん)へ行(い)きます。", "Hari ini setelah sekolah saya pergi ke perpustakaan."),
                DokkaiParagraph("図書館(としょかん)で日本語(にほんご)の本(ほん)を読(よ)みます。", "Di perpustakaan saya membaca buku bahasa Jepang."),
                DokkaiParagraph("分(わ)からない言葉(ことば)をノートに書(か)きます。", "Saya menulis kata-kata yang tidak saya mengerti di buku catatan."),
                DokkaiParagraph("午後(ごご)五時(ごじ)に家(いえ)へ帰(かえ)ります。", "Pukul lima sore saya pulang ke rumah.")
            )
        ),
        DokkaiStory(
            id = "DK-N5-05",
            title = "雨の日",
            level = "N5",
            genre = "Cuaca",
            description = "Kegiatan sederhana saat hujan.",
            paragraphs = listOf(
                DokkaiParagraph("今朝(けさ)は雨(あめ)が降(ふ)っていました。", "Pagi ini hujan sedang turun."),
                DokkaiParagraph("私(わたし)は傘(かさ)を持(も)って駅(えき)まで歩(ある)きました。", "Saya membawa payung dan berjalan sampai stasiun."),
                DokkaiParagraph("電車(でんしゃ)は少(すこ)し遅(おく)れました。", "Kereta sedikit terlambat."),
                DokkaiParagraph("でも、会社(かいしゃ)には間(ま)に合(あ)いました。", "Tetapi saya tetap tiba di kantor tepat waktu.")
            )
        ),
        DokkaiStory(
            id = "DK-N4-01",
            title = "新しい町に引っ越して",
            level = "N4",
            genre = "Kehidupan sehari-hari",
            description = "Pengalaman pindah ke lingkungan baru.",
            paragraphs = listOf(
                DokkaiParagraph("先月(せんげつ)、私(わたし)は新(あたら)しい町(まち)に引(ひ)っ越(こ)しました。", "Bulan lalu saya pindah ke kota yang baru."),
                DokkaiParagraph("最初(さいしょ)は道(みち)が分(わ)からなくて、よく迷(まよ)っていました。", "Awalnya saya tidak tahu jalan dan sering tersesat."),
                DokkaiParagraph("近所(きんじょ)の人(ひと)が親切(しんせつ)に駅(えき)まで案内(あんない)してくれました。", "Tetangga dengan baik hati menunjukkan jalan sampai stasiun."),
                DokkaiParagraph("今(いま)は町(まち)にも慣(な)れて、毎日(まいにち)楽(たの)しく生活(せいかつ)しています。", "Sekarang saya sudah terbiasa dengan kota ini dan menjalani hari-hari dengan senang.")
            )
        ),
        DokkaiStory(
            id = "DK-N4-02",
            title = "忘れ物をした日",
            level = "N4",
            genre = "Pengalaman",
            description = "Belajar untuk memeriksa barang sebelum berangkat.",
            paragraphs = listOf(
                DokkaiParagraph("今朝(けさ)、駅(えき)に着(つ)いてから、財布(さいふ)を忘(わす)れたことに気(き)づきました。", "Pagi ini setelah tiba di stasiun, saya sadar bahwa dompet tertinggal."),
                DokkaiParagraph("急(いそ)いで家(いえ)に戻(もど)りましたが、電車(でんしゃ)に間(ま)に合(あ)いませんでした。", "Saya buru-buru kembali ke rumah, tetapi tidak sempat mengejar kereta."),
                DokkaiParagraph("次(つぎ)の電車(でんしゃ)を待(ま)っている間(あいだ)、持(も)ち物(もの)を確認(かくにん)しました。", "Sambil menunggu kereta berikutnya, saya memeriksa barang bawaan."),
                DokkaiParagraph("これからは出(で)かける前(まえ)に、必(かなら)ず確認(かくにん)しようと思(おも)います。", "Mulai sekarang saya akan selalu memeriksa barang sebelum pergi.")
            )
        ),
        DokkaiStory(
            id = "DK-N4-03",
            title = "日本語を勉強する理由",
            level = "N4",
            genre = "Belajar",
            description = "Alasan dan cara belajar bahasa Jepang.",
            paragraphs = listOf(
                DokkaiParagraph("私(わたし)が日本語(にほんご)を勉強(べんきょう)し始(はじ)めたのは、日本(にほん)の映画(えいが)が好(す)きだからです。", "Saya mulai belajar bahasa Jepang karena menyukai film Jepang."),
                DokkaiParagraph("初(はじ)めは漢字(かんじ)を覚(おぼ)えるのが大変(たいへん)でした。", "Awalnya menghafal kanji terasa sulit."),
                DokkaiParagraph("毎日(まいにち)少(すこ)しずつ読(よ)んだり、聞(き)いたりするようにしています。", "Saya berusaha membaca dan mendengarkan sedikit demi sedikit setiap hari."),
                DokkaiParagraph("いつか字幕(じまく)なしで映画(えいが)を楽(たの)しめるようになりたいです。", "Suatu hari saya ingin bisa menikmati film tanpa subtitle.")
            )
        ),
        DokkaiStory(
            id = "DK-N4-04",
            title = "週末の小さな旅行",
            level = "N4",
            genre = "Perjalanan",
            description = "Perjalanan singkat ke pantai bersama teman.",
            paragraphs = listOf(
                DokkaiParagraph("先週(せんしゅう)、友達(ともだち)と海(うみ)へ行(い)くことにしました。", "Minggu lalu saya memutuskan pergi ke pantai bersama teman."),
                DokkaiParagraph("朝(あさ)早(はや)く出発(しゅっぱつ)したので、道(みち)はあまり混(こ)んでいませんでした。", "Karena berangkat pagi-pagi, jalan tidak terlalu ramai."),
                DokkaiParagraph("海(うみ)で写真(しゃしん)を撮(と)ったり、おいしい魚(さかな)を食(た)べたりしました。", "Di pantai kami berfoto dan makan ikan yang enak."),
                DokkaiParagraph("短(みじか)い旅行(りょこう)でしたが、とてもいい思(おも)い出(で)になりました。", "Walaupun perjalanannya singkat, itu menjadi kenangan yang sangat menyenangkan.")
            )
        ),
        DokkaiStory(
            id = "DK-N4-05",
            title = "雨の日の約束",
            level = "N4",
            genre = "Persahabatan",
            description = "Mengubah rencana saat cuaca tidak mendukung.",
            paragraphs = listOf(
                DokkaiParagraph("友達(ともだち)と公園(こうえん)で会(あ)う約束(やくそく)をしていました。", "Saya sudah berjanji bertemu teman di taman."),
                DokkaiParagraph("ところが、出(で)かける前(まえ)に雨(あめ)が降(ふ)り始(はじ)めました。", "Namun, hujan mulai turun sebelum kami berangkat."),
                DokkaiParagraph("友達(ともだち)に連絡(れんらく)して、駅(えき)の近(ちか)くにある喫茶店(きっさてん)で会(あ)うことにしました。", "Saya menghubungi teman dan kami memutuskan bertemu di kafe dekat stasiun."),
                DokkaiParagraph("予定(よてい)は変(か)わりましたが、ゆっくり話(はな)せてよかったです。", "Rencananya berubah, tetapi senang karena kami bisa mengobrol santai.")
            )
        )
    )
}
