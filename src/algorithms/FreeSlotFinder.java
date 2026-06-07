package algorithms;

import model.Interval;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class FreeSlotFinder {

    public static String find(ArrayList<Interval> list) {

        if (list == null || list.isEmpty()) {
            return "No timetable data available";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("FREE SLOT REPORT\n\n");

        // sort by day then time
        list.sort(Comparator.comparing((Interval i) -> i.day)
                .thenComparingInt(i -> i.start));

        String currentDay = "";

        int lastEnd = 0;

        for (Interval i : list) {

            if (!i.day.equals(currentDay)) {

                if (!currentDay.equals("")) {
                    sb.append("Free Slot till 24\n\n");
                }

                currentDay = i.day;
                lastEnd = 0;

                sb.append("DAY: ").append(currentDay).append("\n");
            }

            // gap detection
            if (i.start > lastEnd) {
                sb.append("Free Slot: ")
                        .append(lastEnd)
                        .append(" - ")
                        .append(i.start)
                        .append("\n");
            }

            lastEnd = Math.max(lastEnd, i.end);
        }

        sb.append("Free Slot: ").append(lastEnd).append(" - 24\n");

        return sb.toString();
    }
}