package in.co.rays.TestModel;

import java.sql.Timestamp;
import java.util.Date;

import javax.management.modelmbean.ModelMBean;

import in.co.rays.BaseBean.RoleBean;
import in.co.rays.Model.RoleModel;

public class TestRoleModel {
	
public static RoleModel model = new RoleModel();
	

	public static void main(String[] args) throws Exception {
		// test nextPk
//		 Testadd();
//		 TestUpdate();
		testDelete();
		

		 
		System.out.println(model.nextPk());
	}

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
	public static void  TestUpdate() throws Exception {
		 
		RoleBean bean = new RoleBean();
		
		
		bean.setName("Abhishek");
		bean.setDescription("Bse.cs");
		bean.setCreatedBy("Abhi");
		bean.setModifiedBy("Abhi");
		bean.setCreatedDatetime(new Timestamp(new Date().getTime()));
		bean.setModifiedDatetime(new Timestamp(new Date().getTime()));
		
		model.update(bean);
	}
 public static void testDelete() throws Exception {
	 
	 RoleBean bean = new RoleBean();
	 
	 bean.setId(1);
	 
	 model.delete(bean);
	 System.out.println("Data delete in st_role");
	 
	 
 }
}
