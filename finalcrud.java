import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

class finalcrud {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/college";
        String user = "root";
        String pass = "Amma@143";

        int choice;

        try {
            Class.forName(driver);
            Connection con = DriverManager.getConnection(url, user, pass);

            do {
                System.out.println("\n============================");
                System.out.println("      STUDENT MENU");
                System.out.println("============================");
                System.out.println("1. Insert");
                System.out.println("2. View");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exit");
                System.out.println("============================");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("\n--- Insert Student ---");

                        String insertQuery = "INSERT INTO Student VALUES (?,?,?)";
                        PreparedStatement insertStmt = con.prepareStatement(insertQuery);

                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();

                        insertStmt.setInt(1, id);
                        insertStmt.setString(2, name);
                        insertStmt.setInt(3, age);

                        int inserted = insertStmt.executeUpdate();

                        if (inserted > 0)
                            System.out.println("Student inserted successfully!");
                        else
                            System.out.println("Insert failed!");

                        break;

                    case 2:
                        System.out.println("\n--- Student Records ---");

                        PreparedStatement viewStmt = con.prepareStatement("SELECT * FROM Student");
                        ResultSet rs = viewStmt.executeQuery();

                        boolean hasData = false;

                        while (rs.next()) {
                            hasData = true;
                            System.out.println("----------------------------");
                            System.out.println("ID   : " + rs.getInt(1));
                            System.out.println("Name : " + rs.getString(2));
                            System.out.println("Age  : " + rs.getInt(3));
                        }

                        if (!hasData)
                            System.out.println("No records found!");

                        System.out.println("----------------------------");

                        break;

                    case 3:
                        System.out.println("\n--- Update Menu ---");
                        System.out.println("1. Update Name");
                        System.out.println("2. Update Age");
                        System.out.println("3. Update Both");
                        System.out.print("Enter your choice: ");

                        int ch = sc.nextInt();

                        switch (ch) {

                            case 1:
                                System.out.print("Enter ID: ");
                                int uid = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Enter new name: ");
                                String uname = sc.nextLine();

                                PreparedStatement psName = con.prepareStatement(
                                        "UPDATE Student SET Name=? WHERE Student_id=?");

                                psName.setString(1, uname);
                                psName.setInt(2, uid);

                                int r1 = psName.executeUpdate();

                                if (r1 > 0)
                                    System.out.println("Name updated successfully!");
                                else
                                    System.out.println("Record not found!");

                                break;

                            case 2:
                                System.out.print("Enter ID: ");
                                int aid = sc.nextInt();

                                System.out.print("Enter new age: ");
                                int uage = sc.nextInt();

                                PreparedStatement psAge = con.prepareStatement(
                                        "UPDATE Student SET Age=? WHERE Student_id=?");

                                psAge.setInt(1, uage);
                                psAge.setInt(2, aid);

                                int r2 = psAge.executeUpdate();

                                if (r2 > 0)
                                    System.out.println("Age updated successfully!");
                                else
                                    System.out.println("Record not found!");

                                break;

                            case 3:
                                System.out.print("Enter ID: ");
                                int bid = sc.nextInt();

                                System.out.print("Enter new age: ");
                                int bage = sc.nextInt();
                                sc.nextLine();

                                System.out.print("Enter new name: ");
                                String bname = sc.nextLine();

                                PreparedStatement psBoth = con.prepareStatement(
                                        "UPDATE Student SET Age=?, Name=? WHERE Student_id=?");

                                psBoth.setInt(1, bage);
                                psBoth.setString(2, bname);
                                psBoth.setInt(3, bid);

                                int r3 = psBoth.executeUpdate();

                                if (r3 > 0)
                                    System.out.println("Record updated successfully!");
                                else
                                    System.out.println("Record not found!");

                                break;

                            default:
                                System.out.println("Invalid option!");
                        }

                        break;

                    case 4:
                        System.out.print("\nEnter ID to delete: ");
                        int did = sc.nextInt();

                        PreparedStatement delStmt = con.prepareStatement(
                                "DELETE FROM Student WHERE Student_id=?");

                        delStmt.setInt(1, did);

                        int deleted = delStmt.executeUpdate();

                        if (deleted > 0)
                            System.out.println("✔ Record deleted successfully!");
                        else
                            System.out.println("✖ Record not found!");

                        break;

                    case 5:
                        System.out.println("\n============================");
                        System.out.println("   Thank You! Exiting...");
                        System.out.println("============================");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}