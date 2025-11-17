package com.farmToTable.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingletonConnection {

private static SingletonConnection instance;
	
private Connection connection;

	private SingletonConnection() throws ClassNotFoundException, SQLException {
	
		Class.forName("com.mysql.cj.jdbc.Driver");
		connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo","root","J$4abdulla");
		
	}
	
	
	public static SingletonConnection getInstance() throws ClassNotFoundException, SQLException {
		if(instance == null) {			
			instance = new SingletonConnection();
			System.out.println("new instance made");
		}
		return instance;
	}
	
	public Connection getConnection() {
        return connection;
    }

    // Close the connection when needed
    private void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
	
    
    @Override
    public void finalize() {
            try {
            	closeConnection();
                this.instance=null;
                //System.out.println("DatabaseConnection object is being garbage collected.");
                
				super.finalize();
			} catch (Throwable e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
    }

}
