package Com.Qspider.Spring_dependency.dto;

import lombok.Data;

@Data
public class StoreDto {

	private int id;
	private int Branchid;
	private String StoreName;
	private String adders;
	private ProductDto product;
	public StoreDto(ProductDto product1) {
		super();
		this.product = product1;
	}
	
}
