package com.hostel.core;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class MainApp {

    static ArrayList<Student> students = new ArrayList<>();
    static HashMap<Integer, Integer> roomCount = new HashMap<>();

    public static void main(String[] args) {
        loadData();
        new LoginUI();
    }

    // ================= STUDENT =================
    static class Student {
        String name, id, branch, phone, parent, parentPhone;
        int room;

        Student(String n, String i, String b, String p, String pa, String pp, int r) {
            name = n;
            id = i;
            branch = b;
            phone = p;
            parent = pa;
            parentPhone = pp;
            room = r;
        }
    }

    // ================= LOGIN =================
    static class LoginUI extends JFrame {
        JTextField user;
        JPasswordField pass;

        LoginUI() {
            setTitle("ADMIN LOGIN");
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setDefaultCloseOperation(EXIT_ON_CLOSE);

            JPanel bg = new JPanel(new GridBagLayout());
            bg.setBackground(new Color(10, 25, 50));

            JPanel card = new JPanel(new GridLayout(5, 1, 10, 10));
            card.setPreferredSize(new Dimension(400, 300));
            card.setBorder(new EmptyBorder(20, 20, 20, 20));

            JLabel title = new JLabel("ADMIN LOGIN", SwingConstants.CENTER);
            title.setFont(new Font("Arial", Font.BOLD, 22));

            user = new JTextField();
            pass = new JPasswordField();

            user.setBorder(BorderFactory.createTitledBorder("USERNAME"));
            pass.setBorder(BorderFactory.createTitledBorder("PASSWORD"));

            JButton login = new JButton("LOGIN");

            user.addActionListener(e -> pass.requestFocus());
            pass.addActionListener(e -> login.doClick());

            login.addActionListener(e -> {
                if (user.getText().equals("admin") &&
                        String.valueOf(pass.getPassword()).equals("1234")) {
                    dispose();
                    new Dashboard();
                } else {
                    JOptionPane.showMessageDialog(this, "INVALID LOGIN");
                }
            });

            card.add(title);
            card.add(user);
            card.add(pass);
            card.add(new JLabel());
            card.add(login);

            bg.add(card);
            add(bg);
            setVisible(true);
        }
    }

    // ================= DASHBOARD =================
 // ================= ULTRA PREMIUM DARK DASHBOARD =================
    static class Dashboard extends JFrame {

        JLabel time;

        Dashboard() {
            setTitle("AMRITA HOSTEL");
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setLayout(new BorderLayout());

            // ===== HEADER =====
            JPanel header = new JPanel();
            header.setBackground(new Color(10, 20, 40));
            header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
            header.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

            JLabel title = new JLabel("WELCOME ADMIN", SwingConstants.CENTER);
            title.setFont(new Font("Segoe UI", Font.BOLD, 28));
            title.setForeground(new Color(0, 200, 255));
            title.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel hostel = new JLabel("AMRITA HOSTEL", SwingConstants.CENTER);
            hostel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            hostel.setForeground(Color.WHITE);
            hostel.setAlignmentX(Component.CENTER_ALIGNMENT);

            time = new JLabel();
            time.setFont(new Font("Segoe UI", Font.BOLD, 16));
            time.setForeground(new Color(0, 255, 200));
            time.setAlignmentX(Component.CENTER_ALIGNMENT);

            header.add(title);
            header.add(hostel);
            header.add(time);

            add(header, BorderLayout.NORTH);

            // ===== CENTER PANEL =====
            JPanel center = new JPanel();
            center.setBackground(new Color(15, 25, 50));
            center.setLayout(new GridBagLayout());

            JPanel box = new JPanel(new GridLayout(5, 1, 20, 20));
            box.setOpaque(false);
            box.setPreferredSize(new Dimension(300, 350));

            JButton add = createButton("ADD STUDENT");
            JButton occ = createButton("OCCUPIED ROOMS");
            JButton emp = createButton("EMPTY ROOMS");
            JButton stu = createButton("STUDENT DIRECTORY");
            JButton logout = createButton("LOGOUT");

            box.add(add);
            box.add(occ);
            box.add(emp);
            box.add(stu);
            box.add(logout);

            center.add(box);
            add(center, BorderLayout.CENTER);

            // ===== ACTIONS =====
            add.addActionListener(e -> new AddStudent());
            occ.addActionListener(e -> new OccupiedRooms());
            emp.addActionListener(e -> new EmptyRooms());
            stu.addActionListener(e -> new StudentDirectory());

            logout.addActionListener(e -> {
                dispose();
                new LoginUI();
            });

            // ===== TIME =====
            new javax.swing.Timer(1000, e ->
                    time.setText(new SimpleDateFormat("dd-MM-yyyy  |  HH:mm:ss").format(new Date()))
            ).start();

            setVisible(true);
        }

        // ===== PREMIUM BUTTON =====
        JButton createButton(String text) {

            JButton btn = new JButton(text);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);

            btn.setBackground(new Color(30, 50, 90));
            btn.setBorder(BorderFactory.createLineBorder(new Color(0, 200, 255), 2));

            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // HOVER EFFECT 🔥
            btn.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(new Color(0, 120, 200));
                }

                public void mouseExited(MouseEvent e) {
                    btn.setBackground(new Color(30, 50, 90));
                }
            });

            return btn;
        }
    }
    // ================= ADD STUDENT =================
 // ================= ULTRA PREMIUM ADD STUDENT =================
    static class AddStudent extends JFrame {

        AddStudent() {
            setTitle("ADD STUDENT");
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setLayout(new GridBagLayout());
            getContentPane().setBackground(new Color(10, 20, 40));

            // ===== MAIN CARD =====
            JPanel card = new JPanel();
            card.setLayout(new GridLayout(8, 1, 15, 15));
            card.setPreferredSize(new Dimension(450, 500));
            card.setBackground(new Color(20, 30, 60));
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(50, 120, 255), 2),
                    new EmptyBorder(25, 25, 25, 25)
            ));

            // ===== TITLE =====
            JLabel title = new JLabel("ADD STUDENT", SwingConstants.CENTER);
            title.setFont(new Font("Segoe UI", Font.BOLD, 26));
            title.setForeground(Color.WHITE);

            // ===== FIELDS =====
            JTextField name = createField("STUDENT NAME");
            JTextField id = createField("ID (3 DIGITS)");
            JTextField branch = createField("BRANCH");
            JTextField phone = createField("PHONE NUMBER");
            JTextField parent = createField("PARENT NAME");
            JTextField parentPhone = createField("PARENT PHONE NUMBER");

            // ===== BUTTON =====
            JButton submit = new JButton("SUBMIT");
            submit.setFont(new Font("Segoe UI", Font.BOLD, 16));
            submit.setFocusPainted(false);
            submit.setBackground(new Color(70, 120, 255));
            submit.setForeground(Color.WHITE);
            submit.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));

            // ===== HOVER EFFECT =====
            submit.addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    submit.setBackground(new Color(120, 80, 255));
                }

                public void mouseExited(MouseEvent e) {
                    submit.setBackground(new Color(70, 120, 255));
                }
            });

            // ===== CAPS =====
            KeyAdapter caps = new KeyAdapter() {
                public void keyReleased(KeyEvent e) {
                    JTextField t = (JTextField) e.getSource();
                    t.setText(t.getText().toUpperCase());
                }
            };
            name.addKeyListener(caps);
            branch.addKeyListener(caps);
            parent.addKeyListener(caps);

            // ===== LIMITS =====
            id.addKeyListener(limitDigits(3));
            phone.addKeyListener(limitDigits(10));
            parentPhone.addKeyListener(limitDigits(10));

            // ===== ENTER FLOW =====
            name.addActionListener(e -> id.requestFocus());
            id.addActionListener(e -> branch.requestFocus());
            branch.addActionListener(e -> phone.requestFocus());
            phone.addActionListener(e -> parent.requestFocus());
            parent.addActionListener(e -> parentPhone.requestFocus());
            parentPhone.addActionListener(e -> submit.doClick());

            // ===== SUBMIT LOGIC =====
            submit.addActionListener(e -> {

                if (name.getText().isEmpty() || id.getText().length() != 3) {
                    JOptionPane.showMessageDialog(this, "INVALID DATA");
                    return;
                }

                for (Student s : students) {
                    if (s.id.equals(id.getText())) {
                        JOptionPane.showMessageDialog(this, "ID EXISTS");
                        return;
                    }
                }

                int room = assignRoom();

                if (room == -1) {
                    JOptionPane.showMessageDialog(this, "NO ROOMS");
                    return;
                }

                Student s = new Student(
                        name.getText(),
                        id.getText(),
                        branch.getText(),
                        phone.getText(),
                        parent.getText(),
                        parentPhone.getText(),
                        room
                );

                students.add(s);
                saveData();

                JOptionPane.showMessageDialog(this, "ROOM " + room + " ASSIGNED");
                dispose();
            });

            // ===== ADD COMPONENTS =====
            card.add(title);
            card.add(name);
            card.add(id);
            card.add(branch);
            card.add(phone);
            card.add(parent);
            card.add(parentPhone);
            card.add(submit);

            add(card);
            setVisible(true);
        }

        // ===== FIELD STYLE =====
        JTextField createField(String title) {
            JTextField t = new JTextField();
            t.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            t.setForeground(Color.WHITE);
            t.setCaretColor(Color.WHITE);
            t.setBackground(new Color(30, 45, 80));

            t.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(new Color(80, 140, 255)),
                    title,
                    0, 0,
                    new Font("Segoe UI", Font.BOLD, 12),
                    new Color(150, 200, 255)
            ));

            return t;
        }

        // ===== DIGIT LIMIT =====
        KeyAdapter limitDigits(int max) {
            return new KeyAdapter() {
                public void keyTyped(KeyEvent e) {
                    JTextField t = (JTextField) e.getSource();
                    if (!Character.isDigit(e.getKeyChar()) || t.getText().length() >= max)
                        e.consume();
                }
            };
        }
    }

    // ================= OCCUPIED =================
 // ================= OCCUPIED ROOMS WITH PREMIUM SEARCH =================
    static class OccupiedRooms extends JFrame {

        JPanel main;
        ArrayList<JPanel> roomCards = new ArrayList<>();

        OccupiedRooms() {
            setTitle("OCCUPIED ROOMS");
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setLayout(new BorderLayout());

            // ===== TOP SEARCH BAR =====
            JPanel top = new JPanel(new BorderLayout());
            top.setBackground(new Color(15, 25, 50));
            top.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

            JTextField search = new JTextField();
            search.setFont(new Font("Segoe UI", Font.BOLD, 16));
            search.setForeground(Color.WHITE);
            search.setCaretColor(Color.WHITE);
            search.setBackground(new Color(30, 45, 80));

            search.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(new Color(80, 140, 255)),
                    "SEARCH ROOM (e.g. 1, 12, 25)",
                    0, 0,
                    new Font("Segoe UI", Font.BOLD, 12),
                    new Color(150, 200, 255)
            ));

            top.add(search, BorderLayout.CENTER);
            add(top, BorderLayout.NORTH);

            // ===== MAIN GRID =====
            main = new JPanel(new GridLayout(0, 4, 25, 25));
            main.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            main.setBackground(new Color(15, 25, 50));

            // ===== CREATE ROOMS =====
            for (int i = 1; i <= 50; i++) {

                JPanel card = new JPanel(new BorderLayout());
                card.setBackground(new Color(25, 40, 80));
                card.setBorder(BorderFactory.createLineBorder(new Color(70, 120, 255), 2));

                // HEADER
                JLabel header = new JLabel("ROOM " + i, SwingConstants.CENTER);
                header.setFont(new Font("Segoe UI", Font.BOLD, 15));
                header.setForeground(Color.WHITE);
                header.setOpaque(true);
                header.setBackground(new Color(70, 120, 255));

                card.add(header, BorderLayout.NORTH);

                // BODY
                JPanel body = new JPanel();
                body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
                body.setBackground(new Color(25, 40, 80));

                int count = 0;

                for (Student s : students) {
                    if (s.room == i) {
                        count++;

                        JLabel lbl = new JLabel("<html><b>STUDENT " + count + "</b><br>"
                                + "NAME: " + s.name + "<br>"
                                + "ID: " + s.id + "<br>"
                                + "BRANCH: " + s.branch + "</html>");

                        lbl.setForeground(Color.WHITE);
                        lbl.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

                        body.add(lbl);
                    }
                }

                if (count == 0) {
                    JLabel empty = new JLabel("EMPTY", SwingConstants.CENTER);
                    empty.setForeground(Color.GRAY);
                    empty.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
                    body.add(empty);
                }

                card.add(body, BorderLayout.CENTER);

                roomCards.add(card);   // store for filtering
                main.add(card);
            }

            add(new JScrollPane(main), BorderLayout.CENTER);

            // ===== SEARCH LOGIC =====
            search.addKeyListener(new KeyAdapter() {
                public void keyReleased(KeyEvent e) {

                    String text = search.getText().trim();

                    main.removeAll();

                    for (int i = 0; i < roomCards.size(); i++) {
                        int roomNo = i + 1;

                        if (text.isEmpty() || String.valueOf(roomNo).contains(text)) {
                            main.add(roomCards.get(i));
                        }
                    }

                    main.revalidate();
                    main.repaint();
                }
            });

            setVisible(true);
        }
    }
    // ================= EMPTY =================
 // ================= ULTRA PREMIUM EMPTY ROOMS =================
    static class EmptyRooms extends JFrame {

        JPanel main;

        EmptyRooms() {
            setTitle("EMPTY ROOMS");
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setLayout(new BorderLayout());

            // ===== HEADER =====
            JLabel title = new JLabel("AVAILABLE ROOMS", SwingConstants.CENTER);
            title.setFont(new Font("Segoe UI", Font.BOLD, 24));
            title.setForeground(Color.WHITE);
            title.setOpaque(true);
            title.setBackground(new Color(0, 150, 100));
            title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

            add(title, BorderLayout.NORTH);

            // ===== MAIN PANEL =====
            main = new JPanel(new GridLayout(0, 4, 25, 25));
            main.setBackground(new Color(20, 35, 70));
            main.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

            JScrollPane scroll = new JScrollPane(main);
            add(scroll, BorderLayout.CENTER);

            loadRooms();

            setVisible(true);
        }

        void loadRooms() {

            boolean found = false;

            for (int i = 1; i <= 50; i++) {

                int count = roomCount.getOrDefault(i, 0);

                if (count == 0) {
                    found = true;
                    main.add(createCard(i));
                }
            }

            if (!found) {
                JLabel full = new JLabel("NO EMPTY ROOMS AVAILABLE", SwingConstants.CENTER);
                full.setFont(new Font("Segoe UI", Font.BOLD, 20));
                full.setForeground(Color.RED);
                add(full);
            }
        }

        JPanel createCard(int roomNo) {

            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(new Color(30, 50, 100));
            card.setBorder(BorderFactory.createLineBorder(new Color(0, 200, 150), 2));

            // HEADER
            JLabel header = new JLabel("ROOM " + roomNo, SwingConstants.CENTER);
            header.setFont(new Font("Segoe UI", Font.BOLD, 16));
            header.setForeground(Color.WHITE);
            header.setOpaque(true);
            header.setBackground(new Color(0, 200, 150));
            header.setBorder(BorderFactory.createEmptyBorder(8, 0, 8, 0));

            card.add(header, BorderLayout.NORTH);

            // BODY
            JLabel status = new JLabel("AVAILABLE", SwingConstants.CENTER);
            status.setFont(new Font("Segoe UI", Font.BOLD, 14));
            status.setForeground(new Color(0, 255, 180));
            status.setBorder(BorderFactory.createEmptyBorder(30, 0, 30, 0));

            card.add(status, BorderLayout.CENTER);

            return card;
        }
    }

    // ================= DIRECTORY =================
 // ================= ULTRA PREMIUM STUDENT DIRECTORY =================
    static class StudentDirectory extends JFrame {

        JPanel main;
        JTextField search;

        StudentDirectory() {
            setTitle("STUDENT DIRECTORY");
            setExtendedState(JFrame.MAXIMIZED_BOTH);
            setLayout(new BorderLayout());

            // ===== TOP BAR =====
            JPanel top = new JPanel(new BorderLayout());
            top.setBackground(new Color(10, 25, 50));
            top.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

            search = new JTextField();
            search.setFont(new Font("Segoe UI", Font.BOLD, 16));
            search.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(Color.WHITE),
                    "SEARCH BY ID / NAME",
                    0, 0,
                    new Font("Segoe UI", Font.BOLD, 14),
                    Color.WHITE
            ));
            search.setBackground(Color.WHITE);

            top.add(search, BorderLayout.CENTER);
            add(top, BorderLayout.NORTH);

            // ===== MAIN PANEL =====
            main = new JPanel(new GridLayout(0, 3, 25, 25));
            main.setBackground(new Color(20, 35, 70));
            main.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

            add(new JScrollPane(main), BorderLayout.CENTER);

            // LOAD ALL
            loadCards("");

            // SEARCH LOGIC
            search.addKeyListener(new KeyAdapter() {
                public void keyReleased(KeyEvent e) {
                    String text = search.getText().toLowerCase();
                    loadCards(text);
                }
            });

            setVisible(true);
        }

        // ===== LOAD CARDS =====
        void loadCards(String filter) {

            main.removeAll();

            for (Student s : students) {

                if (filter.isEmpty() ||
                    s.id.contains(filter) ||
                    s.name.toLowerCase().contains(filter)) {

                    main.add(createCard(s));
                }
            }

            main.revalidate();
            main.repaint();
        }

        // ===== CARD DESIGN =====
        JPanel createCard(Student s) {

            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(new Color(30, 50, 100));
            card.setBorder(BorderFactory.createLineBorder(new Color(0, 150, 255), 2));

            // ===== HEADER =====
            JPanel headerPanel = new JPanel(new BorderLayout());
            headerPanel.setBackground(new Color(0, 120, 255));

            JLabel header = new JLabel("STUDENT - " + s.id);
            header.setForeground(Color.WHITE);
            header.setFont(new Font("Segoe UI", Font.BOLD, 14));
            header.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

            JButton delete = new JButton("DELETE");
            delete.setForeground(Color.WHITE);
            delete.setBackground(new Color(200, 50, 50));
            delete.setFocusPainted(false);

            headerPanel.add(header, BorderLayout.WEST);
            headerPanel.add(delete, BorderLayout.EAST);

            card.add(headerPanel, BorderLayout.NORTH);

            // ===== BODY =====
            JPanel body = new JPanel();
            body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
            body.setBackground(new Color(30, 50, 100));

            body.add(makeLabel("NAME: " + s.name));
            body.add(makeLabel("BRANCH: " + s.branch));
            body.add(makeLabel("PHONE: " + s.phone));
            body.add(makeLabel("PARENT: " + s.parent));
            body.add(makeLabel("PARENT PHONE: " + s.parentPhone));
            body.add(makeLabel("ROOM: " + s.room));

            card.add(body, BorderLayout.CENTER);

            // ===== DELETE LOGIC =====
            delete.addActionListener(e -> {

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Delete " + s.name + " ?",
                        "CONFIRM",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    // remove student
                    students.remove(s);

                    // update room count
                    roomCount.put(s.room,
                            roomCount.getOrDefault(s.room, 1) - 1);

                    // save changes
                    saveData();

                    // refresh UI
                    loadCards(search.getText().toLowerCase());
                }
            });

            return card;
        }

        // ===== LABEL STYLE =====
        JLabel makeLabel(String text) {
            JLabel l = new JLabel(text);
            l.setFont(new Font("Segoe UI", Font.BOLD, 14));
            l.setForeground(Color.WHITE);
            l.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
            return l;
        }
    }

    // ================= HELPERS =================
    static KeyAdapter limit(int max) {
        return new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                JTextField t = (JTextField) e.getSource();
                if (!Character.isDigit(e.getKeyChar()) || t.getText().length() >= max)
                    e.consume();
            }
        };
    }

    static int assignRoom() {
        for (int i = 1; i <= 50; i++) {
            int c = roomCount.getOrDefault(i, 0);
            if (c < 3) {
                roomCount.put(i, c + 1);
                return i;
            }
        }
        return -1;
    }

    static void saveData() {
        try (PrintWriter pw = new PrintWriter("students.txt")) {
            for (Student s : students) {
                pw.println(s.name + "," + s.id + "," + s.branch + "," +
                        s.phone + "," + s.parent + "," + s.parentPhone + "," + s.room);
            }
        } catch (Exception e) {}
    }

    static void loadData() {
        File file = new File("students.txt");
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] p = line.split(",");

                if (p.length != 7) continue;

                int room = Integer.parseInt(p[6]);

                Student s = new Student(
                        p[0], p[1], p[2],
                        p[3], p[4], p[5],
                        room
                );

                students.add(s);

                roomCount.put(room,
                        roomCount.getOrDefault(room, 0) + 1);
            }

        } catch (Exception e) {
            System.out.println("Load error");
        }
    }
}