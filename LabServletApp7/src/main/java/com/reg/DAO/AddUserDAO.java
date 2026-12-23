package com.reg.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.reg.Bean.UserBean;

public class AddUserDAO {
	
	public int insertData(UserBean ub) {
		
		int rowCount = 0;
		try {
			Connection con = DBConnect.getCon();
			PreparedStatement pst = con.prepareStatement("insert into users values(?,?,?)");
			pst.setString(1, ub.getName());
			pst.setString(2, ub.getEmail());
			pst.setString(3, ub.getPassword());
			
			rowCount = pst.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rowCount;
	}
}
