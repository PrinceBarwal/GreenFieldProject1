package com.pk1;
import java.io.FileReader;
import java.sql.*;
import com.opencsv.CSVReader;

public class Operations {
	public static void createRecordUsingCSVFile() {

		try {
			String csvFile = "C:\\Users\\350621\\eclipse-workspace\\GFProject\\src\\main\\resources\\testCSVData.csv";

	        String insertQuery = "INSERT INTO public.\"CustomerTable\"(" +
	                "\"Cust_Id\", \"Cust_Name\", \"Cust_Address\", \"Cust_Info\") " +
	                "VALUES (?, ?, ?, ?)";

	            Connection conn = TestConnection.createConnection();
	            CSVReader reader = new CSVReader(new FileReader(csvFile));
	            PreparedStatement pstmt = conn.prepareStatement(insertQuery);
	       

	            String[] row;
	            reader.readNext();  // Skip header (if CSV has header)

	            while ((row = reader.readNext()) != null) {
	                pstmt.setString(1, row[0]);
	                pstmt.setString(2, row[1]);
	                pstmt.setString(3, row[2]);
	                pstmt.setString(4, row[3]);

	                pstmt.addBatch();
	            }

	            pstmt.executeBatch();
	            System.out.println("Records inserted successfully!");
	            pstmt.close();
				conn.close();

	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
		
	}
	
	
	public static void getCustomerRecords() {
		try {
			Connection con = TestConnection.createConnection();
			Statement state = con.createStatement();
			ResultSet rs = state.executeQuery("SELECT * FROM public.\"CustomerTable\"\r\n");
			while(rs.next()) {
				String cust_Id = rs.getString("Cust_Id");
				String cust_Name = rs.getString("Cust_Name");
				String cust_Address = rs.getString("Cust_Address");
				String cust_Info = rs.getString("Cust_Info");
				System.out.println("Customer Data "+cust_Id+" "+cust_Name+" "+cust_Address+" "+cust_Info);
			}
			rs.close();
			state.close();
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
