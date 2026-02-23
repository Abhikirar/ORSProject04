package in.co.rays.TestModel;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

import in.co.rays.BaseBean.CollegeBean;
import in.co.rays.Model.CollegeModel;
import in.co.rays.exception.ApplicationException;
import in.co.rays.exception.DatabaseException;

public class TestCollegeModel {
	public static void main(String[] args) {
//		testNextPk();
		// testAdd();
		testUpdate();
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
		bean.setName("APJ university college");
		bean.setAddress("city center");
		bean.setState("madhay predesh");
		bean.setCity("gwalior");
		bean.setPhoneNo("5679765432");
		bean.setCreatedBy("admin");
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

}
