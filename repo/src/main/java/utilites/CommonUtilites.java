package utilites;

import java.util.Date;

public class CommonUtilites {
	
	  public static String GenerateBrandNewEmail() {
		  Date date=new Date();
	String time = date.toString();
		String datewithoutspaces = time.replaceAll(" ","")  ;
		  String datewithoutcol = datewithoutspaces.replaceAll(":","");
		  
		  String newemail = datewithoutcol+"@gmail.com";
		  return newemail;
	  }
	
	
	
	

}
