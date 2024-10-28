package de.hawhamburg.hamann.ad.sortingworkbench.sorter;

import de.hawhamburg.hamann.ad.sortingworkbench.SortingMetrics;

import java.util.List;

public class BubbleSort extends BaseSort {
    @Override
    public String getName() {
        return "Bubble Sort";
    }

    @Override
    public <T extends Comparable<T>> void sort(List<T> toSort, SortingMetrics metrics) {
        boolean done = false;
        int     iter = 0;

        while (!done) {
            done = true;

            for (int i = 0; i < toSort.size() - 1 - iter; i++) {
                metrics.incrementCompares();

                if (toSort.get(i).compareTo(toSort.get(i + 1)) > 0) {
                    swap(toSort, i, i + 1, metrics);
                    done = false;

                    if (metrics.isStopped()) {
                        return;
                    }
                }
            }

            iter++;
        }
    }
}
