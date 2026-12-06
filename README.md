# 3DGrowing

Minecraft 1.21.1 / NeoForge 21.1.265 の Mod 開発プロジェクトです。
Nix の開発シェルに Java 21、Gradle、クライアント起動用のネイティブライブラリが入ります。

```sh
nix develop path:.
gradle build
gradle runClient
gradle runServer
```

- ビルドした JAR は `build/libs/` に出力されます。
- クライアントの実行データは `run/client/`、サーバーの実行データは `run/server/` に入ります。
- 初回のサーバー起動で生成される `run/server/eula.txt` を確認し、Mojang の EULA に同意する場合は `eula=true` にして再起動してください。

## 遊び方

小麦など、耕地で育つ作物の上面に種を使うと、上の段に植えられます。対象の作物の当たり判定は選択時の輪郭と同じ形で、上に乗れます。途中の段を壊すと、そこより上に続く作物も落ちます。

上の段も根元の土で植え付けの可否を判定します。バニラ系の作物は根元の明るさや耕地の状態を使って自然成長し、骨粉を使うと選んだ段の成長処理だけが呼ばれます。

他 Mod の作物は、バニラの `CropBlock` などを継承するか `minecraft:crops` タグに入っていれば、耕地の上で自動で対象になります。他 Mod の耕地も `FarmBlock` の派生クラスか `neoforge:villager_farmlands` タグで認識します。データパックのブロックタグ `threedgrowing:stackable` と `threedgrowing:non_stackable` で対象を調整できます。独自の植え付けや成長処理を持つ作物は個別対応が必要な場合があります。
