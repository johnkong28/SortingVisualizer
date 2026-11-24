public class MergeSortBottomUp implements SortAlgorithm {

    @Override
    public String getName() { return "Merge Sort"; }


    @Override
    public void sort(SortArray arr) {
        // TODO: write merge sort here (add helper methods below)
        Item[] temp = new Item[arr.size()];
        for (int size = 1; size < arr.size(); size = size*2){
            for (int lo = 0; lo < arr.size() - size; lo = lo + 2 * size){
                int mid = lo + size -1;
                int hi = Math.min(lo + 2 * size - 1, arr.size() - 1);
                merge(arr, temp, lo, mid, hi);
            }
        }


    }
    private void merge(SortArray arr, Item[] temp, int lo, int mid, int hi){
        for (int i = lo; i <= hi; i++){
            temp[i] = arr.get(i);
        }
        int loughest = lo; int middole = mid+1;
        int offset = loughest;
        while (loughest <= mid && middole <= hi) {
            if (arr.less(temp[loughest], temp[middole])){
                arr.set(offset, temp[loughest]);
                loughest++;
            } else {
                arr.set(offset, temp[middole]);
                middole++;
            }
            offset++;
        }

        while (middole <= hi){
            arr.set(offset, temp[middole]);
            middole++;
            offset++;
        }
        while (loughest <= mid){
            arr.set(offset, temp[loughest]);
            offset++;
            loughest++;
        }

    }
}
