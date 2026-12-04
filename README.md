# Sorting Algorithm Engine（ソートアルゴリズム計算エンジン）

SE04 ソフトウェア工学特論 [演] の Engineering Topic「Computing Engine for Sorting Algorithms」として、チームで開発したソフトウェアです。

---

## 1. プロジェクト概要

このソフトウェアは、プログラミングやアルゴリズムを学ぶための**教材ツール**です。整数の1次元配列を入力として受け取り、複数のソートアルゴリズムで**昇順**に並べ替えます。並べ替えの過程は GUI 上でアニメーションとして確認できます。

### 主な機能

| 機能 | 内容 |
|---|---|
| 複数のソートアルゴリズム | バブルソート、選択ソート、挿入ソート、マージソート、クイックソート など |
| データ生成器 | ランダム、整列済み、逆順、重複値ありなどのテスト用配列を自動で生成 |
| テストエンジン | すべてのアルゴリズムの結果が正しく昇順になっているかを自動で検証 |
| CUI / GUI の両対応 | コマンドラインと画面操作の両方から実行可能 |
| 可視化 | 要素の比較と交換の様子をアニメーションで表示し、アルゴリズムの手順を段階的に学べる |
| 計算量の分析 | 比較回数、交換回数、実行時間を計測して表示 |

### 設計方針

- **拡張性**：`SortAlgorithm` インターフェースを実装したクラスを追加するだけで、新しいアルゴリズムを組み込めます（Strategy パターン）。
- **可視化との分離**：アルゴリズムは比較や交換のイベントを `SortListener` に通知するだけです。表示は GUI 側が担当するため、同じアルゴリズムを CUI と GUI の両方で使えます（Observer パターン）。
- **バージョン管理**：Git を使い、機能ごとのブランチとプルリクエストで開発しています。

### ディレクトリ構成

```
.
├── README.md
└── src/
    └── sortengine/
        ├── Main.java              # エントリポイント（CUI / GUI の切り替え）
        ├── algorithm/             # ソートアルゴリズム
        │   ├── SortAlgorithm.java
        │   ├── SortListener.java
        │   ├── BubbleSort.java
        │   ├── QuickSort.java
        │   └── ...
        ├── generator/             # データ生成器
        ├── test/                  # テストエンジン
        ├── cui/                   # コマンドライン インターフェース
        └── gui/                   # GUI と可視化
```

### 開発段階

1. 要件の確認とバージョン管理ツールの学習
2. チーム結成、リポジトリの準備、アルゴリズムの実装
3. データ生成器とテストエンジンの実装
4. GUI の設計と実装
5. 可視化機能の実装
6. 保守性と拡張性のためのリファクタリング
7. 成果発表

---

## 2. 実行手順

### 動作環境

- Java Development Kit（JDK）17 以上
- Git
- OS：Windows / macOS / Linux

インストール済みかどうかは、次のコマンドで確認できます。

```bash
java -version
javac -version
git --version
```

### 2.1 リポジトリの取得

```bash
git clone <リポジトリのURL>
cd <リポジトリ名>
```

### 2.2 コンパイル

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
```

Windows（PowerShell）の場合：

```powershell
mkdir out
javac -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
```

### 2.3 GUI モードで起動

```bash
java -cp out sortengine.Main
```

1. 画面上部のメニューからアルゴリズムを選びます。
2. 配列を入力するか、「データ生成」ボタンで配列を自動生成します。
3. 「実行」ボタンを押すと、並べ替えの様子がアニメーションで表示されます。
4. 速度スライダーでアニメーションの速さを調整できます。「ステップ実行」では1手ずつ進められます。

### 2.4 CUI モードで実行

```bash
# アルゴリズムと配列を指定して並べ替える
java -cp out sortengine.Main --cui --algorithm quick --input 5,3,8,1,9,2

# 利用できるアルゴリズムの一覧を表示する
java -cp out sortengine.Main --cui --list
```

出力例：

```
Algorithm : QuickSort
Input     : [5, 3, 8, 1, 9, 2]
Output    : [1, 2, 3, 5, 8, 9]
Compares  : 9
Swaps     : 5
Time      : 0.02 ms
```

### 2.5 テストエンジンの実行

```bash
java -cp out sortengine.test.TestEngine
```

登録されているすべてのアルゴリズムが、生成されたデータで正しく動くかを自動で検証し、結果を表示します。

---

## 3. 新しいアルゴリズムの追加方法

1. `src/sortengine/algorithm/` に `SortAlgorithm` を実装したクラスを作ります。
2. 比較と交換のたびに `listener.onCompare(i, j)` と `listener.onSwap(i, j)` を呼び出します。
3. アルゴリズムの登録リストに新しいクラスを追加します。

GUI、CUI、テストエンジンに変更を加える必要はありません。

---

## 4. チームメンバー

| 氏名 
|Yuta Onodera
