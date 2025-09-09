package Com.Qspider.Spring_dependency.dto;

import lombok.Data;

@Data
public class CarDto {

	private int id;
	private String name;
	private String model;
	private EngineDto engin;
}
