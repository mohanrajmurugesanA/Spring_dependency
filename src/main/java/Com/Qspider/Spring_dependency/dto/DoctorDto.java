package Com.Qspider.Spring_dependency.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class DoctorDto {
	private int Did;
	private String Dname;
	private String Dcontact;
	private List<String>list1;

}
