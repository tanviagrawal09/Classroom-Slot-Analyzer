package ui;

import algorithms.*;
import dao.TimetableDAO;
import database.DBConnection;
import model.Interval;

import javax.swing.*;
import java.sql.Connection;
import java.util.ArrayList;

public class Dashboard extends JFrame {

    JTextField choiceField;

    JTextField facultyField;
    JTextField dayField;
    JTextField startField;
    JTextField endField;

    JPanel inputPanel;
    JTextArea outputArea;

    ArrayList<Interval> list;

    public Dashboard() {

        setTitle("Smart Timetable Optimizer");
        setSize(750, 650);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // ---------------- MENU ----------------
        JTextArea menu = new JTextArea();

        menu.setText(
                "MENU\n\n" +
                        "1. View Timetable\n" +
                        "2. Conflict Detection\n" +
                        "3. Extra Class Request\n" +
                        "4. Free Slot Finder\n" +
                        "5. Minimum Rooms Required\n" +
                        "6. Room Allocation\n" +
                        "7. Faculty Workload\n" +
                        "8. Classroom Utilization\n" +
                        "9. DAA Concepts\n" +
                        "10. Exit"
        );

        menu.setEditable(false);
        menu.setFont(menu.getFont().deriveFont(14f));
        menu.setBackground(getContentPane().getBackground());
        menu.setBounds(20, 20, 220, 300);
        add(menu);

        // ---------------- CHOICE ----------------
        JLabel cLabel = new JLabel("Enter Choice:");
        cLabel.setBounds(270, 20, 120, 25);

        choiceField = new JTextField();
        choiceField.setBounds(370, 20, 100, 25);

        JButton execute = new JButton("EXECUTE");
        execute.setBounds(490, 20, 120, 25);

        add(cLabel);
        add(choiceField);
        add(execute);

        // ---------------- INPUT PANEL ----------------
        inputPanel = new JPanel(null);
        inputPanel.setBounds(270, 70, 430, 220);
        add(inputPanel);

        // ---------------- OUTPUT ----------------
        outputArea = new JTextArea();
        JScrollPane sp = new JScrollPane(outputArea);
        sp.setBounds(20, 350, 700, 250);
        add(sp);

        loadData();

        execute.addActionListener(e -> handleChoice());

        setVisible(true);
    }

    // ---------------- LOAD DATA ----------------
    void loadData() {
        try {
            Connection con = DBConnection.getConnection();
            list = TimetableDAO.getAll(con);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------- MAIN SWITCH ----------------
    void handleChoice() {

        inputPanel.removeAll();
        inputPanel.revalidate();
        inputPanel.repaint();

        int choice;

        try {
            choice = Integer.parseInt(choiceField.getText().trim());
        } catch (Exception e) {
            outputArea.setText("❌ Enter valid number (1–10)");
            return;
        }

        switch (choice) {

            case 1 -> showTimetable();

            case 2 -> outputArea.setText(ConflictDetection.check(list));

            case 3 -> showExtraClassUI();

            case 4 -> outputArea.setText(FreeSlotFinder.find(list));

            case 5 -> outputArea.setText(
                    "Minimum Rooms Required: " +
                            RoomCalculator.calculateRooms(list)
            );

            case 6 -> outputArea.setText(RoomAllocator.allocate(list));

            case 7 -> outputArea.setText(FacultyWorkload.calculate(list));

            case 8 -> outputArea.setText(ClassroomUtilization.report(list));

            case 9 -> outputArea.setText(DAAInfo.getInfo());

            case 10 -> System.exit(0);

            default -> outputArea.setText("❌ Invalid Choice (1–10 only)");
        }
    }

    // ---------------- TIMETABLE ----------------
    void showTimetable() {

        StringBuilder sb = new StringBuilder();

        for (Interval i : list) {
            sb.append("Day: ").append(i.day)
                    .append(" | Faculty: ").append(i.faculty)
                    .append(" | Room: ").append(i.room)
                    .append(" | Time: ").append(i.start)
                    .append("-").append(i.end)
                    .append("\n");
        }

        outputArea.setText(sb.toString());
    }

    // ---------------- EXTRA CLASS UI ----------------
    void showExtraClassUI() {

        JLabel f = new JLabel("Faculty:");
        JLabel d = new JLabel("Day:");
        JLabel s = new JLabel("Start:");
        JLabel endLabel = new JLabel("End:");

        facultyField = new JTextField();
        dayField = new JTextField();
        startField = new JTextField();
        endField = new JTextField();

        JButton submit = new JButton("Submit");

        f.setBounds(10, 10, 80, 25);
        facultyField.setBounds(100, 10, 150, 25);

        d.setBounds(10, 50, 80, 25);
        dayField.setBounds(100, 50, 150, 25);

        s.setBounds(10, 90, 80, 25);
        startField.setBounds(100, 90, 150, 25);

        endLabel.setBounds(10, 130, 80, 25);
        endField.setBounds(100, 130, 150, 25);

        submit.setBounds(120, 170, 100, 25);

        inputPanel.add(f);
        inputPanel.add(facultyField);
        inputPanel.add(d);
        inputPanel.add(dayField);
        inputPanel.add(s);
        inputPanel.add(startField);
        inputPanel.add(endLabel);
        inputPanel.add(endField);
        inputPanel.add(submit);

        submit.addActionListener(e -> processExtraClass());

        inputPanel.revalidate();
        inputPanel.repaint();
    }

    // ---------------- SAFE EXTRA CLASS ----------------
    void processExtraClass() {

        String faculty = facultyField.getText().trim();
        String day = dayField.getText().trim();

        int start, end;

        try {
            start = Integer.parseInt(startField.getText().trim());
            end = Integer.parseInt(endField.getText().trim());
        } catch (Exception ex) {
            outputArea.setText("❌ Start and End must be numbers");
            return;
        }

        if (faculty.isEmpty() || day.isEmpty()) {
            outputArea.setText("❌ Faculty/Day cannot be empty");
            return;
        }

        if (start >= end) {
            outputArea.setText("❌ Start must be less than End");
            return;
        }

        Interval newClass = new Interval(day, faculty, start, end);

        list.add(newClass);

        outputArea.setText(
                "✔ Extra Class Added Successfully\n\n" +
                        "Faculty: " + faculty + "\n" +
                        "Day: " + day + "\n" +
                        "Time: " + start + "-" + end + "\n\n" +
                        "✔ Updated in System (affects all modules)"
        );
    }
}