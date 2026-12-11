package sortengine.algorithm;

/** マージソート：半分に分けて再帰的に整列し、2つを併合する。O(n log n)・安定 */
public class MergeSort implements SortAlgorithm {

    @Override
    public String getName() { return "MergeSort"; }

    @Override
    public void sort(int[] a, SortListener listener) {
        if (a.length < 2) return;
        int[] buf = new int[a.length];
        mergeSort(a, buf, 0, a.length - 1, listener);
    }

    private void mergeSort(int[] a, int[] buf, int lo, int hi, SortListener listener) {
        if (lo >= hi) return;
        int mid = (lo + hi) >>> 1;
        mergeSort(a, buf, lo, mid, listener);
        mergeSort(a, buf, mid + 1, hi, listener);
        listener.onCompare(mid, mid + 1);
        if (a[mid] <= a[mid + 1]) return; // すでに整列済みなら併合しない
        merge(a, buf, lo, mid, hi, listener);
    }

    private void merge(int[] a, int[] buf, int lo, int mid, int hi, SortListener listener) {
        System.arraycopy(a, lo, buf, lo, hi - lo + 1);
        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            int v;
            if (i > mid) {
                v = buf[j++];
            } else if (j > hi) {
                v = buf[i++];
            } else {
                listener.onCompare(i, j);
                // 等しいときは左側を優先 → 安定
                v = (buf[j] < buf[i]) ? buf[j++] : buf[i++];
            }
            a[k] = v;
            listener.onSet(k, v);
        }
    }
}
