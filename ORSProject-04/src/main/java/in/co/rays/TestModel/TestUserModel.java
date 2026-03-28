package in.co.rays.TestModel;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.management.modelmbean.ModelMBean;

import in.co.rays.BaseBean.UserBean;
import in.co.rays.Model.RoleModel;
import in.co.rays.Model.UserModel;
import in.co.rays.exception.ApplicationException;
import in.co.rays.exception.DatabaseException;

public class TestUserModel {

	public static void main(String[] args) throws ParseException, ApplicationException {

//		testnextPk();
//		testAdd();
//		testUpdate();
//		testDelete();
//		findByPk();
		//testSearch();
		testauthenticate();

	}
//	testNextpk method

	private static void testauthenticate() throws ApplicationException {
		UserModel model = new UserModel();
		UserBean bean = new UserBean();
	bean = model.authenticate("kirar54@gmail.com", "Akash@123");
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
			System.out.println(bean.getMobileNo());
			System.out.println(bean.getRoleId());
			System.out.println(bean.getGender());
			System.out.println(bean.getCreatedBy());
			System.out.println(bean.getModifiedBy());
			System.out.println(bean.getCreatedDatetime());
			System.out.println(bean.getModifiedDatetime());

			
		}
		
		
		
		
	

	public static void testnextPk() {

		try {
			UserModel model = new UserModel();
			long l = model.nextPk();
			System.out.println("nextPk " + l);
		} catch (DatabaseException e) {

			e.printStackTrace();
		}
	}

//	TestAdd method
	public static void testAdd() throws ParseException {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		UserBean bean = new UserBean();

		bean.setFirstName("Abhishek ");
		bean.setLastName("yadav");
		bean.setLogin("kirar54@gmail.com");
		bean.setPassword("Abhi1234");
		bean.setDob(sdf.parse("2005-07-13"));
		bean.setMobileNo("8109276890");
		bean.setRoleId(1);
		bean.setGender("male");
		bean.setCreatedBy("root");
		bean.setModifiedBy("root");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			UserModel model = new UserModel();

			long pk = model.add(bean);
			System.out.println("Data add successfully Pk :" + pk);

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

//	TestUpdate

	public static void testUpdate() throws ParseException {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		UserBean bean = new UserBean();

		bean.setId(1);
		bean.setFirstName("Abhishek ");
		bean.setLastName("yadav");
		bean.setLogin("kirar@gmail.com");
		bean.setPassword("Abhi1234");
		bean.setDob(sdf.parse("2005-07-13"));
		bean.setMobileNo("8109276890");
		bean.setRoleId(1);
		bean.setGender("male");
		bean.setCreatedBy("root");
		bean.setModifiedBy("root");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		UserModel model = new UserModel();
		try {
			model.update(bean);
			System.out.println("Data update successfully");
		} catch (ApplicationException e) {
			e.printStackTrace();
		}

	}

	public static void testDelete() {

		UserBean bean = new UserBean();

		bean.setId(2);

		UserModel model = new UserModel();
		try {
			model.delete(bean);
			System.out.println("Data Deleted successfully");
		} catch (ApplicationException e) {
			e.printStackTrace();
		}
	}

	public static void findByPk() throws ApplicationException {

		UserBean bean = new UserBean();

		UserModel model = new UserModel();
		bean = model.findByPk(2);

		System.out.println(bean.getId());
		System.out.println(bean.getFirstName());
		System.out.println(bean.getLastName());
		System.out.println(bean.getLogin());
		System.out.println(bean.getPassword());
		System.out.println(bean.getDob());
		System.out.println(bean.getMobileNo());
		System.out.println(bean.getRoleId());
		System.out.println(bean.getGender());
		System.out.println(bean.getCreatedBy());
		System.out.println(bean.getModifiedBy());
		System.out.println(bean.getCreatedDatetime());
		System.out.println(bean.getModifiedDatetime());

		System.out.println("nextPk ");
	}

	public static void testSearch() throws ApplicationException {

		UserBean bean = new UserBean();

		UserModel model = new UserModel();
		List<UserBean> list = model.search(null);

		Iterator<UserBean> it = list.iterator();
		while (it.hasNext()) {
			bean = it.next();

			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
			System.out.println(bean.getMobileNo());
			System.out.println(bean.getRoleId());
			System.out.println(bean.getGender());
			System.out.println(bean.getCreatedBy());
			System.out.println(bean.getModifiedBy());
			System.out.println(bean.getCreatedDatetime());
			System.out.println(bean.getModifiedDatetime());

		}

	}
}
