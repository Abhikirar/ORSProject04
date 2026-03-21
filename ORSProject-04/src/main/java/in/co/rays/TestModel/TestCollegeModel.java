package in.co.rays.TestModel;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.management.modelmbean.ModelMBean;

import in.co.rays.BaseBean.CollegeBean;
import in.co.rays.Model.CollegeModel;
import in.co.rays.Model.CourseModel;
import in.co.rays.exception.ApplicationException;
import in.co.rays.exception.DatabaseException;

public class TestCollegeModel {
	public static void main(String[] args) throws ApplicationException {
//		testNextPk();
//		 testAdd();
//		testUpdate();
//		testDelete();
//		findByPk();
//		testsearch();
		findByName();
	}

//	==========NextPk=========
	public static void testNextPk() {

		try {
			CollegeModel model = new CollegeModel();
			long l = model.nextPk();
			System.out.println("nextPk : " + 1);
		} catch (DatabaseException e) {

			e.printStackTrace();
		}

	}

//     ===========TestAdd==========
	public static void testAdd() {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		CollegeBean bean = new CollegeBean();

//		bean.setId(2);
		bean.setName("med college");
		bean.setAddress("Rajendra Nagar");
		bean.setState("madhay predesh");
		bean.setCity("indore");
		bean.setPhoneNo("6780965432");
		bean.setCreatedBy("Manger");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			CollegeModel model = new CollegeModel();
			long pk = model.add(bean);
			System.out.println("Data add successfully Pk :" + pk);
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

//	  ============Update========

	public static void testUpdate() {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		CollegeBean bean = new CollegeBean();

		bean.setId(2);
		bean.setName("SGSCITS");
		bean.setAddress("city ");
		bean.setState("madhay predesh");
		bean.setCity("INDORE");
		bean.setPhoneNo("5679765432");
		bean.setCreatedBy("admin");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			CollegeModel model = new CollegeModel();
			model.update(bean);
			System.out.println("Data update successfully Pk :");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
//	=============Delete============

	public static void testDelete() {

		CollegeBean bean = new CollegeBean();

		bean.setId(2);

		try {
			CollegeModel model = new CollegeModel();
			model.delete(bean);

			System.out.println("Data delete successfully pk :");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
//	============FindByPk==========

	public static void findByPk() throws ApplicationException {

		CollegeBean bean = new CollegeBean();

		CollegeModel model = new CollegeModel();
		bean = model.findBypk(7);
		System.out.println(bean.getCity());
		System.out.println(bean.getId());
		System.out.println("data find sucessfully");

	}
	
	
	public static void findByName(){
		
		CollegeBean bean = new CollegeBean();
		
		CollegeModel model = new CollegeModel();
		try {
		 bean =	model.findByName("SAGe university college");
		 
		 System.out.println(bean.getState());
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
//	==========testSearch==========

	public static void testsearch() {

		CollegeBean bean = new CollegeBean();

		try {
			CollegeModel model = new CollegeModel();
			List<CollegeBean> list = model.search(bean);

			Iterator<CollegeBean> it = list.iterator();
		

			while (it.hasNext()) {
				bean = it.next();
				System.out.println(bean.getId());
				System.out.println(bean.getName());
				System.out.println(bean.getAddress());
				System.out.println(bean.getCity());

			}
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
