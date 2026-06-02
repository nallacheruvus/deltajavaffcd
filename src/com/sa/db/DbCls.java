package com.sa.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DbCls implements DbConsts {
	static Connection conn = null;
	static {
		try {
			conn = DriverManager.getConnection(connStr, user, pass);
		} catch (SQLException e) {
//			e.printStackTrace();
		}
	}

	public List<Dishes> retDish() {
		List<Dishes> li = new ArrayList<Dishes>();
		try {
			var st = conn.createStatement();
			var rs = st.executeQuery(querya);
			while (rs.next()) {
				li.add(new Dishes(rs.getString(1), rs.getInt(2), rs.getInt(3), rs.getInt(4)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}
}
