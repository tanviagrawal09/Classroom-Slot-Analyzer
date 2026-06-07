package algorithms;

import model.Interval;
import java.util.ArrayList;

public class RoomCalculator {

    public static int calculateRooms(ArrayList<Interval> list) {

        int maxRooms = 0;

        for (Interval current : list) {

            int roomsNeeded = 0;

            for (Interval other : list) {

                if (current.day.equals(other.day)
                        && current.start < other.end
                        && other.start < current.end) {

                    roomsNeeded++;
                }
            }

            maxRooms = Math.max(maxRooms, roomsNeeded);
        }

        return maxRooms;
    }
}