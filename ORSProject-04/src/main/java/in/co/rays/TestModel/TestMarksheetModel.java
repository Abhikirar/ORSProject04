package in.co.rays.TestModel;

import java.sql.Timestamp;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import in.co.rays.BaseBean.MarksheetBean;
import in.co.rays.Model.MarksheetModel;
import in.co.rays.exception.ApplicationException;
import in.co.rays.exception.DatabaseException;

public class TestMarksheetModel {

	public static void main(String[] args) {
//		testNextPk();
//		testAdd();
//		testUpdate();
//		testDelete();
//		findByPk();
//		testSearch();
		findByRoll();

	}

//	=============TestNextPk============

	public static void testNextPk() {

		try {
			MarksheetModel model = new MarksheetModel();
			long l = model.nextPk();
			System.out.println("nextPk run");
		} catch (DatabaseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void testAdd() {

		MarksheetBean bean = new MarksheetBean();

		bean.setId(2);
		bean.setRollNo("0776");
		bean.setStudentId(4675478);
		bean.setName("Luckey");
		bean.setPhysics(91);
		bean.setChemistry(80);
		bean.setMaths(35);
		bean.setCreatedBy("Manger");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			MarksheetModel model = new MarksheetModel();
			long pk = model.add(bean);
			System.out.println("Data insert successfully");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

//	===============TestUpdate============

	public static void testUpdate() {

		MarksheetBean bean = new MarksheetBean();

		bean.setId(1);
		bean.setRollNo("0777");
		bean.setStudentId(4675678);
		bean.setName("lucky");
		bean.setPhysics(45);
		bean.setChemistry(78);
		bean.setMaths(35);
		bean.setCreatedBy("Manger");
		bean.setModifiedBy("admin");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));

		try {
			MarksheetModel model = new MarksheetModel();
			model.update(bean);
			System.out.println("Data update successfully");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

//	===============Delete=================

	public static void testDelete() {

		MarksheetBean bean = new MarksheetBean();
		bean.setId(1);

		try {
			MarksheetModel model = new MarksheetModel();
			model.delete(bean);

			System.out.println("Date delete successfully");
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void findByPk() {

		MarksheetBean bean = new MarksheetBean();

		try {
			MarksheetModel model = new MarksheetModel();
			bean = model.findByPk(3);
			System.out.println(bean.getRollNo());
			System.out.println(bean.getStudentId());
			System.out.println(bean.getName());

		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	public static void findByRoll() {
		
		MarksheetBean bean = new MarksheetBean();
		
		
		MarksheetModel model = new MarksheetModel();
		
	try {
		bean = 	model.findByRollNo("0773");
		System.out.println(bean.getId());
		System.out.println(bean.getName());
		System.out.println(bean.getChemistry());
	} catch (ApplicationException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
	
	
	
//	====TestSearch============
	
	
	public static void testSearch() {

		MarksheetBean bean = new MarksheetBean();

		 
		try {
			MarksheetModel model = new MarksheetModel();
		List<MarksheetBean> list =	model.search(bean);
		
	  Iterator<MarksheetBean> it =  list.iterator();
	  
	  while (it.hasNext()) {
		bean =  it.next();
		System.out.println(bean.getId());
		System.out.println(bean.getName());
		
	}
		} catch (ApplicationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
