package sql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class jbdcconnection {
	
	@Test(dataProvider ="DB")
	public void validatedatabase(String un, String pwd) {
		System.out.println(un);
		System.out.println(pwd);

		
	}
	
	@DataProvider(name ="DB")
	public String [][] fetchDP() throws ClassNotFoundException, SQLException {
		String data [][] =fetchdatafromdatabase();
		return data;
		
	}
	
	public String [][] fetchdatafromdatabase() throws ClassNotFoundException, SQLException{
		Class.forName("com.mysql.jdbc.driver");
		String url ="jdbc:mysql://localhost:3306/testdata";
		String un ="root";
		String pwd = "root";
		String q = "select * from product";
		
		Connection connection = DriverManager.getConnection(url, un, pwd);
		Statement createStatement = connection.createStatement();
		ResultSet rs = createStatement.executeQuery(q);
		rs.last();
		int row = rs.getRow();
		System.out.println("number of row: "+row);
		ResultSetMetaData metaData = rs.getMetaData();
		int columnCount = metaData.getColumnCount();
		System.out.println("number of colum: "+columnCount);
		
		String data [][] = new String [row][columnCount];
		int i=0;
				while(rs.next()) {
					for(int j=0;j<columnCount;j++) {
						data[i][j]=rs.getString(j+1);

					System.out.println(data[i][j]);	
					}
					i++;
				}
		
		
		return data;
		
	}
	
	
	

}




