package controller;

import java.util.Scanner;
import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/todo";
        String username = "root";
        String password = "1613";
        Connection con = DriverManager.getConnection(url, username, password);
        int choice;
        do {
            System.out.println("****** Welcome to To-Do List ******");
            System.out.println("1.Add new Task");
            System.out.println("2.View Task");
            System.out.println("3.Delete Task");
            System.out.println("4.Update Task");
            System.out.println("5.Exit");
            System.out.println("****************************");
            System.out.println("Enter your choice by number");
            choice = sc.nextInt();
            if (choice == 1) {
                sc.nextLine();
                System.out.println("***************** Add new task******************");
                System.out.println("Enter the task name");
                String taskname = sc.nextLine();
                System.out.println("Enter the author name");
                String authorname = sc.nextLine();
                System.out.println("taskstatus");
                String taskstatus = sc.nextLine();
                String query = "insert into todolist(taskname,authorname,taskstatus) values(?,?,?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, taskname);
                ps.setString(2, authorname);
                ps.setString(3, taskstatus);
                ps.executeLargeUpdate();
                System.out.println("Task added Successfully");
            } else if (choice == 2) {
                System.out.println("**************** view task*******************");
                System.out.printf("%-20s %-20s %-20s %s\n", "TaskId", "Taskname", "tAuthorname", "Status");
                Statement s = con.createStatement();
                ResultSet rs = s.executeQuery("select * from todolist");
                while (rs.next()) {
                    System.out.printf("%-20s %-20s %-20s %s\n", rs.getInt("tid"), rs.getString("taskname"),
                            rs.getString("authorname"), rs.getString("taskstatus"));
                }
            }
            else if(choice==3)
            {
                 System.out.println("******************Delete task *****************");
                 System.out.println("Enter the Id to delete");
                 int id = sc.nextInt();
                 String query ="delete from todolist where tid=?";
                 PreparedStatement ps = con.prepareStatement(query);
                 ps.setInt(1,id);
                 ps.executeUpdate();
    
                 System.out.println("Task deleted successfully");

            }
            else if(choice==4)
            {
                System.out.println("********************* Updatentask *********************");
                System.out.println("Enter the ID to update");
                int id = sc.nextInt();
                System.out.println("Enter the upadated status");
                String status = sc.next();
                String query = "update todolist set taskstatus=? where tid=?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1,status);
            
                ps.setInt(2,id);
                ps.executeUpdate();
                System.out.println("Task updated successfully");
            }
        
            }
         while (choice != 5);

    }
}
