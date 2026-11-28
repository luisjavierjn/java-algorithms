package Book.MergeIntervals;

import java.util.*;

// Book section 10.2 Java Solution.
class IntervalComparator implements Comparator<Interval> {
    public int compare(Interval i1, Interval i2) {
        return Integer.compare(i1.start, i2.start);
    }
}
