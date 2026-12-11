package sortengine.algorithm;

/**
 * クイックソート：ピボットで2つに分けて再帰的に整列する。O(n log n)・不安定。
 * ピボットは3点の中央値で選び、整列済みの入力で O(n²) になるのを防ぐ。
 */
public class QuickSort implements SortAlgorithm {

    @Override
    public String getName() { return "QuickSort"; }

    @Override
    public void sort(int[] a, SortListener listener) {
        quickSort(a, 0, a.length - 1, listener);
    }

    private void quickSort(int[] a, int lo, int hi, SortListener listener) {
        while (lo < hi) {
            int p = partition(a, lo, hi, listener);
            // 小さい側だけ再帰し、大きい側はループで処理（スタックを浅く保つ）
            if (p - lo < hi - p) {
                quickSort(a, lo, p - 1, listener);
                lo = p + 1;
            } else {
                quickSort(a, p + 1, hi, listener);
                hi = p - 1;
            }
        }
    }

    private int partition(int[] a, int lo, int hi, SortListener listener) {
        int mid = (lo + hi) >>> 1;
        listener.onCompare(mid, lo);
        if (a[mid] < a[lo]) swap(a, mid, lo, listener);
        listener.onCompare(hi, lo);
        if (a[hi] < a[lo]) swap(a, hi, lo, listener);
        listener.onCompare(mid, hi);
        if (a[mid] < a[hi]) swap(a, mid, hi, listener); // 中央値を a[hi] に置く

        int pivot = a[hi];
        int i = lo - 1;
        for (int j = lo; j < hi; j++) {
            listener.onCompare(j, hi);
            if (a[j] <= pivot) {
                i++;
                if (i != j) swap(a, i, j, listener);
            }
        }
        if (i + 1 != hi) swap(a, i + 1, hi, listener);
        return i + 1;
    }

    private static void swap(int[] a, int i, int j, SortListener listener) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
        listener.onSwap(i, j);
    }
}
