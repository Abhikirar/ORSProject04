package in.co.rays.TestModel;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import com.google.protobuf.TextFormat.ParseException;

import in.co.rays.BaseBean.FacultyBean;
import in.co.rays.Model.FacultyModel;
import in.co.rays.exception.ApplicationException;
import in.co.rays.exception.DatabaseException;
import in.co.rays.exception.DuplicateRecordException;

public class TestFacultyModel {

	public static void main(String[] args) throws java.text.ParseException, ApplicationException {
		// nextPk();
//	testAdd();
//		testUpdate();
//		testDelete();
//		findByPk();
//		testSearch();
//		findByEmail();

	}

	public static void nextPk() {

		FacultyBean bean = new FacultyBean();

		FacultyModel model = new FacultyModel();
		try {
			model.nextPk();
			System.out.println("nextPk :" + 1);
		} catch (DatabaseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testAdd() throws java.text.ParseException, ApplicationException {

		FacultyBean bean = new FacultyBean();
		FacultyModel model = new FacultyModel();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		bean.setFirstName("Tanmay");
		bean.setLastName("Agrawal");
		bean.setDob(sdf.parse("1985-07-10"));
		bean.setGender("mail");
		bean.setMobileNo("90923456789");
		bean.setEmail("ta@gmail.com");
		bean.setCollegeId(1);
		bean.setCourseId(2);
		bean.setSubjectId(2);
		bean.setCreatedBy("admin");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		model.add(bean);
		System.out.println("Faculty added successfully");
		// TODO Auto-generated catch block
	}

	public static void testUpdate() throws java.text.ParseException  {

		FacultyModel model = new FacultyModel();
		FacultyBean bean = new FacultyBean();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		try {
			bean.setId(1L);
			bean.setFirstName("rohit");
			bean.setLastName("yadav");
			bean.setDob(sdf.parse("2002-06-16"));
			bean.setGender("male");
			bean.setMobileNo("9669726800");
			bean.setEmail("ravi123@gmail.com");
			bean.setCollegeId(1);
			bean.setSubjectId(2);
			bean.setCourseId(2);
			bean.setCreatedBy("admin");
			bean.setModifiedBy("admin");
			bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
			bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

			model.update(bean);
			System.out.println("Faculty update sucessfully");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}


	public static void testDelete() {

		FacultyBean bean = new FacultyBean();

		bean.setId(2);

		FacultyModel model = new FacultyModel();
		try {
			model.delete(bean);
			System.out.println("Data delete successfuly");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void findByPk() {

		FacultyBean bean = new FacultyBean();

		FacultyModel model = new FacultyModel();
		try {
			bean = model.findByPk(1);
			System.out.println(bean.getCollegeId());
			System.out.println(bean.getId());
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	public static void findByEmail() {
		
		FacultyBean bean = new FacultyBean();
		
		
		
		FacultyModel model = new  FacultyModel();
		try {
		bean = 	model.findByEmail("ravi123@gmail.com");
		
		System.out.println(bean.getId());
		System.out.println(bean.getFirstName());
		System.out.println(bean.getGender());
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}

	public static void testSearch() {

		FacultyBean bean = new FacultyBean();

		FacultyModel model = new FacultyModel();
		try {
			List<FacultyBean> list = model.search(bean);
			Iterator<FacultyBean> it = list.iterator();
			while (it.hasNext()) {
				bean = it.next();
				System.out.println(bean.getId());
				System.out.println(bean.getEmail());

			}

		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
