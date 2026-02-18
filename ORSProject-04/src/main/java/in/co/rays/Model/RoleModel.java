package in.co.rays.Model;

import java.beans.beancontext.BeanContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import in.co.rays.BaseBean.RoleBean;
import in.co.rays.util.JDBCDataSource;

//next pk method**

public class RoleModel {
	public Integer nextPk() throws Exception {

		Connection conn = null;
		int pk = 0;

		conn = JDBCDataSource.getConnection();
		PreparedStatement pstmt = conn.prepareStatement("select max(id) from st_role");
		ResultSet rs = pstmt.executeQuery();
		while (rs.next()) {
			pk = rs.getInt(1);
		}
		rs.close();
		pstmt.close();

		JDBCDataSource.closeConnection(conn);

		return pk + 1;
	}
	// Add method**

	public long add(RoleBean bean) throws Exception {

		Connection conn = null;
		int pk = 0;

		pk = nextPk();
		conn = JDBCDataSource.getConnection();
		conn.setAutoCommit(false);

		PreparedStatement pstmt = conn.prepareStatement("insert into st_role values(?, ?, ?, ?, ?, ?, ?)");
		pstmt.setInt(1, pk);
		pstmt.setString(2, bean.getName());
		pstmt.setString(3, bean.getDescription());
		pstmt.setString(4, bean.getCreatedBy());
		pstmt.setString(5, bean.getModifiedBy());
		pstmt.setTimestamp(6, bean.getCreatedDatetime());
		pstmt.setTimestamp(7, bean.getModifiedDatetime());
		pstmt.executeUpdate();
		conn.commit();
		pstmt.close();
		System.out.println("Data store succefully");

		return pk;
	}
///*Update method**
	
	public void update(RoleBean bean) throws Exception {
		
		Connection conn = null;
		
		conn = JDBCDataSource.getConnection();
		
		conn.setAutoCommit(false);
		
		PreparedStatement pstmt = conn.prepareStatement(
				"update st_role set name = ?, description = ?, created_by = ?, modified_by = ?, created_datetime = ?, modified_datetime = ? where id = ?");
		pstmt.setString(1, bean.getName());
		pstmt.setString(2, bean.getDescription());
		pstmt.setString(3, bean.getCreatedBy());
		pstmt.setString(4, bean.getModifiedBy());
		pstmt.setTimestamp(5, bean.getCreatedDatetime());
		pstmt.setTimestamp(6, bean.getModifiedDatetime());
		pstmt.setLong(7, bean.getId());
	int i =	pstmt.executeUpdate();
		System.out.println(i + "Query ok, the rows affeced");
		conn.commit();
		pstmt.close();
		 
	}
	 public void delete(RoleBean bean) throws Exception {
		 
		 Connection conn = null;
		conn = JDBCDataSource.getConnection();
		conn.setAutoCommit(false);
		
		PreparedStatement pstmt = conn.prepareStatement("delete from st_role where id = ?");
		pstmt.setLong(1, bean.getId());
		pstmt.executeUpdate();
		conn.commit();
		 pstmt.close();
	 }

}
