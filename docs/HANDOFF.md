# 引き継ぎ（今の状態。2026-11-23）

## 目的
pixwall の Android 版（壁紙）と Wear OS 版（時計の文字盤）の作業を進める。スマホから時計へ GIF を送る機能は、2026-11-23 に to-fu のエミュレーターの組で届くのを確かめた。

## できたこと（android ブランチ）
- 68931d0: Android で再起動の直後に画像が読めなくても、黒いまま残さず読み直す。2026-11-20 に Pixel 3 を 3 回再起動して確かめ、SPEC を【確定】にした
- 2026-11-20: 選んだ画像をアプリの中（`files/images/`）に写して持つようにした（本人の案）。壁紙・見本・時計へ送るのは写しを読む。元が消えると設定画面に警告が出る。Pixel 3 で、選ぶ・元を消す・再起動・前の版からの移り方を確かめ、SPEC を【確定】にした
- 8fc9f89: スマホの設定画面から、GIF を時計へ送る（Data Layer）。2026-11-23 に届くのを確かめ、SPEC を【確定】にした（手順は `docs/android-trial.md`）
- a733226: 「自由に置く」の形を本人が了承したことを記録した
- 2026-11-20: 設定画面のつながったトグルの文字は、入りきらないときは縮めて中央に収めるようにした（Pixel 3 の文字 2.0 倍で確かめた）。push は本人の了承を得て行う
- to-fu で、スマホのエミュレーター（pixwall_phone15）と時計のエミュレーター（pixwall_watch）を組にした。スマホに「Sent.」と出るところまでは確かめた

## 残っていること
- 「自由に置く」を端末と Wear OS のエミュレーターで確かめる。時計の実機で GIF のコマの間合いを見る。設定画面のプレビューを実機で見る（Pixel 3 は検証用で、自由に使ってよい）

## 次のセッションが最初にやること
1. phase-board の確認一覧を見て、本人の返事が来ているものがあるか確かめる
2. 残りの「自由に置く」の確かめ・時計の実機での確かめを、本人と相談して進める。to-fu のエミュレーターで時計へ送り直すときは、`docs/android-trial.md` の「時計へ送る」の手順（組が切れていたら reverse を張り直す）

## 本人の判断待ち（phase-board の check に記録済み）
- なし（2026-11-23 時点）

## 触ってはいけないもの・注意
- Pixel 3: 本人はもう自分の端末として使っておらず、検証用。設定の変更・再起動は自由にしてよい（ロックをかけず有線でつないでいれば、再起動しても adb が戻る）。`am force-stop xyz.mooma0750.pixwall` は壁紙を外すので使わない。今は試しの GIF（元は消してある）を選んであり、設定画面に「元の画像が見つかりません」と出る
- to-fu の Pixel_10_Pro_Fold（emulator-5554）: Kite と Camp が使っている。Kanade_Fold・wave_watch も、ほかの作業のもの
- to-fu の Unity と unibridge: ほかのセッションが使っている。止めない
- adb を張り直す見張りは動かさない（本人の指示）。`%TEMP%` の `pixwall-pair-keep.ps1` は止めてある
- kite の毎晩の試験（1:00〜4:30 ごろ）の時間は、to-fu のエミュレーターを使わない
- main と android を一つにする案は、本人が了承していない。入力欄に薄く出る文（サジェスト）は、本人の指示として扱わない

## to-fu のエミュレーター
- pixwall_phone15: android-35 の Play 版、pixel_8、RAM 3GB。Play にサインイン済み。Wear OS by Google で pixwall_watch と組にしてある。pixwall の debug 版と、見本の `/sdcard/Download/dot-64x64-30f.gif` が入っている
- pixwall_watch: Wear OS 6。pixwall の時計の debug 版が入っている
- 2台とも今は止まっている（2026-11-23 の試験のあと止めた）。AVD は残してある
- pixwall_phone（android-36.1）: surfaceflinger が落ち続けて使えなかったので、本人の了承を得て消した
- adb は SDK の `%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe`（37）。sdkmanager・avdmanager を使うときは、`JAVA_HOME` に Android Studio の jbr を指す

## 詳しい資料
- 仕様: `SPEC.md`。判断の経緯と、試してやめたこと: `docs/decisions.md`
- Android・Wear の試し方: `docs/android-trial.md`。ほかの OS は `docs/*-trial.md`
