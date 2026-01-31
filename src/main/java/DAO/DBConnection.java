package DAO;

import java.sql.Connection;
import java.sql.DriverManager;


public class DBConnection {
	public static Connection con=null;
static {
	try {
		Class.forName(DBInfo.driver);
		con = DriverManager.getConnection(DBInfo.dbURL,DBInfo.dbUName,DBInfo.dbPWord);
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} 
}
	public static Connection getConnection() {
		return con;
	}
}

