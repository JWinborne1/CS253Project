package ATLASPROJECT;

import java.util.Comparator;

public class MergeSort<E> {

    /**
     * Sorts the given ArrayRankedSequence using the provided Comparator. 
     * Method is stable and has a time complexity of O(n log n).
     * 
     * @param seq RanekedSequence to sort
     * @param c Comparator defining the order
     */
    public void sort(ArrayRankedSequence<E> seq, Comparator<? super E> c) {
        int n = seq.getSize();
        if (n < 2) return; // Base

        Object[] temp = new Object[n]; // temp buffer reused by every merge
        mergeSort(seq, temp, 0, n - 1, c);
    }

    /**
     * Recursively sorts the range min to max of seq using the buffer temp
     * 
     * @param seq RankeedSequence to sort
     * @param temp Buffer to use for merging
     * @param min Minimum rank of the range to sort
     * @param max Maximum rank of the range to sort
     * @param c Comparator defining the order
     */
    private void mergeSort(ArrayRankedSequence<E> seq, Object[] temp, int min, int max, Comparator<? super E> c) {
        if (min >= max) return; // Base case, crossing ranges

        int mid = min + (max - min) / 2;
        mergeSort(seq, temp, min, mid, c); // Sort left half
        mergeSort(seq, temp, mid + 1, max, c); // Sort right half
        merge(seq, temp, min, mid, max, c); // Merge the two halves
    }

    /**
     * Merges two sorted rank ranges of seq into a single sorted range using the buffer temp
     * 
     * @param seq RankedSequence to sort
     * @param temp Buffer to use for merging
     * @param min Minimum rank of the first sorted range
     * @param mid Maximum rank of the first sorted range
     * @param max Maximum rank of the second sorted range
     * @param c Comparator defining the order
     */
    @SuppressWarnings("unchecked")
    private void merge(ArrayRankedSequence<E> seq, Object[] temp, int min, int mid, int max, Comparator<? super E> c) {
        for (int k = min; k <= max; k++) { // Copy into buffer
            temp[k] = seq.elementAtRank(k);
        }

        int i = min;       // current rank in left half
        int j = mid + 1;  // current rank in right half

        for (int k = min; k <= max; k++) {
            E next;
            if (i > mid) {  // left done
                next = (E) temp[j++];
            } else if (j > max) {   // right done
                next = (E) temp[i++];
            } else if (c.compare((E) temp[i], (E) temp[j]) <= 0) { // less than or equal keeps it stable
                next = (E) temp[i++];
            } else {
                next = (E) temp[j++];
            }
            seq.replaceAtRank(k, next);
        }
    }
}