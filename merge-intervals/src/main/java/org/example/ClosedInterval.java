package org.example;

public record ClosedInterval(int start, int end) {
    public static ClosedInterval of(int start, int end) {
        return new ClosedInterval(start, end);
    }

    public int compare(ClosedInterval anotherInverval) {
        if (this.start < anotherInverval.start) {
            return -1;
        }
        if (this.start == anotherInverval.start) {
            if (this.end == anotherInverval.end) {
                return 0;
            }
            if (this.end < anotherInverval.end) {
                return -1;
            }
        }
        return 1;
    }
}
