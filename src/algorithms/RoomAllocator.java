package algorithms;

import model.Interval;
import java.util.*;

public class RoomAllocator {

    public static String allocate(ArrayList<Interval> list) {

        ArrayList<Interval> sorted = new ArrayList<>(list);

        sorted.sort((a, b) -> {
            int dayCompare = a.day.compareTo(b.day);

            if(dayCompare != 0)
                return dayCompare;

            return Integer.compare(a.start, b.start);
        });

        Map<String, List<Integer>> dayRoomEnds = new HashMap<>();

        StringBuilder sb = new StringBuilder();

        for(Interval interval : sorted) {

            String day = interval.day;

            dayRoomEnds.putIfAbsent(day, new ArrayList<>());

            List<Integer> roomEnds = dayRoomEnds.get(day);

            int assignedRoom = -1;

            for(int r = 0; r < roomEnds.size(); r++) {

                if(interval.start >= roomEnds.get(r)) {

                    assignedRoom = r;
                    roomEnds.set(r, interval.end);
                    break;
                }
            }

            if(assignedRoom == -1) {

                roomEnds.add(interval.end);
                assignedRoom = roomEnds.size() - 1;
            }

            interval.room = "R" + (101 + assignedRoom);

            sb.append(day)
                    .append(" | ")
                    .append(interval.faculty)
                    .append(" | ")
                    .append(interval.start)
                    .append("-")
                    .append(interval.end)
                    .append(" | ")
                    .append(interval.room)
                    .append("\n");
        }

        int maxRooms = 0;

        for(List<Integer> rooms : dayRoomEnds.values()) {
            maxRooms = Math.max(maxRooms, rooms.size());
        }

        return "MINIMUM ROOMS REQUIRED = "
                + maxRooms
                + "\n\n"
                + sb;
    }
}