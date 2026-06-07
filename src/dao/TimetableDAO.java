package dao;

import model.Interval;

import java.sql.*;
import java.util.ArrayList;

public class TimetableDAO {

    public static ArrayList<Interval> getAll(Connection con) throws Exception {

        ArrayList<Interval> list = new ArrayList<>();

        String query = "SELECT * FROM timetable";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {

            Interval i = new Interval(
                    rs.getString("day"),
                    rs.getString("faculty"),
                    rs.getInt("start_time"),
                    rs.getInt("end_time")
            );

            // ✅ SAFE ROOM HANDLING
            try {
                i.room = rs.getString("room");
            } catch (Exception e) {
                i.room = ""; // if column does not exist
            }

            list.add(i);
        }

        return list;
    }
}