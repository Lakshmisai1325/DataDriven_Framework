package utils;

public class Demo {

	public static void main(String[] args)throws Throwable {
		//access excel Methods
		ExcelFileUtil xl = new ExcelFileUtil("D:/MydataFile.xlsx");
		int rc = xl.rowCount("Emp");
		System.out.println(rc);
		for(int i=1;i<=rc;i++) {
			String fname = xl.getCellData("Emp", i, 0);
			String mname = xl.getCellData("Emp", i, 1);
			String lname = xl.getCellData("Emp", i, 2);
			String eid = xl.getCellData("Emp", i, 3);
			System.out.println(fname+"  "+mname+"  "+lname+"  "+eid);
			xl.setCelldata("Emp", i, 4, "Pass", "D:/Results.xlsx");
		}

	}

}
