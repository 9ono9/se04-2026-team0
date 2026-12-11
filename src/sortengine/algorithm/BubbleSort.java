package sortengine.algorithm;

/** バブルソート：隣同士を比べて交換する。交換が起きなければ早期終了。O(n²)・安定 */
public class BubbleSort implements SortAlgorithm {

    @Override
    public String getName() { return "BubbleSort"; }

    @Override
    public void sort(int[] a, SortListener listener) {
        for (int end = a.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                listener.onCompare(i, i + 1);
                if (a[i] > a[i + 1]) {
                    swap(a, i, i + 1, listener);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    private static void swap(int[] a, int i, int j, SortListener listener) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
        listener.onSwap(i, j);
    }
}
