package practiceQuestion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class StudentTask1 {
static String driver = "oracle.jdbc.OracleDriver";
static String url = "jdbc:oracle:thin:@localhost:1521:free";
static String uname = "prachi";
static String psw = "*****";
 static Scanner sc = new Scanner(System.in);
static Connection getcon()
{
		Connection con = null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url,uname,psw);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
}
public static void insert() {

    try {

        

        Connection con = getcon();

        Statement stm = con.createStatement();

        System.out.println("Enter Student ID:");
        int sid = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter Course:");
        String course = sc.nextLine();

        System.out.println("Enter Fees:");
        double fees = sc.nextDouble();

        String query = "INSERT INTO clgStudent VALUES(" + sid + ",'"  + name + "','" + course + "'," + fees + ")";

        stm.executeUpdate(query);

        System.out.println("Record inserted successfully!");

        stm.close();
        con.close();

    } catch(Exception e) {
        e.printStackTrace();
    }
}
 public static void display()
 {
	 try {
		 Connection con = getcon();
		 Statement stm2 = con.createStatement();
		 String query = "select * from clgStudent";
		 ResultSet rs = stm2.executeQuery(query);
		 while(rs.next())
		 {
			 System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		 }
	 }
	 catch(Exception e)
	 {
		 e.printStackTrace();
	 }
 }
 
 public static void update()
 {
	try {
		Connection con = getcon();
		System.out.println("enter id to be updated");
		int id = sc.nextInt();
		System.out.println("enter fees to be updated");
		int fees = sc.nextInt();
		
		PreparedStatement pst1 = con.prepareStatement("update clgStudent set fees = ? where sid = ?");
		pst1.setInt(1, fees);
		pst1.setInt(2, id);
		pst1.executeUpdate();
		System.out.println("fees updated");
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
 }
 
 public static void delete()
 {
	 try {
		 Connection con = getcon();
		 System.out.println("enter id to delete ");
		 int id1 = sc.nextInt();
		 PreparedStatement pst2 = con.prepareStatement("delete from clgStudent where sid = ?");
		 pst2.setInt(1, id1);
		int rows =  pst2.executeUpdate();
		if(rows>0)
		{
			System.out.println("record deleted successfully");
		}
		else {
			System.out.println("student id not found");
		}
		 
	 }
	 catch(Exception e)
	 {
		 e.printStackTrace();
	 }
 }
 
 public static void search()
 {
	 try {
		 Connection con = getcon();
		 System.out.println("enter id to search");
		 int sid = sc.nextInt();
		 PreparedStatement pst3 = con.prepareStatement("select sid , name,course,fees from clgStudent where sid = ?");
		 pst3.setInt(1,sid);
		 ResultSet rs = pst3.executeQuery();
		 if(rs.next())
		 {
			 System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));
		 }
		 else {
			 System.out.println("not found");
		 }
	 }
	 catch(Exception e)
	 {
		 e.printStackTrace();
	 }
 }
 
 
 public static void main(String[] args) {
	 StudentTask1 st = new StudentTask1();
//	 st.insert();
//	 st.display();
//	 st.update();
//	 st.delete();
	 st.search();
}

}
