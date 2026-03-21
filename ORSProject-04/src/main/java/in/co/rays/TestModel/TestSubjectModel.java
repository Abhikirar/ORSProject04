package in.co.rays.TestModel;

import java.sql.Timestamp;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import in.co.rays.BaseBean.CourseBean;
import in.co.rays.BaseBean.StudentBean;
import in.co.rays.BaseBean.SubjectBean;
import in.co.rays.Model.CourseModel;
import in.co.rays.Model.StudentModel;
import in.co.rays.Model.SubjectModel;
import in.co.rays.exception.ApplicationException;
import in.co.rays.exception.DatabaseException;

public class TestSubjectModel {

	public static void main(String[] args) {
//		nextPk();
//		testAdd();
//		testUpdate();
//		testDelete();
//		findByPk();
		testSearch();
//		findByName();

	}

	public static void nextPk() {

		SubjectBean bean = new SubjectBean();

		SubjectModel model = new SubjectModel();
		try {
			model.nextPk();
			System.out.println("nextPk :" + 1);
		} catch (DatabaseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testAdd() {

		SubjectBean bean = new SubjectBean();

		bean.setId(1);
		bean.setName("Anish");
		bean.setCourseId(43453);
		bean.setCourseName("Biology");
		bean.setCreatedBy("Manger");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			SubjectModel model = new SubjectModel();
			model.add(bean);
			System.out.println("Data Add successfully ");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testUpdate() {

		SubjectBean bean = new SubjectBean();

		bean.setId(2);
		bean.setName("Ashis");
		bean.setCourseId(43476);
		bean.setCourseName("hindi");
		bean.setCreatedBy("Manger");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			SubjectModel model = new SubjectModel();
			model.update(bean);
			System.out.println("Data update successfully ");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testDelete() {

		SubjectBean bean = new SubjectBean();
		bean.setId(1);

		try {
			SubjectModel model = new SubjectModel();
			model.delete(bean);
			System.out.println("Data delete successfuly");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void findByPk() {

		SubjectBean bean = new SubjectBean();

		SubjectModel model = new SubjectModel();
		try {
			bean = model.findByPk(2);
			System.out.println(bean.getCourseName());

		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void findByName() {

		SubjectBean bean = new SubjectBean();

		SubjectModel model = new SubjectModel();
		try {
			bean = model.findByName("Ashis");
			System.out.println(bean.getCourseId());
			System.out.println(bean.getCourseName());
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testSearch() {

		SubjectModel model = new SubjectModel();
		SubjectBean bean = new SubjectBean();

		bean.setCourseName("b");

		try {
			List<SubjectBean> list = model.search(bean, 0, 0);
			Iterator<SubjectBean> it = list.iterator();

			while (it.hasNext()) {
				bean = it.next();

				System.out.println(bean.getCourseName());
				System.out.println(bean.getCourseId());
			}

		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
