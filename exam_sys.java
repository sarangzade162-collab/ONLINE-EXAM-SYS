
import java.sql.*;
import java.util.*;

public class exam_sys {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/online_exam?useSSL=false";
        String user = "root";
        String password = "Password@011";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("<<< ONLINE EXAM SYSTEM >>>");
            while (true) {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {

                    System.out.print("Naam : ");
                    String name = sc.nextLine();

                    System.out.print("Seat no. : ");
                    String Seat_no = sc.nextLine();

                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    String sql = "INSERT INTO students(name,Seat_no,password) VALUES(?,?,?)";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, name);
                    ps.setString(2, Seat_no);
                    ps.setString(3, pass);

                    ps.executeUpdate();

                    System.out.println("Registration hogaya!");

                } else if (ch == 2) {

                    System.out.print("Seat_no. : ");
                    String Seat_no = sc.nextLine();

                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    String sql = "SELECT * FROM students WHERE Seat_no=? AND Password=?";
                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setString(1, Seat_no);
                    ps.setString(2, pass);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {

                        int id = rs.getInt("student_id");

                        System.out.println("\nWelcome " + rs.getString("name"));

                    while (true) {
                            System.out.println("1. Exam dena hn ");
                            System.out.println("2. Result dekhao ");
                            System.out.println("3. Logout");
                            System.out.print("Enter choice: ");
                            int choice = sc.nextInt();

                    if (choice == 1) {

                                String q = "SELECT * FROM questions";
                                Statement st = con.createStatement();
                                ResultSet qr = st.executeQuery(q);

                                int total = 0;
                                int marks = 0;

                                while (qr.next()) {

                                    total++;

                                    System.out.println("\nQ" + total + ". " + qr.getString("question"));
                                    System.out.println("1. " + qr.getString("option1"));
                                    System.out.println("2. " + qr.getString("option2"));
                                    System.out.println("3. " + qr.getString("option3"));
                                    System.out.println("4. " + qr.getString("option4"));

                                    System.out.print("Enter your answer: ");
                                    int ans = sc.nextInt();

                                    if (ans == qr.getInt("answer")) {
                                        marks++;
                                    }
                                }

                                System.out.println("\n===== EXAM RESULT =====");
                                System.out.println("Total Questions: " + total);
                                System.out.println("Correct Answers: " + marks);
                                System.out.println("Wrong Answers: " + (total - marks));
                                System.out.println("Your Marks: " + marks + "/" + total);

                                String insert = "INSERT INTO results(student_id,total_questions,marks) VALUES(?,?,?)";
                                PreparedStatement ps2 = con.prepareStatement(insert);

                                ps2.setInt(1, id);
                                ps2.setInt(2, total);
                                ps2.setInt(3, marks);

                                ps2.executeUpdate();

                                System.out.println("Result saved successfully!");

                    } else if (choice == 2) {

                                String sql2 = "SELECT * FROM results WHERE student_id=?";
                                PreparedStatement ps2 = con.prepareStatement(sql2);

                                ps2.setInt(1, id);

                                ResultSet r = ps2.executeQuery();

                                System.out.println("===== TERA RESULT =====");

                                while (r.next()) {
                                    System.out.println("Total Questions: " + r.getInt("total_questions"));
                                    System.out.println("Marks: " + r.getInt("marks")+"/5");
                                    System.out.println("----------------------");
                                }

                      } else if (choice == 3) {
                                System.out.println("Logged out hogaya!");
                                break;
                            } else {
                                System.out.println("Invalid choice!");
                            }
                        }

                    } else {
                        System.out.println("Invalid Seat_no. or password!");
                    }

                }
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
