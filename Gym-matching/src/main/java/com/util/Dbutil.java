package com.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Dbutil {
	  private static final String URL = "jdbc:mysql://localhost:3306/batch612";
	    private static final String USER = "root";
	    private static final String PASSWORD = "root";

	    static {
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public static Connection getConnection() throws Exception {
	        return DriverManager.getConnection(URL, USER, PASSWORD);
	    }

}
