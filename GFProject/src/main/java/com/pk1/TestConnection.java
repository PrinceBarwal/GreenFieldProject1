package com.pk1;
import java.sql.*;
public class TestConnection {

	public static Connection createConnection() {
		Connection c = null;
		try {
			Class.forName("org.postgresql.Driver");
			c = DriverManager.getConnection("jdbc:postgresql://localhost:5432/CustomerDatabase", "postgres", "postgres");
			//System.out.println("New Connection Created");
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return c;
	}

}