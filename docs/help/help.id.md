# Traditional T9

Panduan ini menjelaskan cara mengatur dan menggunakan Traditional T9 dalam berbagai situasi. Untuk petunjuk pemasangan dan informasi tentang versi "lite" dan "full", lihat [Panduan Pemasangan](https://github.com/sspanak/tt9/blob/master/docs/installation.md) di GitHub. [Halaman repositori utama](https://github.com/sspanak/tt9) memuat kode sumber, panduan pengembang, kebijakan privasi, dan dokumentasi tambahan.

## Pengaturan Awal

Setelah memasang aplikasi, aktifkan Traditional T9 sebagai papan ketik Android. Ketuk ikon aplikasi. Jika masih ada langkah yang perlu dilakukan, semua pilihan selain Penyiapan Awal akan dinonaktifkan dan muncul tulisan "TT9 nonaktif". Buka Penyiapan Awal dan aktifkan papan ketik.

_Jika ikon belum muncul setelah pemasangan, mulai ulang ponsel. Android mungkin menunda pembaruan daftar aplikasi baru untuk menghemat baterai._

### Menggunakan ponsel dengan layar sentuh saja

Pada perangkat layar sentuh, sangat disarankan untuk mematikan pemeriksa ejaan sistem. Jika aktif, fitur ini dapat memberi garis bawah merah pada sebagian atau semua kata yang diketik.

Pemeriksa ejaan juga dapat menampilkan dialog "Tambahkan Kata" yang membingungkan. Dialog tersebut menambahkan kata ke kamus papan ketik bawaan sistem (biasanya Gboard), bukan ke kamus Traditional T9.

Untuk menghindarinya, matikan pemeriksa ejaan sistem. Jika langkah ini diperlukan, pilihan "Pemeriksa Ejaan Sistem" pada layar Penyiapan Awal akan aktif. Ketuk untuk mematikan komponen sistem tersebut. Jika pilihannya tidak aktif, tidak ada yang perlu dilakukan.

Setelah menyelesaikan pengaturan awal, lihat [bagian Papan Ketik di Layar](#on-screen-keypad) untuk kiat lainnya.

### Mengaktifkan Mode Prediktif

Mode Prediktif membutuhkan kamus bahasa agar dapat menyarankan kata. Aktifkan bahasa dan muat kamusnya melalui Setelan TT9 → [Bahasa](#language-options). Jika Anda lupa memuat kamus, Traditional T9 akan melakukannya secara otomatis ketika Anda mulai mengetik. Lihat [penjelasan di bawah](#language-options).

#### Catatan untuk ponsel berkemampuan rendah

Pemuatan kamus dapat membebani ponsel berkemampuan rendah. Dalam versi "lite", Android dapat menghentikan prosesnya. Jika pemuatan berlangsung lebih dari 30 detik, sambungkan pengisi daya atau pastikan layar tetap menyala.

Anda juga dapat menggunakan versi "full" untuk menghindari masalah tersebut.

## Pengaturan

Di layar Setelan TT9, Anda dapat memilih bahasa pengetikan, mengatur tombol pintas, mengubah tampilan aplikasi, atau meningkatkan kompatibilitas dengan ponsel.

### Bagaimana cara membuka Setelan TT9?

#### Cara 1

Ketuk ikon aplikasi Traditional T9.

#### Cara 2 (layar sentuh)

- Ketuk bidang teks atau angka untuk memunculkan TT9.
- Gunakan tombol roda gigi di layar.

#### Cara 3 (papan ketik fisik)

- Mulailah mengetik dalam bidang teks atau angka untuk memunculkan TT9.
- Buka daftar perintah melalui tombol alat di layar atau tombol pintas yang ditetapkan [bawaan: tahan ✱].
- Tekan tombol 9.

### Menelusuri Pengaturan

Pada perangkat dengan papan tombol fisik, ada dua cara untuk menelusuri Setelan TT9:

1. Gunakan tombol Atas/Bawah untuk menggulir dan OK untuk membuka atau mengaktifkan pilihan.
2. Tekan tombol 1–9 untuk memilih pilihan yang sesuai, lalu tekan dua kali untuk membuka atau mengaktifkannya. Penekanan dua kali berfungsi dari posisi mana pun di layar: meskipun Anda berada di bagian atas, menekan tombol 3 dua kali akan mengaktifkan pilihan ketiga. Tombol 0 adalah pintasan untuk menggulir ke paling bawah, tetapi tidak membuka pilihan terakhir.

<a id="language-options"></a>
### Pilihan Bahasa

#### Memuat Kamus

Setelah mengaktifkan satu atau beberapa bahasa baru, muat kamusnya untuk Mode Prediktif. Kamus yang sudah dimuat akan tetap tersedia sampai Anda menggunakan salah satu pilihan penghapusan. Anda dapat mengaktifkan atau menonaktifkan bahasa tanpa harus memuat ulang kamus setiap kali. Cukup muat sekali pada penggunaan pertama.

Jika Anda ingin mulai memakai bahasa X, Anda dapat menonaktifkan bahasa lain, memuat hanya kamus X agar lebih cepat, lalu mengaktifkan kembali bahasa yang sebelumnya dipakai.

Perlu diketahui bahwa memuat ulang kamus akan mengembalikan tingkat popularitas saran ke nilai bawaan. Biasanya urutan saran hampir tidak berubah, kecuali jika Anda sering menggunakan kata-kata yang jarang dipakai.

#### Pemuatan Kamus Otomatis

Jika Anda melewatkan atau lupa memuat kamus dari Setelan TT9, kamus akan dimuat otomatis ketika Anda membuka aplikasi tempat mengetik dan beralih ke Mode Prediktif. Anda akan diminta menunggu hingga proses selesai, lalu dapat langsung mengetik.

#### Menghapus Kamus

Jika Anda tidak lagi memakai bahasa X atau Y, nonaktifkan bahasa tersebut dan gunakan "Hapus yang Tidak Dipilih" untuk mengosongkan ruang penyimpanan.

Untuk menghapus semuanya tanpa memedulikan bahasa yang dipilih, gunakan "Hapus Semua".

Dalam kedua kasus, kata-kata yang Anda tambahkan sendiri akan disimpan dan dipulihkan saat kamus terkait dimuat kembali.

#### Kata yang Ditambahkan

Pilihan "Ekspor" membuat berkas CSV berisi semua kata yang ditambahkan untuk semua bahasa. Anda dapat membantu menyempurnakan Traditional T9 dengan membagikan kata-kata tersebut melalui [isu baru](https://github.com/sspanak/tt9/issues) atau [pull request](https://github.com/sspanak/tt9/pulls) di GitHub. Setelah ditinjau dan disetujui, kata-kata itu akan dimasukkan ke versi berikutnya.

Dengan "Impor", Anda dapat mengimpor CSV yang pernah diekspor. Ada beberapa batasan:

- Hanya kata yang terdiri atas huruf yang dapat diimpor. Apostrof, tanda hubung, tanda baca lain, dan karakter khusus tidak diperbolehkan.
- Emoji tidak diperbolehkan.
- Satu berkas CSV dapat berisi paling banyak 250 kata.
- Anda dapat mengimpor hingga 1.000 kata, yaitu paling banyak empat berkas berisi masing-masing 250 kata. Setelah batas itu, Anda tetap dapat menambahkan kata saat mengetik.

Gunakan "Hapus" untuk mencari dan menghapus kata yang salah eja atau tidak Anda inginkan di kamus.

## Tombol Pintas Fisik

Semua tombol pintas dapat diubah atau dinonaktifkan melalui Setelan TT9 → Keypad → Pilih Pintasan Tombol.

### Tombol Pengetikan

#### Tombol Saran Sebelumnya (bawaan: D-pad Kiri):

Memilih saran kata atau huruf sebelumnya.

#### Tombol Saran Berikutnya (bawaan: D-pad Kanan):

Memilih saran kata atau huruf berikutnya.

<a id="filter-suggestions-key-default-d-pad-up"></a>
#### Tombol Filter Saran (bawaan: D-pad Atas):

_Hanya dalam Mode Prediktif._

- **Sekali tekan:** Menyaring daftar saran dengan menyingkirkan kata-kata yang dimulai dengan teks saat ini, baik teks tersebut sudah menjadi kata lengkap maupun belum. Misalnya, ketik "remin", lalu tekan Filter. Kata seperti "remin", "remind", "reminds", "reminded", dan "reminding" akan disingkirkan.
- **Dua kali tekan:** Memperluas filter hingga mencakup seluruh saran. Setelah mengetik "remin", penekanan pertama menyaring "remin"; penekanan kedua memperluas filter menjadi "remind". Anda dapat terus memperluas filter sampai mencapai kata terpanjang dalam kamus.

Penyaringan juga berguna untuk mengetik kata yang tidak dikenal. Misalnya Anda ingin mengetik "Anakin", yang tidak ada dalam kamus. Mulailah dengan "A", lalu tekan Filter untuk menyembunyikan "B" dan "C". Tekan tombol 6. Karena filter aktif, selain kata-kata kamus, akan muncul semua kombinasi untuk 1+6: "A..." + "m", "n", "o". Pilih "n" dan tekan Filter untuk memastikan pilihan serta menghasilkan "An". Menekan tombol 2 kemudian menampilkan "An..." + "a", "b", "c". Pilih "a" dan lanjutkan sampai terbentuk "Anakin".

Saat penyaringan aktif, teks dasar menjadi tebal dan miring.

#### Tombol Hapus Filter (bawaan: D-pad Bawah):

_Hanya dalam Mode Prediktif._

Menghapus filter saran yang sedang diterapkan.

#### Tengah D-pad (OK atau ENTER):

- Jika saran ditampilkan, memasukkan saran yang sedang dipilih.
- Jika tidak, menjalankan tindakan bawaan aplikasi saat ini, misalnya mengirim pesan, membuka URL, atau membuat baris baru.

_**Catatan:** Untuk mengirim pesan dengan OK di aplikasi percakapan, buka Setelan TT9 → Keypad, gulir ke bagian "Kompatibilitas", lalu aktifkan "Kirim dengan OK di Aplikasi Chat"._

#### Tombol 0:

- **Dalam mode 123:**
  - **Tekan:** memasukkan "0".
  - **Tahan:** memasukkan karakter khusus atau matematika.
- **Dalam mode ABC:**
  - **Tekan:** memasukkan spasi, baris baru, atau karakter khusus/matematika.
  - **Tahan:** memasukkan "0".
- **Dalam Mode Prediktif:**
  - **Tekan:** memasukkan spasi, baris baru, atau karakter khusus/matematika.
  - **Tekan dua kali:** memasukkan karakter yang ditetapkan dalam pengaturan Mode Prediktif (bawaan: ".").
  - **Tahan:** memasukkan "0".
- **Dalam mode Cheonjiin (bahasa Korea):**
  - **Tekan:** memasukkan "ㅇ" dan "ㅁ".
  - **Tahan:** memasukkan spasi, baris baru, 0, atau karakter khusus/matematika.

#### Tombol 1:

- **Dalam mode 123:**
  - **Tekan:** memasukkan "1".
  - **Tahan:** memasukkan karakter kalimat.
- **Dalam mode ABC:**
  - **Tekan:** memasukkan karakter kalimat.
  - **Tahan:** memasukkan "1".
- **Dalam Mode Prediktif:**
  - **Tekan:** memasukkan tanda baca dan karakter kalimat.
  - **Tekan beberapa kali:** memasukkan emoji.
  - **Tahan:** memasukkan "1".
- **Dalam mode Cheonjiin (bahasa Korea):**
  - **Tekan:** memasukkan vokal "ㅣ".
  - **Tahan:** memasukkan tanda baca dan karakter kalimat.
  - **Tahan, lalu tekan:** memasukkan emoji.

#### Tombol 2–9:

- **Dalam mode 123:** memasukkan angka terkait.
- **Dalam mode ABC dan Prediktif:** memasukkan huruf; tahan untuk memasukkan angka terkait.

### Tombol Fungsi

<a id="add-word-key"></a>
#### Tombol Tambahkan Kata:

Tambahkan kata di bawah kursor teks ke kamus untuk bahasa saat ini.

<a id="edit-word-key"></a>
#### Tombol Edit Kata:

Mengedit kata pada posisi kursor teks. Dalam mode edit, Anda dapat:

- **Menekan tombol 1–9:** mengganti huruf yang sedang dipilih dengan huruf lain.
- **Menekan dan menahan tombol Kiri/Kanan:** berpindah ke huruf sebelumnya/berikutnya.
- **Menekan OK:** melanjutkan ke huruf berikutnya. Setelah huruf terakhir, pengeditan selesai, kata disimpan, dan spasi ditambahkan otomatis jika pengaturan terkait diaktifkan.
- **Menekan Backspace:** menghapus huruf saat ini.
- **Menekan Filter:** menggandakan huruf saat ini. Misalnya, "a" menjadi "aa".
- **Menekan tombol 0:** menyelesaikan pengeditan dan menyimpan kata.

**Perangkat layar sentuh:**

- **Ketuk huruf dalam daftar saran:** sama seperti memilih huruf lalu menekan OK.
- **Ketuk dan tahan huruf terakhir suatu kata:** memilih huruf, menyelesaikan pengeditan, tetapi tidak menambahkan spasi secara otomatis.

Mode edit juga dapat digunakan untuk mengetik kata baru. Misalnya, untuk mengetik "Anakin" yang tidak ada di kamus, tekan tombol 2-6-2-5-4-6. Hasilnya adalah kata tak bermakna yang dapat Anda ubah menjadi "Anakin" dengan mengganti huruf-hurufnya.

#### Tombol Backspace (Back, Del, atau Backspace):

Menghapus teks.

Jika ponsel Anda memiliki tombol "Del" atau "Clear" tersendiri, Anda tidak perlu mengatur apa pun, kecuali jika Anda juga ingin tombol lain menjadi Backspace. Dalam hal ini, pilihan kosong "--" akan otomatis dipilih.

Pada ponsel dengan tombol gabungan "Hapus"/"Back", tombol tersebut dipilih secara otomatis. Namun, Anda dapat menetapkan fungsi Backspace ke tombol lain sehingga "Back" hanya digunakan untuk kembali.

_**Catatan:** Menggunakan "Back" sebagai Backspace tidak berfungsi di semua aplikasi, terutama Firefox, Spotify, dan Termux. Aplikasi tersebut dapat mengambil alih tombol dan menentukan fungsinya sendiri. Hal ini tidak dapat diatasi karena "Back" memiliki peran khusus di Android dan penggunaannya dibatasi sistem._

_**Catatan 2:** Pada beberapa perangkat, menekan dan menahan tombol "Back" akan selalu memicu tindakan sistem default (yaitu, menampilkan daftar aplikasi yang sedang berjalan)._

_Dalam situasi tersebut, tetapkan tombol lain (semua tombol lain dapat digunakan) atau gunakan Backspace di layar._

<a id="next-input-mode-key-default-press-"></a>
#### Tombol Mode Input Berikutnya (bawaan: tekan #):

Beralih antar-mode input: abc → Prediktif → 123.

_Mode Prediktif tidak tersedia pada bidang kata sandi._

_Pada bidang yang hanya menerima angka, mode tidak dapat diubah. Tombol kembali ke fungsi bawaannya, yaitu memasukkan "#"._

<a id="clipboard-tools-key"></a>
#### Tombol Alat Papan Klip:

Menampilkan panel alat papan klip untuk memilih, memotong, menyalin, dan menempelkan teks. Tutup panel dengan menekan "✱" lagi atau, di sebagian besar aplikasi, menekan tombol Back. Lihat [rincian di bawah](#clipboard-tools).

#### Tombol Sembunyikan Papan Ketik:

Menyembunyikan papan ketik. Untuk menampilkannya kembali, mulailah mengetik atau ketuk bidang teks atau angka.

<a id="next-language-key-default-hold-"></a>
#### Tombol Bahasa Berikutnya (bawaan: tahan #):

Mengubah bahasa pengetikan jika beberapa bahasa diaktifkan dalam Setelan TT9.

<a id="select-keyboard-key"></a>
#### Tombol Pilih Papan Ketik:

Membuka dialog penggantian papan ketik Android untuk memilih di antara semua papan ketik yang terpasang.

#### Tombol Shift (bawaan: tekan ✱):

- **Saat mengetik teks:** beralih antara huruf besar dan kecil.
- **Saat mengetik karakter khusus dengan tombol 0:** menampilkan kelompok karakter berikutnya.

#### Tombol Tampilkan Emoji:

Menampilkan panel emoji. Untuk melihat lebih banyak emoji, tekan tombol 1 beberapa kali. Dalam versi Premium, cukup pilih kategori emoji yang ditampilkan.

<a id="show-settings-key"></a>
#### Tombol Tampilkan Setelan:

Membuka layar Setelan TT9 untuk memilih bahasa, mengatur tombol pintas, mengubah tampilan, atau meningkatkan kompatibilitas dengan ponsel.

#### Tombol Alihkan Mode Prediktif:

Beralih antara Mode Prediktif dan ABC; sama dengan mengaktifkan atau menonaktifkan Mode Prediktif.

<a id="undo-key"></a>
#### Tombol Urungkan:

Membatalkan tindakan terakhir, seperti Ctrl+Z di komputer atau Cmd+Z di Mac.

_Riwayat pembatalan dikelola oleh aplikasi lain, bukan Traditional T9. Karena itu, Urungkan mungkin tidak tersedia di setiap aplikasi._

<a id="redo-key"></a>
#### Tombol Ulangi:

Mengulangi tindakan yang terakhir dibatalkan, seperti Ctrl+Y atau Ctrl+Shift+Z di komputer atau Cmd+Y di Mac.

_Seperti Urungkan, perintah Ulangi mungkin tidak tersedia di setiap aplikasi._

<a id="voice-input-key"></a>
#### Tombol Input Suara:

Mengaktifkan input suara pada ponsel yang mendukungnya. Lihat [penjelasan di bawah](#voice-input).

#### Tombol Daftar Perintah / Palet Perintah (bawaan: tahan ✱):

Menampilkan daftar semua perintah atau fungsi.

Banyak ponsel hanya memiliki dua atau tiga tombol "bebas" untuk dijadikan pintasan, sedangkan Traditional T9 mempunyai lebih banyak fungsi. Palet Perintah memungkinkan Anda menjalankan fungsi tambahan dengan kombinasi tombol:

- **Tambahkan Kata (kombinasi bawaan: tahan ✱, tombol 1):** sama seperti [Tambahkan Kata](#add-word-key).
- **Edit Kata (tahan ✱, tombol 2):** sama seperti [Edit Kata](#edit-word-key).
- **Input Suara (tahan ✱, tombol 3):** sama seperti [Input Suara](#voice-input-key).
- **Urungkan (tahan ✱, tombol 4):** sama seperti [Urungkan](#undo-key).
- **Alat Papan Klip (tahan ✱, tombol 5):** sama seperti [Alat Papan Klip](#clipboard-tools-key).
- **Ulangi (tahan ✱, tombol 6):** sama seperti [Ulangi](#redo-key).
- **Pilih Papan Ketik Lain (tahan ✱, tombol 8):** sama seperti [Pilih Papan Ketik](#select-keyboard-key).
- **Tampilkan Setelan (tahan ✱, tombol 9):** sama seperti [Tampilkan Setelan](#show-settings-key).

_Tombol ini tidak melakukan apa-apa jika Tata Letak di Layar menggunakan salah satu keypad virtual, karena semua tombol untuk semua fungsi sudah tersedia di layar._

<a id="on-screen-keypad"></a>
## Papan Ketik di Layar

Pada perangkat yang hanya memiliki layar sentuh, papan ketik di layar yang berfungsi penuh tersedia dan diaktifkan secara otomatis. Jika perangkat tidak terdeteksi memiliki layar sentuh, aktifkan secara manual melalui Setelan TT9 → Tampilan → Tata Letak di Layar dengan memilih "Keypad virtual (klasik)" atau "Keypad virtual (modern)".

Pada perangkat dengan layar sentuh sekaligus papan tombol fisik, tombol di layar dapat dinonaktifkan untuk menghemat ruang layar. Pengaturannya ada di Setelan TT9 → Tampilan.

Sebaiknya nonaktifkan juga pemetaan tombol "Back" menjadi "Backspace", yang hanya berguna dengan papan tombol fisik. Biasanya ini ditangani otomatis. Jika belum, buka Setelan TT9 → Keypad → Pilih Pintasan Tombol → Backspace lalu pilih "--".

### Tata Letak Klasik dan Modern

Ada dua tata letak papan ketik virtual: "Keypad virtual (klasik)" dan "Keypad virtual (modern)".

Klasik memiliki D-pad dengan tombol OK di tengah bagian atas, serta tombol angka di bawahnya, menyerupai ponsel awal tahun 2000-an. Tata letak ini cocok bagi yang menginginkan pengalaman klasik, perangkat berlayar kecil, dan pengguna dengan ibu jari besar. Pengguna aplikasi T9 lama seperti Old Keyboard atau Big Old Keyboard mungkin juga menyukainya.

Modern mempertahankan tampilan standar Android dengan 12 tombol untuk mengetik. Blok tombol angka (0–9) berada di tengah; tombol fungsi seperti Shift, Backspace, pengganti bahasa, dan OK (Enter) berada dalam kolom di kiri dan kanan.

<a id="virtual-keys-overview"></a>
### Gambaran Tombol Virtual

Papan ketik di layar bekerja seperti papan tombol fisik ponsel. Tombol yang hanya memiliki satu fungsi menampilkan label atau ikon di tengah. Jika ada fungsi tambahan saat ditahan, label atau ikon kedua muncul di sudut kanan atas.

#### Tombol 0–9

Tombol angka digunakan untuk mengetik kata dan angka. Tata letak Klasik juga mendukung gestur geser ke kiri dan kanan pada beberapa tombol. Jika tersedia, fungsi ini ditandai ikon di sudut kiri atau kanan bawah tombol.

Jika Anda memiliki Premium, gestur geser dapat disesuaikan atau dinonaktifkan dalam tata letak Klasik maupun Modern melalui Setelan TT9 → Keypad → Fungsi Tombol.

#### Tombol Teks Khusus ("!" dan "?")

Secara bawaan, tombol ini memasukkan tanda baca masing-masing. Dalam bidang angka atau nomor telepon, tombol mungkin memasukkan karakter alternatif seperti tanda bintang, tanda pagar, atau tanda desimal.

Jika Anda memiliki Premium, Anda dapat mengubah karakter bawaan dan menentukan tindakan geser ke atas, bawah, kiri, dan kanan melalui Setelan TT9 → Keypad → Fungsi Tombol.

<a id="input-mode-key"></a>
#### Tombol Mode Input

- **Tekan:** beralih antara abc → Prediktif → 123.
- **Tahan:** mengganti bahasa pengetikan jika beberapa bahasa diaktifkan.
- **Geser mendatar:** beralih ke papan ketik terakhir yang digunakan selain TT9.
- **Geser tegak:** membuka dialog penggantian papan ketik Android untuk memilih papan ketik terpasang.

Ikon bola dunia kecil muncul pada tombol setelah beberapa bahasa diaktifkan melalui Setelan TT9 → Bahasa. Ikon tersebut menandakan bahwa bahasa dapat diubah dengan menahan tombol.

_Dalam tata letak Klasik, tombol ini berada di kanan bawah._

_Dalam tata letak Modern, tombol ini berada di kiri bawah._

#### Backspace

Menekan tombol menghapus karakter. Jika Setelan TT9 → Keypad → Hapus Cepat aktif, geser ke belakang untuk menghapus kata sebelumnya.

#### Tombol Filter

- **Tekan:** menyaring daftar saran. Lihat [cara kerja penyaringan kata](#filter-suggestions-key-default-d-pad-up).
- **Tahan:** menghapus filter jika aktif.

_Tombol ini hanya tersedia dalam tata letak Modern, kedua dari atas._

_Penyaringan hanya tersedia dalam Mode Prediktif._

#### Tombol Alat Papan Klip / Input Suara

- **Tekan:** membuka pilihan salin, tempel, dan edit teks.
- **Tahan:** mengaktifkan Input Suara.

_Tombol ini hanya tersedia dalam tata letak Modern, ketiga dari atas._

#### Tombol OK

- **Tekan:** sama seperti menekan ENTER pada papan ketik lain.

Tata letak Klasik juga dapat mengaktifkan gestur melalui Setelan TT9 → Tampilan → Tombol.

- **Geser ke atas saat tidak ada saran:** memindahkan kursor ke atas (seperti D-pad Atas).
- **Geser ke bawah saat tidak ada saran:** memindahkan kursor ke bawah (seperti D-pad Bawah).
- **Geser ke atas saat ada saran:** menyaring daftar saran. Lihat [cara kerja penyaringan kata](#filter-suggestions-key-default-d-pad-up).
- **Geser ke bawah saat ada saran:** menghapus filter saran.

### Mengubah Ukuran Panel Saat Mengetik

Terkadang keypad virtual mengambil terlalu banyak ruang sehingga teks yang sedang diketik atau elemen aplikasi lain tidak terlihat. Untuk mengubah ukurannya, tahan dan seret tombol Setelan/Palet Perintah atau seret Bilah Status (tempat bahasa atau mode pengetikan ditampilkan). Jika tingginya menjadi terlalu kecil, tata letak otomatis berubah menjadi "Tombol fungsi" atau "Hanya daftar saran". Saat diperbesar lagi, tata letaknya kembali menjadi keypad virtual. Ketuk dua kali bilah status untuk langsung memperkecil atau memperbesar panel.

_Pengubahan ukuran dengan ketukan dua kali dinonaktifkan secara bawaan. Aktifkan melalui Setelan TT9 → Tampilan._

_Mengubah ukuran Traditional T9 juga mengubah ukuran aplikasi yang sedang terbuka. Kedua proses ini memerlukan banyak daya komputasi dan dapat menyebabkan layar berkedip atau tersendat, bahkan pada ponsel kelas atas._

### Mengubah Tinggi Tombol

Anda juga dapat mengubah tinggi tombol di layar melalui Setelan TT9 → Tampilan → Tinggi.

Nilai bawaan 100% menyeimbangkan ukuran tombol dan ruang layar. Jika jari Anda besar, coba tingkatkan sedikit; jika memakai TT9 di layar besar seperti tablet, Anda dapat menurunkannya.

_Jika ruang layar terbatas, TT9 akan mengabaikan pengaturan ini dan mengurangi tingginya secara otomatis agar aplikasi lain tetap mendapat cukup ruang._

<a id="clipboard-tools"></a>
## Alat Papan Klip

Panel Alat Papan Klip memungkinkan Anda memilih, memotong, menyalin, dan menempelkan teks seperti pada papan ketik komputer. Untuk keluar, tekan "✱", tombol Back (kecuali dalam peramban web, Spotify, dan beberapa aplikasi lain), atau tombol huruf pada papan ketik di layar.

Daftar perintah teks yang tersedia:

1. Memilih karakter sebelumnya (seperti Shift+Kiri pada papan ketik komputer).
2. Menghapus pilihan.
3. Memilih karakter berikutnya (seperti Shift+Kanan).
4. Memilih kata sebelumnya (seperti Ctrl+Shift+Kiri).
5. Memilih semua.
6. Memilih kata berikutnya (seperti Ctrl+Shift+Kanan).
7. Memotong.
8. Menyalin.
9. Menempelkan.

Agar pengeditan lebih mudah, tombol Backspace, spasi, dan OK juga tetap aktif.

<a id="voice-input"></a>
## Input Suara

Input Suara memungkinkan pengetikan melalui ucapan, seperti Gboard. Traditional T9 tidak mengenali ucapan sendiri; seperti papan ketik lainnya, aplikasi ini bergantung pada layanan input suara Android.

_Tombol Input Suara di layar disembunyikan pada perangkat yang tidak mendukung fitur ini._

### Perangkat dengan Layanan Google

Pada perangkat dengan Layanan Google, TT9 menggunakan infrastruktur Google untuk mengubah ucapan menjadi teks. Pada Android 12 atau sebelumnya, Anda harus terhubung ke Wi-Fi atau mengaktifkan data seluler. Pada Android 13 atau versi lebih baru, TT9 dapat mengenali ucapan secara daring maupun luring menggunakan paket bahasa perangkat. Untuk pemakaian luring, unduh semua bahasa yang diinginkan melalui Pengaturan Android → Sistem → Pengenalan di perangkat → Tambahkan bahasa.

_Paket bahasa untuk Google Voice, asisten suara lain, atau papan ketik lain belum tentu berfungsi dengan Traditional T9. Sebaiknya pasang paket umum melalui layar "Pengenalan di perangkat"._

### Perangkat tanpa Layanan Google

Untuk memakai pengenalan ucapan Google pada perangkat tanpa Layanan Google:

1. Pasang aplikasi Google:
   - **Android Go:** Google Go (_com.<wbr>google.<wbr>android.<wbr>apps.<wbr>searchlite_).
   - **Android standar:** aplikasi Google (_com.<wbr>google.<wbr>android.<wbr>googlequicksearchbox_).
2. Berikan izin mikrofon dan Internet secara manual kepada aplikasi Google atau Google Go.
3. Berikan izin mikrofon kepada TT9.

_Beberapa perangkat perlu dimulai ulang untuk menyelesaikan pengaturan, meskipun tidak memintanya._

### Alternatif Input Suara selain Google

TT9 mendukung metode input suara selain Google, seperti Futo Voice atau Sayboard. Jika beberapa metode tersedia, TT9 meminta Anda memilih salah satunya. Jika hanya satu metode non-Google yang terpasang, TT9 akan menggunakannya secara otomatis.

## Pemecahan Masalah

Untuk aplikasi atau perangkat tertentu, tersedia pilihan khusus agar Traditional T9 bekerja lebih baik. Pilihan tersebut berada di bagian "Kompatibilitas" pada akhir setiap layar pengaturan.

### Metode Pengguliran Saran Alternatif

_Di: Setelan TT9 → Tampilan._

Pada sebagian perangkat, Anda mungkin tidak dapat menggulir daftar saran hingga akhir dalam Mode Prediktif, atau perlu menggulir bolak-balik beberapa kali sampai saran terakhir muncul. Masalah ini terkadang terjadi pada Android 9 atau sebelumnya. Aktifkan pilihan ini jika Anda mengalaminya.

<a id="always-on-top"></a>
### Selalu di Atas

_Di: Setelan TT9 → Tampilan._

Pada beberapa ponsel, khususnya Sonim XP3plus (XP3900), Traditional T9 mungkin tidak muncul saat Anda mulai mengetik, tertutup sebagian oleh tombol lunak, atau dikelilingi bilah putih. Masalah dapat terjadi dalam satu aplikasi atau semua aplikasi. Untuk mencegahnya, aktifkan "Selalu di Depan".

### Ruang di Bawah (Orientasi Potret)

_Di: Setelan TT9 → Tampilan._

Pada perangkat Samsung dengan Android 15 atau versi lebih baru, Traditional T9 dapat muncul terlalu rendah. Bilah Navigasi sistem lalu menutupi baris tombol terakhir sehingga tombol tidak dapat digunakan. Mencoba memasukkan spasi, menekan OK, atau mengubah mode input malah menutup papan ketik. Naikkan "Ruang di Bawah (Potret)" menjadi 48dp untuk mengatasinya.

Sebaliknya, jika ada ruang kosong yang tidak diperlukan di bawah blok tombol, turunkan "Ruang di Bawah (Potret)" menjadi 0dp.

_Lihat [isu #950](https://github.com/sspanak/tt9/issues/950) untuk penjelasan lebih lanjut._

_Sangat jarang, perangkat selain Samsung dapat mengalami masalah yang sama. Lihat [#755](https://github.com/sspanak/tt9/issues/755)._

### Perlindungan dari Pengulangan Tombol

_Di: Setelan TT9 → Keypad._

Ponsel CAT S22 Flip dan Qin F21 dikenal memiliki papan tombol yang cepat aus sehingga satu penekanan dapat terdaftar beberapa kali. Anda mungkin menyadarinya saat mengetik atau menelusuri menu ponsel.

Pengaturan yang disarankan untuk CAT ialah 50–75 ms. Untuk Qin F21, coba 20–30 ms. Jika masalah berlanjut, naikkan sedikit nilainya, tetapi usahakan tetap serendah mungkin.

_**Catatan:** Semakin tinggi nilainya, semakin lambat Anda harus mengetik. TT9 akan mengabaikan penekanan yang sangat cepat._

_**Catatan 2:** Ponsel Qin juga mungkin gagal mendeteksi penekanan lama. Sayangnya, hal ini tidak dapat diatasi._

### Tampilkan Teks yang Sedang Disusun

_Di: Setelan TT9 → Keypad._

Jika Anda kesulitan mengetik dalam Deezer atau Smouldering Durtles karena saran menghilang terlalu cepat, nonaktifkan "Tampilkan Teks Saat Mengetik". Kata yang sedang diketik akan disembunyikan hingga Anda menekan OK atau Spasi, atau mengetuk daftar saran.

Masalah tersebut terjadi karena Deezer dan Smouldering Durtles terkadang mengubah teks yang Anda ketik sehingga mengganggu TT9.

### Panel stiker dan emoji Telegram/Snapchat tidak terbuka

Ini terjadi saat memakai salah satu tata letak berukuran kecil. Saat ini belum ada perbaikan permanen, tetapi Anda dapat mencoba langkah berikut:

- Buka Setelan TT9 → Tampilan dan pilih "Keypad virtual (modern)" pada Tata Letak di Layar.
- Kembali ke percakapan dan ketuk tombol emoji atau stiker. Panel akan muncul.
- Anda dapat kembali ke pengaturan dan menonaktifkan papan tombol di layar. Panel emoji dan stiker akan tetap tersedia sampai aplikasi atau ponsel dimulai ulang.

### Traditional T9 tidak langsung muncul di beberapa aplikasi (hanya ponsel tanpa layar sentuh)

Jika Anda sudah membuka aplikasi tempat mengetik tetapi TT9 tidak muncul otomatis, mulailah mengetik. Menekan tombol pintas untuk mengganti [mode input](#next-input-mode-key-default-press-) atau [bahasa](#next-language-key-default-hold-) juga dapat memunculkannya. Jika TT9 tetap tidak terlihat, aktifkan [Selalu di Depan](#always-on-top).

**Penjelasan lebih lanjut.** Android terutama dirancang untuk perangkat layar sentuh, sehingga mengharapkan Anda menyentuh bidang teks atau angka sebelum menampilkan papan ketik. TT9 sebenarnya dapat dimunculkan tanpa tindakan itu, tetapi Android kadang lupa menyembunyikannya pada saat yang tepat, misalnya setelah Anda memanggil nomor telepon atau mengirim pencarian. Karena itu, cukup tekan sebuah tombol untuk "menyentuh" layar, lalu lanjutkan mengetik.

### Pada Qin F21 Pro, menahan tombol 2 atau 8 mengubah volume alih-alih memasukkan angka

Buka Setelan TT9 → Tampilan dan aktifkan "Ikon Status". TT9 seharusnya mendeteksi Qin F21 dan mengaktifkan pengaturan tersebut otomatis. Namun, jika deteksi gagal atau ikon pernah Anda matikan, aktifkan ikon agar semua tombol bekerja dengan benar.

**Penjelasan lebih lanjut.** Qin F21 Pro (dan mungkin F22) memiliki aplikasi tombol pintas yang dapat menetapkan fungsi Volume Naik dan Turun pada tombol angka. Pengelolanya aktif secara bawaan: menahan 2 menaikkan volume, sedangkan menahan 8 menurunkannya. Jika tidak ada ikon status, pengelola menganggap papan ketik tidak aktif lalu mengubah volume, bukannya membiarkan TT9 memasukkan angka. Mengaktifkan ikon melewati pengelola tombol pintas tersebut.

### Masalah umum pada ponsel Xiaomi

Xiaomi menambahkan beberapa izin nonstandar yang dapat menghalangi papan ketik virtual Traditional T9. Khususnya, tombol "Tampilkan Setelan" dan "Tambahkan Kata" mungkin tidak berfungsi. Untuk memperbaikinya, berikan izin "Display pop-up window" dan "Display pop-up window while running in the background" kepada TT9 melalui pengaturan ponsel. [Panduan untuk aplikasi lain ini](https://parental-control.flashget.com/how-to-enable-display-pop-up-windows-while-running-in-the-background-on-flashget-kids-on-xiaomi) menjelaskan caranya.

_Masalah pada Xiaomi dibahas dalam [isu GitHub ini](https://github.com/sspanak/tt9/issues/490)._

### Input Suara membutuhkan waktu sangat lama untuk berhenti

Ini adalah [masalah yang diketahui](https://issuetracker.google.com/issues/158198432) pada Android 10 dan tidak pernah diperbaiki Google. TT9 tidak dapat mengatasinya. Untuk menghentikan Input Suara, diamlah selama beberapa detik. Android otomatis mematikan mikrofon ketika tidak mendeteksi ucapan.

### Aplikasi bank saya tidak menerima Traditional T9

Ini bukan masalah pada TT9. Bank sering membatasi papan ketik nonstandar atau sumber terbuka karena menganggapnya berpotensi tidak aman. Sebagian bahkan menyediakan papan ketik sendiri dan memblokir Gboard. Dalam hal ini, Anda harus beralih ke papan ketik asli perangkat.

### Getaran tidak berfungsi (hanya perangkat layar sentuh)

Penghematan baterai, optimasi, dan mode "Jangan Ganggu" dapat mencegah getaran. Periksa apakah salah satunya aktif dalam pengaturan sistem. Beberapa perangkat memungkinkan pengaturan optimasi baterai per aplikasi melalui Pengaturan Sistem → Aplikasi. Jika tersedia, matikan optimasi untuk TT9.

Getaran juga mungkin dinonaktifkan pada tingkat sistem. Cari pilihan "getar saat disentuh" atau "getar saat tombol ditekan" dalam Pengaturan Sistem → Aksesibilitas dan aktifkan. Perangkat Xiaomi dan OnePlus menyediakan kontrol getaran yang lebih terperinci; pastikan semua pengaturan terkait aktif.

Pada beberapa perangkat, getaran tetap tidak dapat diandalkan. Memperbaikinya memerlukan izin dan akses tambahan ke fungsi perangkat. Namun, TT9 mengutamakan privasi dan tidak akan meminta akses tersebut.

## Pertanyaan Umum

### Mengapa Anda tidak menambahkan bahasa X?

Saya ingin sekali, tetapi membutuhkan bantuan Anda. Tidak mungkin saya sendiri mendukung lebih dari 40 bahasa. Karena tidak berbicara bahasa Anda, sulit bagi saya menemukan sumber daring yang tepercaya. Di sinilah penutur asli seperti Anda dapat membantu. Bahkan, lebih dari 90% bahasa yang ada ditambahkan oleh atau dengan bantuan pengguna yang antusias.

Untuk menambahkan bahasa baru, saya membutuhkan daftar kata yang ejaannya sudah diperiksa, sebaiknya dari sumber resmi atau akademis (misalnya kamus besar bahasa tersebut). Daftar seperti ini menghasilkan saran pengetikan terbaik.

Jika kamus semacam itu tidak ada, Anda dapat memberikan daftar kata apa pun yang dapat diunduh secara bebas. Ukuran idealnya 300–500 ribu kata. Namun, bahasa dengan banyak bentuk infleksi (perubahan menurut waktu, gender, atau jumlah) mungkin membutuhkan sekitar satu juta kata.

### Ada kata yang salah eja atau tidak ada dalam bahasa XYZ. Mengapa tidak Anda perbaiki?

Seperti dijelaskan sebelumnya, saya tidak berbicara bahasa Anda, sehingga mungkin tidak mengetahui kesalahan tersebut. Dengan bantuan Anda, kita dapat memperbaiki kamus untuk semua orang.

### Bisakah Anda menambahkan fitur X?

Tidak.

Seperti yang pernah dikatakan Henry Ford, pelanggan boleh memilih warna apa pun asalkan hitam.

Setiap orang memiliki selera sendiri. Ada yang ingin tombol lebih besar, susunan berbeda, pintasan untuk mengetik ".com", atau pengalaman seperti ponsel dan papan ketik lama mereka. Namun, saya mengerjakan proyek ini secara sukarela pada waktu luang. Tidak mungkin memenuhi ribuan permintaan berbeda, apalagi sebagian saling bertentangan.

### Bisakah dibuat lebih mirip perangkat favorit saya (misalnya Sony Ericsson, Xperia, Nokia C2, Samsung) atau aplikasi papan ketik favorit saya?

Tidak.

Traditional T9 bukan pengganti atau tiruan aplikasi lain. Desainnya sendiri terutama terinspirasi Nokia 3310 dan 6303i. Walaupun menghadirkan nuansa ponsel klasik, pengalaman yang diberikan tidak akan meniru perangkat tertentu secara persis.

### Anda seharusnya meniru TouchPal; itu papan ketik terbaik!

Tidak. Lihat jawaban sebelumnya.

TouchPal merupakan papan ketik yang cepat dan responsif dengan banyak tema, penyesuaian, serta dukungan multibahasa. Aplikasi ini populer sekitar tahun 2015 ketika pesaingnya masih sedikit. Namun, TouchPal bukan papan ketik T9 yang sesungguhnya: tata letak 12 tombol hanya tersedia dalam beberapa bahasa dan dirancang khusus untuk layar sentuh.

Seiring waktu, fokusnya bergeser dari hal terpenting, yaitu mengetik. Iklan ditambahkan, permintaan izin semakin agresif, dan data sensitif pengguna mulai dikumpulkan. Akhirnya aplikasi tersebut dihapus dari Play Store.

Sebaliknya, [filosofi TT9](https://github.com/sspanak/tt9/?tab=readme-ov-file#-philosophy) berlandaskan prinsip sumber terbuka. Kode sumber dan kamusnya tersedia untuk umum dan dapat diperiksa. Privasi pengguna dilindungi sejak perancangan. Komunitas telah membantu memperbaiki bug, menambahkan bahasa, dan menerjemahkan aplikasi. Pengguna juga bebas membuat versi modifikasi sendiri.

TT9 tidak menyediakan penyesuaian bentuk tombol, tetapi menawarkan tata letak yang bersih dan mudah dibaca untuk mengetik secara efisien. Tampilannya tidak meniru TouchPal, tetapi TT9 bekerja pada ponsel Android 16 modern, perangkat bernuansa nostalgia dengan papan tombol fisik seperti Qin F21, Cat S22 Flip, Sonim XP3800, bahkan kendali jarak jauh TV.

Jika Anda tidak setuju atau ingin menyampaikan pendapat, ikuti [diskusi terbuka](https://github.com/sspanak/tt9/issues/647) di GitHub. Hormati peserta lain; tulisan yang menyebarkan kebencian tidak akan ditoleransi.

### Android memperingatkan bahwa papan ketik dapat mengumpulkan data pribadi, termasuk nomor kartu kredit dan kata sandi

Itu adalah peringatan standar Android ketika Anda memasang dan mengaktifkan papan ketik apa pun, bukan hanya Traditional T9. Semua yang Anda ketik tetap berada di perangkat. Mesin pengetikannya sepenuhnya bersumber terbuka, sehingga Anda dapat memeriksa kodenya di GitHub dan memastikan privasi Anda terlindungi.

_Jika masih khawatir, lihat Kebijakan Privasi aplikasi._

### Saya membutuhkan tata letak QWERTY (hanya perangkat layar sentuh)

Traditional T9 adalah papan ketik T9 dan tidak menyediakan tata letak seperti QWERTY.

Jika Anda masih belajar menggunakan T9 dan sesekali perlu beralih, atau merasa lebih mudah mengetik kata baru dengan QWERTY, geser tombol Mode Input ke atas untuk beralih ke papan ketik lain. Lihat [gambaran tombol virtual](#virtual-keys-overview).

Sebagian besar papan ketik lain memungkinkan Anda kembali ke Traditional T9 dengan menahan spasi atau tombol "ganti bahasa". Lihat petunjuk papan ketik terkait.

### Saya tidak dapat mengganti bahasa pada ponsel layar sentuh

Pertama, pastikan semua bahasa yang diinginkan telah diaktifkan melalui Setelan TT9 → Bahasa. Kemudian tahan [tombol Mode Input](#input-mode-key) untuk mengganti bahasa.

### Bagaimana cara mengetik bentuk singkat serta kata dengan apostrof atau tanda hubung?

Tekan **1** pada posisi apostrof atau tanda hubung. Meskipun beberapa tanda baca disarankan, Anda tidak perlu memilihnya secara manual. Tanda yang paling sesuai dimasukkan otomatis setelah Anda mengetik huruf berikutnya atau spasi.

Berikut contoh praktis.

#### Bahasa Inggris

Bentuk singkat tersedia sebagai "kata" terpisah sehingga dapat digabungkan dengan kata lain secara bebas.

- **Apostrof:** I'll → 4155, yaitu 4 (I) + 155 ('ll).
- **Tanda hubung:** check-in → 24325146, yaitu 24325 (check) + 146 (-in).
- **Beberapa apostrof:** rock'n'roll → 7625 (rock) + 161 ('n') + 7655 (roll).
- **Bentuk negatif (selalu berupa kata utuh):**
  - can't → 22618.
  - don't → 46618.
  - dan seterusnya.

#### Bahasa Belanda

Semua bentuk singkat bahasa Belanda juga dapat digabungkan dengan kata lain. Tanda baca dapat muncul di awal, akhir, atau keduanya.

- ’s-Hertogenbosch → 171 ('s-) + 4372643626724 (Hertogenbosch).

#### Bahasa lain dengan alfabet Latin

Dengan cara serupa, Anda dapat mengetik bentuk singkat dan frasa rumit dalam bahasa Prancis, Italia, dan bahasa lain yang memakai alfabet Latin.

- **Italia:** dov'è → 3681 (dov') + 3 (è).
- **Prancis, apostrof:** j'ai → 51 (j') + 24 (ai).
- **Prancis, frasa rumit:** qu'est-ce que c'est → 781 (qu') + 378123 (est-ce) + 783 (que) + 21378 (c'est).
- **Turki:** Antalya'da → 2682592 (Antalya) + 132 ('da).

#### Kata utuh (Ukraina dan Ibrani)

Dalam bahasa Ukraina dan Ibrani, apostrof selalu menjadi bagian dari kata.

- **Ukraina:** пам'ять → 525196.
- **Ibrani:** צ'ארלס → 813759.

#### Situs web

Ekstensi domain terpopuler tersedia sebagai "kata" tersendiri dalam bahasa beralfabet Latin, sehingga alamat situs dapat diketik dengan cepat.

- google.com → 466453 (google) + 1266 (.com).
