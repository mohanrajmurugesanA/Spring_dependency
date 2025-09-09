package Com.Qspider.Spring_dependency.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

public class HosptialDto {

	private int id;
	private String name;
	private String adders;
//	private DoctorDto doctor;
	private List<DoctorDto>doctors;
	
	public HosptialDto(List<DoctorDto> doctors) {
		super();
		this.doctors = doctors;
	} 
}
