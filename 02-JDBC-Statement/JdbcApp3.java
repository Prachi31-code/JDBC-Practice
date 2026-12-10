package com.pack1;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.Scanner;


public class JdbcApp3 {
	static String driver ="oracle.jdbc.OracleDriver";
	static String DBurl ="jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname ="username";
	static String upwd="password";
	
	Scanner sc = new Scanner(System.in);
	
	static Connection getcon()
	{
		Connection con=null;
		try 
		{
			Class.forName(driver);//loading the driver
			con = DriverManager.getConnection(DBurl, uname,upwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	

	public void meth1()
	{
		System.out.println("Retriving the data from the employee table\n");
		try
		{
			Connection con=JdbcApp3.getcon();
			System.out.println("Connection created");
			Statement stm = con.createStatement();
			ResultSet rs = stm.executeQuery("SELECT * FROM employee");
			while(rs.next())
			{
				System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
					
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	public void meth2()
	{
		System.out.println("Inserting data in employee table");
		
		try
		{
			Connection con = JdbcApp3.getcon();
			Statement stmt=con.createStatement();
			
			System.out.println("Enter EmpId: ");
			String eid=sc.nextLine();
			System.out.println("Enter Employee first name: ");
			String efname=sc.nextLine();
			System.out.println("Enter Employee last name: ");
			String elname=sc.nextLine();
			System.out.println("Enter Employee salary: ");
			String esal=sc.nextLine();
			System.out.println("Enter Employee address: ");
			String eaddr=sc.nextLine();
			
			int rowCount = stmt.executeUpdate("insert into employee values('"+eid+"','"+efname+"','"+elname+"',"+esal+",'"+eaddr+"')");
			
			if(rowCount==1)
			{
				System.out.println(eid+"record inserted");
				
				System.out.println("Do you want to view the data(y/n)");
				char choice = sc.nextLine().charAt(0);
				switch(choice)
				{
				case 'y','Y'->new JdbcApp3().meth1();
				case 'n','N'->System.out.println("Thank you for entering the data!!");
				default -> System.out.println("Invalid input");
				}
				
			}
			else
			{
				throw new RuntimeException("Data not inserted into employee table");
			}
			
		}
		catch(SQLIntegrityConstraintViolationException sicve)
		{
			System.out.println("Duplicate empId's are not allowed");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	public void meth3()
	{
		System.out.println("Retrive specific data from employee table  based on empId");
		
		try
		{
			Connection con=JdbcApp3.getcon();
			Statement stmt=con.createStatement();
			System.out.println("Enter employee search id: ");
			String eid = sc.nextLine();
			ResultSet rs=stmt.executeQuery("select * from employee where eid='"+eid+"'");
			if(rs.next())
			{
				System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
			}
			else
			{
				System.out.println("Employee id not found");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public void meth4()
	{
		System.out.println("update employee sal in employee table based on eid");
		
		try
		{
			Connection con=JdbcApp3.getcon();
			Statement stmt=con.createStatement();
			System.out.println("Enter empId to update: ");
			String eid = sc.nextLine();
			System.out.println("Enter salary to update: ");
			int esal = Integer.parseInt(sc.nextLine());
			int rowCount = stmt.executeUpdate("update employee set esal="+esal+" where eid = '"+eid+"'");
			if(rowCount==1)
			{
				System.out.println("Employee salary updated successfully");
				System.out.println("Do you want to view the data(y/n)");
				char choice = sc.nextLine().charAt(0);
				switch(choice)
				{
				case 'y','Y'->new JdbcApp3().meth1();
				case 'n','N'->System.out.println("Thank you entering the data");
				default ->System.out.println("Invalid input");
				}
			}
			else
			{
				System.out.println("Invalid employee id");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
    public void meth5()
    {
    	System.out.println("deleting specific data from employee table based on eid");
    	try
    	{
    		Connection con = JdbcApp3.getcon();
    		Statement stmt = con.createStatement();
    		System.out.println("enter employee id: ");
    		String eid = sc.nextLine();
    		int rowCount = stmt.executeUpdate("Delete from employee where eid='"+eid+"'");
    		if(rowCount==1)
			{
				System.out.println("Employee data deleted successfully");
				System.out.println("Do you want to view the data(y/n)");
				char choice = sc.nextLine().charAt(0);
				switch(choice)
				{
				case 'y','Y'->new JdbcApp3().meth1();
				case 'n','N'->System.out.println("Thank you entering the data");
				default ->System.out.println("Invalid input");
				}
			}
			else
			{
				System.out.println("Invalid employee id");
			}
    		
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    }
   
	public static void main(String[] args) 
	{
		JdbcApp3 obj = new JdbcApp3();
      	obj.meth1();
 		obj.meth2();
	obj.meth3();
		obj.meth4();
	obj.meth5();
		
		

	}

}
