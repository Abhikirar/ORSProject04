package in.co.rays.TestModel;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import in.co.rays.BaseBean.StudentBean;
import in.co.rays.Model.StudentModel;
import in.co.rays.exception.ApplicationException;
import in.co.rays.exception.DatabaseException;

public class TestStudent {

	public static void main(String[] args) throws DatabaseException, ParseException {
//		nextPk();
//		testAdd();
//       testUpdate();
//		testDelete();
//		findByPk();
		testSearch();
//		findyEmailId();
	}

	public static void nextPk() {
		try {
			StudentBean bean = new StudentBean();

			StudentModel model = new StudentModel();

			long l = model.nextPk();
			System.out.println("nextPk :" + 1);
		} catch (DatabaseException e) {
			e.printStackTrace();
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void testAdd() throws ParseException {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		StudentBean bean = new StudentBean();
		bean.setId(1);
		bean.setFirstName("ranu");
		bean.setLastName("vyas ");
		bean.setDob(sdf.parse("2003-02-21"));
		bean.setGender("femal");
		bean.setMobileNo("7844765432");
		bean.setEmail("ranu@gmail.com");
		bean.setCollegeId(1);
		bean.setCollegeName("SGSITS");
		bean.setCreatedBy("root");
		bean.setModifiedBy("root");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			StudentModel model = new StudentModel();
			long l = model.add(bean);
			System.out.println("Data Add successfully , pk " + l);
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void testUpdate() throws ParseException {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		StudentBean bean = new StudentBean();

		bean.setId(1);
		bean.setFirstName("Anshul");
		bean.setLastName("prajapati");
		bean.setDob(sdf.parse("2000-04-16"));
		bean.setGender("Male");
		bean.setMobileNo("7890765432");
		bean.setEmail("anshul32@gmail.com");
		bean.setCollegeId(1);
		bean.setCollegeName("medicaps");
		bean.setCreatedBy("root");
		bean.setModifiedBy("root");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			StudentModel model = new StudentModel();
			model.update(bean);
			System.out.println("Data Updated successfully");
		} catch (ApplicationException e) {
			e.printStackTrace();
		}

	}
	public static void testDelete() {
		
		StudentBean bean = new StudentBean();
		bean.setId(1);
		
		 
		 try {
			 StudentModel model = new StudentModel();
			model.delete(bean);
			System.out.println("Data delete successfuly");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public static void findByPk() {
		
		StudentBean bean = new  StudentBean();
		
		 
		try {
			
			StudentModel model = new StudentModel();
			model.findByPk(4);
			System.out.println(bean.getFirstName());
			System.out.println(bean.getEmail());
			
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
//	===========findByEmailId=======
	
	public static void findyEmailId() {
		
		StudentBean bean = new StudentBean();
		
		StudentModel model = new StudentModel();
		try {
		bean =	model.findByEmailId("ranu@gmail.com");
		
		System.out.println(bean.getFirstName());
		System.out.println(bean.getFirstName());
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
//	========testsearch=======
	
	public static void testSearch() {
		
		StudentBean bean = new StudentBean();
		
		StudentModel model = new StudentModel();
	try {
		List<StudentBean> list = model.search(bean, 2, 1);
		    Iterator<StudentBean> it =  list.iterator();
		    
		    while (it.hasNext()) {
		    	bean = it.next();
		    	System.out.println(bean.getId());
		    	System.out.println(bean.getFirstName());
			}
		
	} catch (ApplicationException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}

}
