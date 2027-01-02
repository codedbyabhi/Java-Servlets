package com.user.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.user.Bean.UserBean;

public class UpdateProfileDAO {

	public int updateData(UserBean ub) {
		int rowCount = 0;
		try {
			Connection con = DBConnect.getCon();
			PreparedStatement pst = con.prepareStatement
					("update registration set FIRSTNAME=? , LASTNAME=? , MAILID=? , PHONE=? where USERNAME=?");
			pst.setString(1, ub.getFirstName());
			pst.setString(2, ub.getLastName());
			pst.setString(3, ub.getMailId());
			pst.setString(4, ub.getPhone());
			pst.setString(5, ub.getUserName());

			rowCount = pst.executeUpdate();
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return rowCount;
	}

}
