package algorithms;

import model.Interval;
import java.util.*;

public class FacultyWorkload {

    public static String calculate(ArrayList<Interval> list) {

        HashMap<String, Integer> map = new HashMap<>();

        for (Interval i : list) {

            int hours = i.end - i.start;

            map.put(i.faculty,
                    map.getOrDefault(i.faculty, 0) + hours);
        }

        StringBuilder sb = new StringBuilder();

        for (String f : map.keySet()) {

            sb.append(f)
                    .append(" → ")
                    .append(map.get(f))
                    .append(" hours\n");
        }

        return sb.toString();
    }
}