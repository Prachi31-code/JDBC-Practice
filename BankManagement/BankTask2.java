package labQuetion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class BankTask2 {
static String  driver = "oracle.jdbc.OracleDriver";
static String url = "jdbc:oracle:thin:@localhost:1521:free";
static String uname = "prachi";
static String psw = "******";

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
		e.printStackTrace();	}
	return con;
	
}
public static void createTable()
{
	try {
		Connection con = getcon();
		Statement stm = con.createStatement();
		String query = "create table bank (acc_no number primary key,holder_name varchar2(50),balance number,branch varchar2(50))";
		stm.executeUpdate(query);
		System.out.println("table created successfully");
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
}
public static void insert()
{
	Connection con = getcon();
	try {
		Statement stm1 = con.createStatement();
		System.out.println("enter accNo");
		int accNo = sc.nextInt();
		sc.nextLine();
		System.out.println("enter name");
		String name = sc.nextLine();
		
		System.out.println("enter balance");
		int balance = sc.nextInt();
		sc.nextLine();
		System.out.println("enter branch");
		String branch = sc.nextLine();
		
		
		String query = "insert into bank values("+accNo+",'"+name+"',"+balance+",'"+branch+"')";
	
		int count = stm1.executeUpdate(query);
		
		System.out.println("data inserted successfully");
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
}
public static void display()
{
	try {
		Connection con = getcon();
		PreparedStatement pst3 = con.prepareStatement("select * from bank");
		ResultSet rs = pst3.executeQuery();
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+rs.getString(4));
		}
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
}

public static void update() throws Exception
{
	Connection con = getcon();
	System.out.println("enter acc no ");
	int accno = sc.nextInt();
	sc.nextLine();
	
	System.out.println("enter balance");
	int balance = sc.nextInt();
	sc.nextLine();
	PreparedStatement pst4 = con.prepareStatement("update bank set balance = ? where acc_no = ?");
	pst4.setInt(1, balance);
	pst4.setInt(2, accno);
	 int rows = pst4.executeUpdate();
	 if(rows>0)
	 {
		 System.out.println("row updated");
	 }
	 else {
		 System.out.println("acc no not found");
	 }
}

public static void delete()
{
	try {
		Connection con = getcon();
		System.out.println("enter id ");
		int id = sc.nextInt();
		sc.nextLine();
		PreparedStatement pst5 = con.prepareStatement("delete from bank where acc_no = ?");
		pst5.setInt(1, id);
		int rows = pst5.executeUpdate();
		if(rows>0)
		{
			System.out.println("delete successfully");
		}
		else {
			System.out.println("acc no not found");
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
		System.out.println("enter acc no");
		int accNo = sc.nextInt();
		sc.nextLine();
		PreparedStatement pst6 = con.prepareStatement("select acc_no ,holder_name,balance,branch from bank where acc_no = ?");
		pst6.setInt(1,accNo);
		ResultSet rs = pst6.executeQuery();
		if(rs.next())
		{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3)+" "+rs.getString(4));
		}
		else {
			System.out.println("account not found");
		}
		
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
}
public static void main(String[] args) throws Exception {
	BankTask2 bt = new BankTask2();
	//bt.createTable();
	//bt.insert();
	//bt.display();
	//bt.update();
	//bt.delete();
	bt.search();
	
}

}
