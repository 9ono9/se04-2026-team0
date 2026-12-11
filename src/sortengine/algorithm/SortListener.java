package sortengine.algorithm;

/**
 * ソートの途中経過を受け取るリスナー（Observer パターン）。
 * GUI の可視化や、比較回数・交換回数の計測に使う。
 */
public interface SortListener {

    /** 何もしないリスナー */
    SortListener NONE = new SortListener() { };

    /** a[i] と a[j] を比較したとき */
    default void onCompare(int i, int j) { }

    /** a[i] と a[j] を交換したとき */
    default void onSwap(int i, int j) { }

    /** a[index] に value を書き込んだとき（マージソートなど交換を使わない場合） */
    default void onSet(int index, int value) { }
}
