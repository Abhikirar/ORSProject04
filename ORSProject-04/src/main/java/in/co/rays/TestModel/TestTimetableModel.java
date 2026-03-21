package in.co.rays.TestModel;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import in.co.rays.BaseBean.TimetableBean;
import in.co.rays.Model.TimetableModel;
import in.co.rays.exception.ApplicationException;
import in.co.rays.exception.DatabaseException;

public class TestTimetableModel {

	public static void main(String[] args) throws ParseException {
//		nextPk();
//		testAdd();
//		testUpdate();
//		testDelete();
		findByPk();
	}

	public static void nextPk() {
		TimetableBean bean = new TimetableBean();

		TimetableModel model = new TimetableModel();
		try {
			model.nextPk();
			System.out.println("nextPk :" + 1);
		} catch (DatabaseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testAdd() throws ParseException {

		TimetableBean bean = new TimetableBean();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		bean.setId(1);
		bean.setSemester("third");
		bean.setDescription(" pass ");
		bean.setExamDate(sdf.parse("2024-02-26"));
		bean.setExamTime("10AM");
		bean.setCourseId(231);
		bean.setCourseName("Advance");
		bean.setSubjectId(4321);
		bean.setSubjectName("maths , chimestry");
		bean.setCreatedBy("HR");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		TimetableModel model = new TimetableModel();
		try {
			model.add(bean);
			System.out.println("Data Add successfully");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testUpdate() throws ParseException {

		TimetableBean bean = new TimetableBean();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		bean.setId(1);
		bean.setSemester("Second");
		bean.setDescription("first pass ");
		bean.setExamDate(sdf.parse("2025-05-12"));
		bean.setExamTime("10AM");
		bean.setCourseId(232);
		bean.setCourseName("Corprat java");
		bean.setSubjectId(4441);
		bean.setSubjectName("english");
		bean.setCreatedBy("admin");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		TimetableModel model = new TimetableModel();
		try {
			model.update(bean);
			System.out.println("Data Update successfully");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testDelete() {

		TimetableBean bean = new TimetableBean();

		bean.setId(4);

		TimetableModel model = new TimetableModel();
		try {
			model.delete(bean);
			System.out.println("Data delete successfully");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
//	=======findByPk=====
	
	public static void findByPk() {
		
		TimetableBean bean = new TimetableBean();
		
		TimetableModel model = new TimetableModel();
		try {
			bean =  model.findByPk(2);
			System.out.println(bean.getId());
			System.out.println(bean.getCourseName());
			
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
