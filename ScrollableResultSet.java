package labQuetion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ScrollableResultSet {
static String driver = "oracle.jdbc.OracleDriver";
static String url = "jdbc:oracle:thin:@localhost:1521:FREE";
static String uname = "prachi";
static String psw = "******";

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

public static void  Operation()
{
	try {
	Connection con = ScrollableResultSet.getcon();
	Statement stm = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE ,ResultSet.CONCUR_READ_ONLY);
	String query = "select * from studentlab";
	ResultSet rs = stm.executeQuery(query);
	while(rs.next())
	{
	System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));	
	
	}
	System.out.println("========================================");
	
	while(rs.previous())
	{
		System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));	
			
	}
	System.out.println("========================================");
	
	
	rs.first();
	System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));	
	
	//rs.last();
	//System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));	
	
	rs.absolute(5);
	System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));	
	
	rs.absolute(2);
	System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));	
	
	rs.relative(3);
	System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4));	
	
	
	}
	
	catch(Exception e)
	{
		e.printStackTrace();
	}
}
public static void main(String[]args)
{
	ScrollableResultSet sc = new ScrollableResultSet();
	sc.Operation();
}

}
