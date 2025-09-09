package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import org.springframework.stereotype.Component;

import com.dto.MailPojo;
import com.jdbc.Jdbc;

@Component
public class MailDao {
	
	

	public String mailSender(MailPojo datas) {
		Connection con = null;
		PreparedStatement ps = null;
		String sql = null;
		String sts = null;
		try {
			if(con == null) {
				con = Jdbc.getConnection();
			}
			sql = "{call contact(?,?,?,?)}";
			ps = con.prepareStatement(sql);
			ps.setString(1, datas.getName());
			ps.setString(2,datas.getPhone());
			ps.setString(3, datas.getEmail());
			ps.setString(4, datas.getMsg());
			
			int res = ps.executeUpdate();
			return sts = res>0 ? "Mail Sent":"Server side error";
		}catch(Exception e) {
			return sts = null;
		}finally {
			if(con != null) {
				try {
					con.close();
					con = null;
				}catch(Exception e) {
					throw new RuntimeException("Dao error : "+e.getMessage());
				}
			}if(ps != null) {
				try {
					ps.close();
					ps = null;
				}catch(Exception e) {
					throw new RuntimeException("Dao error : "+e.getMessage());
				}
			}
		}
	}
	
}
