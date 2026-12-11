package sortengine.algorithm;

/**
 * すべてのソートアルゴリズムが実装するインターフェース（Strategy パターン）。
 */
public interface SortAlgorithm {

    /** アルゴリズム名（例: "QuickSort"） */
    String getName();

    /**
     * 配列を昇順に並べ替える（配列そのものを書き換える）。
     * 比較・交換のたびに listener へ通知すること。
     */
    void sort(int[] a, SortListener listener);

    /** リスナーなしで並べ替える */
    default void sort(int[] a) {
        sort(a, SortListener.NONE);
    }
}
