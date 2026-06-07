package algorithms;

import model.Interval;
import java.util.*;

public class ClassroomUtilization {

    public static String report(ArrayList<Interval> list)
    {
        HashMap<String,Integer> map =
                new HashMap<>();

        for(Interval i:list)
        {
            int hours=i.end-i.start;

            map.put(
                    i.room,
                    map.getOrDefault(i.room,0)+hours
            );
        }

        StringBuilder sb =
                new StringBuilder();

        for(String room:map.keySet())
        {
            sb.append("Room ")
                    .append(room)
                    .append(" : ")
                    .append(map.get(room))
                    .append(" Hours\n");
        }

        return sb.toString();
    }
}