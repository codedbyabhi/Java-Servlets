package com.emp.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.emp.Bean.EmpBean;

public class ViewEmpDAO {

	public ArrayList<EmpBean> al = new ArrayList<EmpBean>();

	public ArrayList<EmpBean> reteriveData() {

		try {
			Connection con = DBConnect.getCon();
			PreparedStatement pst = con.prepareStatement("select * from employee");
			ResultSet rs = pst.executeQuery();
			while (rs.next()) {

				EmpBean eb = new EmpBean();

				eb.setEmpId(rs.getString(1));
				eb.setEmpFName(rs.getString(2));
				eb.setEmpLName(rs.getString(3));
				eb.setEmpSal(rs.getInt(4));
				eb.setEmpAdd(rs.getString(5));

				al.add(eb);
			}

		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return al;
	}

}
