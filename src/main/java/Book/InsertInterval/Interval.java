package Book.InsertInterval;

import java.util.*;

class Interval {
    int start;
    int end;

    Interval() {}

    Interval(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public String toString() {
        return "[" + start + ", " + end + "]";
    }
}
