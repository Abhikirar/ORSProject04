package in.co.rays.TestModel;

import java.beans.beancontext.BeanContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.management.modelmbean.ModelMBean;

import in.co.rays.BaseBean.RoleBean;
import in.co.rays.Model.RoleModel;
import in.co.rays.exception.ApplicationException;
import in.co.rays.util.JDBCDataSource;

public class TestRoleModel {

	public static RoleModel model = new RoleModel();

	public static void main(String[] args) throws Exception {
		// test nextPk
//		 Testadd();
//		 TestUpdate();
//		testDelete();
//		findByPk();
		testsearch();

	}

//	private static void findByPk() {
//		// TODO Auto-generated method stub
//
//	}

	public static void Testadd() throws Exception {

		RoleBean bean = new RoleBean();
		bean.setName("Student1");
		bean.setDescription("Student1");
		bean.setCreatedBy("admin");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		model.add(bean);
		System.out.println("data store succesfuly");

	}

//	Update **
	public static void TestUpdate() throws Exception {

		RoleBean bean = new RoleBean();

		bean.setName("Abhishek");
		bean.setDescription("Bse.cs");
		bean.setCreatedBy("Abhi");
		bean.setModifiedBy("Abhi");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		model.update(bean);
	}

//	Delete**
	public static void testDelete() throws Exception {

		RoleBean bean = new RoleBean();

		bean.setId(1);

		model.delete(bean);
		System.out.println("Data delete in st_role");
	}

	public static void findByPk() throws Exception {

		RoleBean bean = model.findByPK(2L);

		System.out.println(bean.getId());
		System.out.println(bean.getName());
		System.out.println(bean.getDescription());
	}

	public static void testsearch() {

		try {
			RoleBean bean = new RoleBean();
			List list = new ArrayList();
			bean.setName("student");
			bean.setDescription("student");

			list = model.search(bean);
			if (list.size() < 0) {
				System.out.println("test search failed");
			}
			Iterator it = list.iterator();
			while (it.hasNext()) {

				System.out.println(bean.getId());
				System.out.println(bean.getDescription());
				System.out.println(bean.getCreatedBy());
				System.out.println(bean.getModifiedBy());
				System.out.println(bean.getCreatedDatetime());
				System.out.println(bean.getModifiedDatetime());

			}

		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
