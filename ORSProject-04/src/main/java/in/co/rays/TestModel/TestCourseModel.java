package in.co.rays.TestModel;

import java.sql.Timestamp;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import in.co.rays.BaseBean.CourseBean;
import in.co.rays.Model.CourseModel;
import in.co.rays.exception.ApplicationException;
import in.co.rays.exception.DatabaseException;

public class TestCourseModel {

	public static void main(String[] args) {
		
//		nextPk();
//		testAdd();
//		testUpdata();
//		testDelete();
//		findByPk();
//		testSearch();
		findByName();

	}

	public static void nextPk() {

		CourseBean bean = new CourseBean();

		try {
			CourseModel model = new CourseModel();
			model.nextPk();
			System.out.println("nextPk :" + 1);
		} catch (DatabaseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testAdd() {

		CourseBean bean = new CourseBean();

		bean.setId(1);
		bean.setName("math ");
		bean.setDuration("1year");
		bean.setDescription("10th");
		bean.setCreatedBy("Manger");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			CourseModel model = new CourseModel();
			model.add(bean);
			System.out.println("Data Add successfully ");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testUpdata() {

		CourseBean bean = new CourseBean();

		bean.setId(1);
		bean.setName("Core java");
		bean.setDuration("2year");
		bean.setDescription("Btech");
		bean.setCreatedBy("Manger");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			CourseModel model = new CourseModel();
			model.update(bean);
			System.out.println("Data Update successfully ");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
//============Delete===========
	
	public static void testDelete() {
		
		CourseBean bean = new CourseBean();
		
		bean.setId(1);
		
		CourseModel model = new CourseModel();
		try {
			model.delete(bean);
			System.out.println("Data delete successfully");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
//	============findByPk=============
	
	public static void findByPk() {
		
		CourseBean bean = new CourseBean();
		
		
		CourseModel model = new CourseModel();
		try {
			bean = model.findByPk(2);
			System.out.println(bean.getId());
			System.out.println(bean.getDuration());
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
//	============findByName===========
	
	
	public static void findByName() {
		
		CourseBean bean = new CourseBean();
		
		CourseModel model = new CourseModel();
		try {
		bean =	model.findByName("english");
		 System.out.println(bean.getDuration());
	 
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public static void testSearch() {
		
		CourseBean bean = new CourseBean();
		
		CourseModel model = new CourseModel();
		
	try {
		List<CourseBean> list =	model.search(bean);
	Iterator<CourseBean> it = 	list.iterator();
	
	while (it.hasNext()) {
		bean = it.next();
		System.out.println(bean.getId());
		System.out.println(bean.getName());
	}
	} catch (ApplicationException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
}
