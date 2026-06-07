package algorithms;

import model.Interval;
import java.util.ArrayList;

public class ConflictDetection {

    public static String check(ArrayList<Interval> list) {

        StringBuilder sb = new StringBuilder();

        boolean found = false;

        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {

                Interval a = list.get(i);
                Interval b = list.get(j);

                if (a.day.equals(b.day)) {

                    if (a.start < b.end && b.start < a.end) {

                        found = true;

                        sb.append("CONFLICT FOUND\n")
                                .append(a.faculty)
                                .append(" (").append(a.start).append("-").append(a.end).append(")")
                                .append("  VS  ")
                                .append(b.faculty)
                                .append(" (").append(b.start).append("-").append(b.end).append(")\n")
                                .append("Day: ").append(a.day)
                                .append("\n\n");
                    }
                }
            }
        }

        if (!found)
            return "No Conflicts Found";

        return sb.toString();
    }
}